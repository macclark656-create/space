#!/usr/bin/env python3
"""Validate packaged JSON resources, item textures, and preserved Bedrock geo assets."""
from __future__ import annotations

import json
import struct
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
RESOURCES = ROOT / "src" / "main" / "resources"
ASSETS = RESOURCES / "assets"
errors: list[str] = []


def unique_object(pairs):
    result = {}
    for key, value in pairs:
        if key in result:
            raise ValueError(f"duplicate JSON key: {key!r}")
        result[key] = value
    return result


def read_json(path: Path):
    try:
        return json.loads(path.read_text(encoding="utf-8"), object_pairs_hook=unique_object)
    except (OSError, UnicodeError, json.JSONDecodeError, ValueError) as exc:
        errors.append(f"{path.relative_to(ROOT)}: {exc}")
        return None


def png_size(path: Path):
    """Read PNG dimensions without adding an image-library dependency."""
    try:
        with path.open("rb") as stream:
            header = stream.read(24)
        if len(header) != 24 or header[:8] != bytes.fromhex("89504e470d0a1a0a") or header[12:16] != b"IHDR":
            raise ValueError("not a valid PNG header")
        return struct.unpack(">II", header[16:24])
    except (OSError, ValueError, struct.error) as exc:
        errors.append(f"{path.relative_to(ROOT)}: {exc}")
        return None


json_files = sorted(RESOURCES.rglob("*.json"))
for path in json_files:
    data = read_json(path)
    if data is None:
        continue

    relative = path.relative_to(RESOURCES).as_posix()
    if relative.startswith("assets/") and "/lang/" in relative:
        if not isinstance(data, dict) or not all(
            isinstance(key, str) and isinstance(value, str) for key, value in data.items()
        ):
            errors.append(f"{path.relative_to(ROOT)}: language file must map string keys to string values")

    if relative.startswith("data/") and "/recipe/" in relative:
        if not isinstance(data, dict) or not isinstance(data.get("type"), str) or ":" not in data["type"]:
            errors.append(f"{path.relative_to(ROOT)}: recipe is missing a namespaced string 'type'")

    if relative.startswith("assets/") and "/models/" in relative and isinstance(data, dict):
        textures = data.get("textures", {})
        if isinstance(textures, dict):
            for texture in textures.values():
                if not isinstance(texture, str) or texture.startswith("#"):
                    continue
                if ":" in texture:
                    namespace, texture_path = texture.split(":", 1)
                else:
                    namespace, texture_path = "minecraft", texture
                if namespace == "minecraft":
                    continue
                texture_file = ASSETS / namespace / "textures" / (texture_path + ".png")
                if not texture_file.is_file():
                    errors.append(
                        f"{path.relative_to(ROOT)}: texture {texture!r} does not exist "
                        f"({texture_file.relative_to(ROOT)})"
                    )

# Bedrock/Blockbench geometry is deliberately preserved as source data. This
# validates its structure and texture dimensions; it does not claim GeckoLib
# can render every source feature or that an armor-item mapping is approved.
geo_files = sorted((ASSETS / "ashenremnants" / "geo").rglob("*.geo.json"))
for path in geo_files:
    data = read_json(path)
    if not isinstance(data, dict):
        continue
    geometries = data.get("minecraft:geometry")
    if not isinstance(geometries, list) or not geometries:
        errors.append(f"{path.relative_to(ROOT)}: missing non-empty 'minecraft:geometry' array")
        continue
    for index, geometry in enumerate(geometries):
        if not isinstance(geometry, dict):
            errors.append(f"{path.relative_to(ROOT)}: geometry[{index}] must be an object")
            continue
        description = geometry.get("description")
        bones = geometry.get("bones")
        if not isinstance(description, dict):
            errors.append(f"{path.relative_to(ROOT)}: geometry[{index}] missing description")
            continue
        width, height = description.get("texture_width"), description.get("texture_height")
        if not isinstance(width, int) or width <= 0 or not isinstance(height, int) or height <= 0:
            errors.append(f"{path.relative_to(ROOT)}: geometry[{index}] has invalid texture dimensions")
        if not isinstance(bones, list) or not bones:
            errors.append(f"{path.relative_to(ROOT)}: geometry[{index}] has no bones")
            continue
        names = [bone.get("name") for bone in bones if isinstance(bone, dict)]
        if len(names) != len(bones) or any(not isinstance(name, str) or not name for name in names):
            errors.append(f"{path.relative_to(ROOT)}: geometry[{index}] contains a bone without a name")
        elif len(names) != len(set(names)):
            errors.append(f"{path.relative_to(ROOT)}: geometry[{index}] contains duplicate bone names")

