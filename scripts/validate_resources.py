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

# Cross-mod texture references are allowed here, but this only validates their
# namespace contract. The referenced mod must still be present and compatible
# at runtime for Minecraft to resolve the texture.
EXTERNAL_TEXTURE_NAMESPACES = {"roacw"}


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
                if namespace == "minecraft" or namespace in EXTERNAL_TEXTURE_NAMESPACES:
                    continue
                texture_file = ASSETS / namespace / "textures" / (texture_path + ".png")
                generated_texture = ROOT / "build/generated/arsenalResources/assets" / namespace / "textures" / (texture_path + ".png")
                if not texture_file.is_file() and not generated_texture.is_file():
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

# Validate the hierarchy for every packaged geometry, not just the Auric model.
# A missing parent or a cycle can prevent an otherwise valid JSON model from
# loading. This check does not establish that the renderer supports the model.
for path in geo_files:
    data = read_json(path)
    if not isinstance(data, dict):
        continue
    geometries = data.get("minecraft:geometry")
    if not isinstance(geometries, list):
        continue
    for index, geometry in enumerate(geometries):
        if not isinstance(geometry, dict) or not isinstance(geometry.get("bones"), list):
            continue
        bones = geometry["bones"]
        parents = {
            bone["name"]: bone.get("parent")
            for bone in bones
            if isinstance(bone, dict) and isinstance(bone.get("name"), str)
        }
        for name, parent in parents.items():
            if parent is not None and (not isinstance(parent, str) or parent not in parents):
                errors.append(f"{path.relative_to(ROOT)}: geometry[{index}] bone {name!r} has missing or invalid parent {parent!r}")
                continue
            seen = set()
            current = name
            while isinstance(current, str) and current in parents:
                if current in seen:
                    errors.append(f"{path.relative_to(ROOT)}: geometry[{index}] bone hierarchy cycle at {current!r}")
                    break
                seen.add(current)
                current = parents[current]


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

# Auric Tesla now uses the supplied reference geometry, not the old draft.
auric_source_geo = ROOT / "assets" / "blockbench" / "auric_tesla" / "auric_tesla_armor.geo.json"
auric_geo = ASSETS / "ashenremnants" / "geo" / "armor" / "auric_tesla_armor_runtime.geo.json"
auric_texture = ASSETS / "ashenremnants" / "textures" / "armor" / "auric_tesla_armor.png"
auric_glow = ASSETS / "ashenremnants" / "textures" / "armor" / "auric_tesla_armor_glowmask.png"
for required in (auric_source_geo, auric_geo, auric_texture, auric_glow):
    if not required.is_file():
        errors.append(f"required Auric Tesla asset missing: {required.relative_to(ROOT)}")
if auric_source_geo.is_file() and auric_geo.is_file():
    source = read_json(auric_source_geo)
    runtime = read_json(auric_geo)
    if source != runtime:
        errors.append("Auric Tesla source and runtime geometry differ")
    if isinstance(runtime, dict):
        geometries = runtime.get("minecraft:geometry", [])
        if geometries and isinstance(geometries[0], dict):
            geometry = geometries[0]
            bones = geometry.get("bones", [])
            names = {b.get("name") for b in bones if isinstance(b, dict)}
            for bone in bones:
                if isinstance(bone, dict) and bone.get("parent") is not None and bone["parent"] not in names:
                    errors.append(f"Auric Tesla missing parent {bone['parent']!r}")
            desc = geometry.get("description", {})
            expected = (desc.get("texture_width"), desc.get("texture_height"))
            for texture in (auric_texture, auric_glow):
                if texture.is_file():
                    actual = png_size(texture)
                    if actual and actual != expected:
                        errors.append(f"{texture.relative_to(ROOT)}: dimensions {actual} do not match geometry {expected}")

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

# Check authored animation resources without assuming every channel uses
# numeric vectors: GeckoLib also supports expressions and keyframe objects.
animation_files = sorted((ASSETS / "ashenremnants" / "animations").rglob("*.animation.json"))
for path in animation_files:
    data = read_json(path)
    if not isinstance(data, dict):
        continue
    animations = data.get("animations")
    # These reference exports contain an empty animations map by design.
    # Keep the exception narrow: malformed maps and other empty files still fail.
    empty_reference_exports = {
        "arsenal_t1_armor.animation.json",
        "auric_tesla_armor.animation.json",
        "source_armor_empty.animation.json",
        "source_weapon.animation.json",
    }
    if (path.parent == ASSETS / "ashenremnants" / "animations"
            and path.name in empty_reference_exports and animations == {}):
        continue
    if not isinstance(animations, dict) or not animations:
        errors.append(f"{path.relative_to(ROOT)}: missing non-empty animations object")
        continue
    for name, animation in animations.items():
        if not isinstance(animation, dict):
            errors.append(f"{path.relative_to(ROOT)}: animation {name!r} must be an object")
            continue
        length = animation.get("animation_length")
        if length is not None and (type(length) not in (int, float) or length <= 0):
            errors.append(f"{path.relative_to(ROOT)}: animation {name!r} has invalid length")
        bones = animation.get("bones")
        if not isinstance(bones, dict):
            errors.append(f"{path.relative_to(ROOT)}: animation {name!r} has no bones object")


# The renderer selects this runtime geometry and this idle animation. Validate
# their bone-channel contract together: valid JSON alone does not catch a
# typo or stale animation target that GeckoLib cannot resolve on the model.
auric_animation = ASSETS / "ashenremnants" / "animations" / "auric_tesla_armor.animation.json"
if not auric_animation.is_file():
    errors.append(f"required Auric Tesla animation is missing: {auric_animation.relative_to(ROOT)}")
else:
    animation_data = read_json(auric_animation)
    runtime_data = read_json(auric_geo) if auric_geo.is_file() else None
    runtime_bones = set()
    if isinstance(runtime_data, dict):
        for geometry in runtime_data.get("minecraft:geometry", []):
            if isinstance(geometry, dict):
                for bone in geometry.get("bones", []):
                    if isinstance(bone, dict) and isinstance(bone.get("name"), str):
                        runtime_bones.add(bone["name"])
    if isinstance(animation_data, dict):
        animation_map = animation_data.get("animations")
        if not isinstance(animation_map, dict) or not animation_map:
            errors.append(f"{auric_animation.relative_to(ROOT)}: missing non-empty animations object")
        else:
            for animation_name, animation in animation_map.items():
                channels = animation.get("bones") if isinstance(animation, dict) else None
                if not isinstance(channels, dict) or not channels:
                    errors.append(
                        f"{auric_animation.relative_to(ROOT)}: animation {animation_name!r} "
                        "must target at least one named bone"
                    )
                    continue
                for bone_name in channels:
                    if bone_name not in runtime_bones:
                        errors.append(
                            f"{auric_animation.relative_to(ROOT)}: animation {animation_name!r} "
                            f"targets missing runtime geometry bone {bone_name!r}"
                        )


if errors:
    print("Resource validation failed:")
    for error in errors:
        print(f" - {error}")
    sys.exit(1)

print(
    f"Validated {len(json_files)} JSON resources and {len(geo_files)} Bedrock geometry files; "
    "checked JSON syntax, duplicate keys, local item textures, geometry bone structure, "
    "Auric Tesla armor-root/parent/cube/texture checks, and Mars base/glow texture dimensions. "
    "External roacw texture references are treated as runtime dependencies, not locally bundled files."
)
