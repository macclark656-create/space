#!/usr/bin/env python3
"""Validate packaged JSON resources and local model texture references."""
from __future__ import annotations

import json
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


json_files = sorted(RESOURCES.rglob("*.json"))
for path in json_files:
    try:
        data = json.loads(path.read_text(encoding="utf-8"), object_pairs_hook=unique_object)
    except (OSError, UnicodeError, json.JSONDecodeError, ValueError) as exc:
        errors.append(f"{path.relative_to(ROOT)}: {exc}")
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

if errors:
    print("Resource validation failed:")
    for error in errors:
        print(f" - {error}")
    sys.exit(1)

print(f"Validated {len(json_files)} JSON resource files; no duplicate keys, malformed JSON, or missing local model textures.")