# The imported Mars source model has a matching 256x256 base texture and glow
# mask. Keep these paths explicit so accidental moves or mismatched exports fail CI.
mars_geo = ASSETS / "ashenremnants" / "geo" / "armor" / "mars_armor.geo.json"
mars_base = ASSETS / "ashenremnants" / "textures" / "armor" / "mars_armor.png"
mars_glow = ASSETS / "ashenremnants" / "textures" / "armor" / "mars_armor_glowmask.png"
for required in (mars_geo, mars_base, mars_glow):
    if not required.is_file():
        errors.append(f"required imported Mars armor asset is missing: {required.relative_to(ROOT)}")

if mars_geo.is_file() and mars_base.is_file() and mars_glow.is_file():
    geo = read_json(mars_geo)
    if isinstance(geo, dict):
        geometries = geo.get("minecraft:geometry", [])
        if geometries and isinstance(geometries[0], dict):
            desc = geometries[0].get("description", {})
            expected = (desc.get("texture_width"), desc.get("texture_height"))
            base_size, glow_size = png_size(mars_base), png_size(mars_glow)
            if base_size and base_size != expected:
                errors.append(f"{mars_base.relative_to(ROOT)}: dimensions {base_size} do not match geometry {expected}")
            if glow_size and glow_size != expected:
                errors.append(f"{mars_glow.relative_to(ROOT)}: dimensions {glow_size} do not match geometry {expected}")

# Auric Tesla runtime armor mapping: require GeckoLib's humanoid roots and
# the standard armor child bones added by the independent geometry adapter.
auric_source_geo = ROOT / "assets" / "blockbench" / "auric_tesla" / "auric_tesla_armor.geo.json"
auric_geo = ASSETS / "ashenremnants" / "geo" / "armor" / "auric_tesla_armor_runtime.geo.json"
auric_texture = ASSETS / "ashenremnants" / "textures" / "armor" / "auric_tesla_armor.png"
auric_roots = {
    "bipedHead", "bipedBody", "bipedRightArm", "bipedLeftArm",
    "bipedRightLeg", "bipedLeftLeg",
}
auric_armor_bones = {
    "armorHead", "armorBody", "armorRightArm", "armorLeftArm",
    "armorRightLeg", "armorLeftLeg",
}
auric_expected_parents = {
    "armorHead": "bipedHead",
    "armorBody": "bipedBody",
    "armorRightArm": "bipedRightArm",
    "armorLeftArm": "bipedLeftArm",
    "armorRightLeg": "bipedRightLeg",
    "armorLeftLeg": "bipedLeftLeg",
}
auric_root_renames = {
    "head": "bipedHead", "body": "bipedBody",
    "rightArm": "bipedLeftArm", "leftArm": "bipedRightArm",
    "rightLeg": "bipedLeftLeg", "leftLeg": "bipedRightLeg",
}
auric_runtime_armor_roots = {
    "bipedHead": "armorHead", "bipedBody": "armorBody",
    "bipedRightArm": "armorRightArm", "bipedLeftArm": "armorLeftArm",
    "bipedRightLeg": "armorRightLeg", "bipedLeftLeg": "armorLeftLeg",
}
for required in (auric_source_geo, auric_geo, auric_texture):
    if not required.is_file():
        errors.append(f"required Auric Tesla runtime asset is missing: {required.relative_to(ROOT)}")

