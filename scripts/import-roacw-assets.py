#!/usr/bin/env python3
"""Copy original RoACW assets and data without rewriting resource IDs.
Usage: python3 scripts/import-roacw-assets.py /path/to/roacw-1.2.4.jar
This imports resources only; it does not port Java classes or register items.
"""
import argparse
from pathlib import Path, PurePosixPath
from zipfile import ZipFile

parser = argparse.ArgumentParser(description=__doc__)
parser.add_argument("jar", type=Path)
parser.add_argument("--destination", type=Path, default=Path("src/main/resources"))
parser.add_argument("--assets-only", action="store_true", help="Exclude legacy data packs pending migration")
args = parser.parse_args()
root = args.destination.resolve()
count = 0
with ZipFile(args.jar) as archive:
    for entry in archive.infolist():
        name = entry.filename
        if entry.is_dir() or not name.startswith(("assets/roacw/", "data/roacw/")):
            continue
        if args.assets_only and name.startswith("data/"):
            continue
        parts = PurePosixPath(name).parts
        if ".." in parts or "\\" in name:
            raise ValueError("Unsafe archive path: " + name)
        target = root.joinpath(*parts)
        if not target.resolve().is_relative_to(root):
            raise ValueError("Unsafe destination: " + name)
        target.parent.mkdir(parents=True, exist_ok=True)
        target.write_bytes(archive.read(entry))
        count += 1
print(f"Imported {count} original RoACW asset files.")

# The original Burning Sky model references a legacy particle texture namespace.
# Reuse its original weapon texture rather than inventing a replacement.
source = root / "assets/roacw/textures/item/weapon/the_burning_sky.png"
legacy = root / "assets/remnants_of_a_cruel_world/textures/item/burning_sky.png"
if source.is_file():
    legacy.parent.mkdir(parents=True, exist_ok=True)
    legacy.write_bytes(source.read_bytes())


# Minecraft's animation metadata requires integer tick durations. The source
# contains fractional frametimes; round up to avoid overly rapid flashing.
import json
import math
for meta in (root / "assets/roacw").rglob("*.png.mcmeta"):
    try:
        data = json.loads(meta.read_text(encoding="utf-8"))
        animation = data.get("animation", {})
        duration = animation.get("frametime")
        if isinstance(duration, float) and not duration.is_integer():
            animation["frametime"] = math.ceil(duration)
            meta.write_text(json.dumps(data, indent=2) + "\n", encoding="utf-8")
    except (ValueError, TypeError):
        raise ValueError("Invalid animation metadata: " + str(meta))
