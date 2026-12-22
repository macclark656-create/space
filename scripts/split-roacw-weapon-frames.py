#!/usr/bin/env python3
"""Split animated RoACW weapon sheets into individual GeckoLib textures.
Run after import-roacw-assets.py. Source animation metadata supplies frame timing.
"""
from pathlib import Path
import json
from PIL import Image

root = Path("src/main/resources/assets/roacw/textures/item/weapon")
for name in ("phaseblade", "phaseslayer", "singularity"):
    sheet = root / (name + ".png")
    meta = json.loads(sheet.with_suffix(".png.mcmeta").read_text())["animation"]
    with Image.open(sheet) as image:
        width = meta.get("width", image.width)
        height = meta.get("height", width)
        if image.width % width or image.height % height:
            raise ValueError(f"Invalid frame dimensions for {name}")
        cols = image.width // width
        count = cols * (image.height // height)
        frames = meta.get("frames", list(range(count)))
        if frames != list(range(count)):
            raise ValueError(f"Nonsequential animation needs explicit handling: {name}")
        for i in range(count):
            x, y = (i % cols) * width, (i // cols) * height
            image.crop((x, y, x + width, y + height)).save(root / f"{name}_frame_{i}.png")
        print(f"{name}: {count} frames, {meta.get('frametime', 1)} ticks per frame")
