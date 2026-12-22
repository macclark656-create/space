#!/usr/bin/env python3
"""Inventory accessory slot tags and spell assets in the reference JAR.

This is a read-only audit, not a gameplay implementation. No extraction or
network access is performed. It does not infer effects from filenames.
"""
import argparse
import json
from pathlib import Path
import zipfile

def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("jar", type=Path)
    parser.add_argument("--output", type=Path, help="Write JSON report instead of stdout")
    args = parser.parse_args()
    with zipfile.ZipFile(args.jar) as jar:
        names = sorted(n for n in jar.namelist() if not n.endswith("/"))
        slots = {}
        for name in names:
            if name.startswith("data/curios/tags/items/") and name.endswith(".json"):
                slots[Path(name).stem] = json.loads(jar.read(name))
        spell_icons = [n for n in names if n.startswith("assets/roacw/textures/gui/spell_icons/") and n.endswith(".png")]
        spell_assets = [n for n in names if n.startswith(("assets/roacw/geo/spell/", "assets/roacw/textures/entity/spell/"))]
        report = {
            "reference": args.jar.name,
            "curios_item_tags": slots,
            "spell_icons": spell_icons,
            "spell_assets": spell_assets,
            "limitations": [
                "Slot tags do not establish item effects or compatibility with Accessories.",
                "Spell icons and assets do not establish casting behavior or restrictions.",
                "This report does not register items or spells or verify gameplay."
            ]
        }
    text = json.dumps(report, indent=2, ensure_ascii=False) + "\n"
    if args.output:
        args.output.write_text(text, encoding="utf-8")
    else:
        print(text, end="")

if __name__ == "__main__":
    main()
