#!/usr/bin/env python3
"""Build a local Minecraft resource pack from a user-provided RoACW JAR.

Usage: python3 scripts/make-arsenal-t1-local-pack.py /path/to/roacw-1.2.4.jar /path/to/ArsenalT1-local.zip
For personal testing only. Do not commit or distribute the generated pack.
The existing Arsenal T1 renderer uses these as resource overrides.
"""
import argparse
import json
from pathlib import Path
import zipfile

ASSETS = {
    "assets/roacw/geo/item/armor/arsenal_t1_armor.geo.json":
        "assets/ashenremnants/geo/armor/arsenal_t1_armor.geo.json",
    "assets/roacw/textures/item/armor/arsenal_t1_armor.png":
        "assets/ashenremnants/textures/armor/arsenal_t1_armor.png",
    "assets/roacw/textures/item/armor/arsenal_t1_armor_glowmask.png":
        "assets/ashenremnants/textures/armor/arsenal_t1_armor_glowmask.png",
}


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("jar", type=Path)
    parser.add_argument("output", type=Path)
    args = parser.parse_args()
    if args.jar.resolve() == args.output.resolve():
        parser.error("Input and output must be different files")
    with zipfile.ZipFile(args.jar) as source:
        missing = [name for name in ASSETS if name not in source.namelist()]
        if missing:
            parser.error("Missing source assets: " + ", ".join(missing))
        data = [(dest, source.read(src)) for src, dest in ASSETS.items()]
        with zipfile.ZipFile(args.output, "x", zipfile.ZIP_DEFLATED) as pack:
            pack.writestr("pack.mcmeta", json.dumps({
                "pack": {"pack_format": 34, "description": "Local Arsenal T1 test assets"}
            }))
            for dest, content in data:
                pack.writestr(dest, content)
    print("Created", args.output)
    print("Install in your Minecraft resourcepacks folder and enable it for testing.")
    print("Do not distribute the pack. Verify slot alignment and glow in-game.")


if __name__ == "__main__":
    main()