if auric_source_geo.is_file() and auric_geo.is_file():
    source_data = read_json(auric_source_geo)
    runtime_data = read_json(auric_geo)
    if isinstance(source_data, dict) and isinstance(runtime_data, dict):
        source_geometries = source_data.get("minecraft:geometry", [])
        runtime_geometries = runtime_data.get("minecraft:geometry", [])
        if source_geometries and runtime_geometries:
            source_bones = {
                bone.get("name"): bone for bone in source_geometries[0].get("bones", [])
                if isinstance(bone, dict)
            }
            runtime_bones = {
                bone.get("name"): bone for bone in runtime_geometries[0].get("bones", [])
                if isinstance(bone, dict)
            }
            if len(source_bones) != 13:
                errors.append(f"{auric_source_geo.relative_to(ROOT)}: expected 13 source draft bones, found {len(source_bones)}")
            for source_name, source_bone in source_bones.items():
                runtime_name = auric_root_renames.get(source_name, source_name)
                runtime_bone = runtime_bones.get(runtime_name)
                if runtime_bone is None:
                    errors.append(f"{auric_geo.relative_to(ROOT)}: missing adapted source bone {runtime_name!r}")
                    continue
                for field in ("pivot", "rotation", "cubes"):
                    if source_bone.get(field) != runtime_bone.get(field):
                        errors.append(
                            f"{auric_geo.relative_to(ROOT)}: {runtime_name!r} changed source {field} data"
                        )
                source_parent = source_bone.get("parent")
                if source_parent in auric_root_renames:
                    expected_parent = auric_runtime_armor_roots[auric_root_renames[source_parent]]
                else:
                    expected_parent = source_parent
                if runtime_bone.get("parent") != expected_parent:
                    errors.append(
                        f"{auric_geo.relative_to(ROOT)}: {runtime_name!r} parent should be "
                        f"{expected_parent!r}, found {runtime_bone.get('parent')!r}"
                    )

if auric_geo.is_file():
    geo = read_json(auric_geo)
    if isinstance(geo, dict):
        geometries = geo.get("minecraft:geometry", [])
        if geometries and isinstance(geometries[0], dict):
            geometry = geometries[0]
            bones = geometry.get("bones", [])
            names = {bone.get("name") for bone in bones if isinstance(bone, dict)}
            missing_roots = auric_roots - names
            missing_armor_bones = auric_armor_bones - names
            if missing_roots:
                errors.append(f"{auric_geo.relative_to(ROOT)}: missing humanoid roots {sorted(missing_roots)}")
            if missing_armor_bones:
                errors.append(f"{auric_geo.relative_to(ROOT)}: missing armor child bones {sorted(missing_armor_bones)}")
            for bone in bones:
                if not isinstance(bone, dict):
                    continue
                parent = bone.get("parent")
                if parent is not None and parent not in names:
                    errors.append(f"{auric_geo.relative_to(ROOT)}: bone {bone.get('name')!r} has missing parent {parent!r}")
                expected_parent = auric_expected_parents.get(bone.get("name"))
                if expected_parent is not None and parent != expected_parent:
                    errors.append(
                        f"{auric_geo.relative_to(ROOT)}: bone {bone.get('name')!r} "
                        f"must be parented to {expected_parent!r}, found {parent!r}"
                    )
            if len(bones) != 19:
                errors.append(f"{auric_geo.relative_to(ROOT)}: expected 19 bones, found {len(bones)}")
            cube_count = sum(len(bone.get("cubes", [])) for bone in bones if isinstance(bone, dict))
            if cube_count != 19:
                errors.append(f"{auric_geo.relative_to(ROOT)}: expected 19 preserved cubes, found {cube_count}")
            expected_size = (geometry.get("description", {}).get("texture_width"),
                             geometry.get("description", {}).get("texture_height"))
            if auric_texture.is_file():
                actual_size = png_size(auric_texture)
                if actual_size and actual_size != expected_size:
                    errors.append(f"{auric_texture.relative_to(ROOT)}: dimensions {actual_size} do not match geometry {expected_size}")

for piece in ("helmet", "chestplate", "leggings", "boots"):
    item_model = ASSETS / "ashenremnants" / "models" / "item" / f"auric_tesla_{piece}.json"
    if not item_model.is_file():
        errors.append(f"required Auric Tesla item model is missing: {item_model.relative_to(ROOT)}")

auric_lang = ASSETS / "ashenremnants" / "lang" / "en_us.json"
if auric_lang.is_file():
    translations = read_json(auric_lang)
    if isinstance(translations, dict):
        for piece in ("helmet", "chestplate", "leggings", "boots"):
            key = f"item.ashenremnants.auric_tesla_{piece}"
            if not isinstance(translations.get(key), str) or not translations[key]:
                errors.append(f"{auric_lang.relative_to(ROOT)}: missing Auric Tesla localization key {key!r}")

if errors:
    print("Resource validation failed:")
    for error in errors:
        print(f" - {error}")
    sys.exit(1)

print(
    f"Validated {len(json_files)} JSON resources and {len(geo_files)} Bedrock geometry files; "
    "checked JSON syntax, duplicate keys, local item textures, geometry bone structure, "
    "Auric Tesla armor-root/parent/cube/texture checks, and Mars base/glow texture dimensions."
)
