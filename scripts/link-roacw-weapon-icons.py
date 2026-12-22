#!/usr/bin/env python3
"""Use source GUI textures for registered weapon items, after asset import."""
import json
from pathlib import Path
from zipfile import ZipFile
import argparse

parser = argparse.ArgumentParser(description=__doc__)
parser.add_argument("jar", type=Path)
args = parser.parse_args()
# Match ModItems registrations; do not create unregistered items.
weapons = (
    "belladonna_spirit_staff", "corvid_harbinger_staff", "defiled_greatsword",
    "earth_splitter", "endo_hydra_staff", "high_ruler_sword", "murasama_blade",
    "phaseblade", "phaseslayer", "the_burning_sky", "the_hive",
)
root = Path("src/main/resources")
with ZipFile(args.jar) as jar:
    names = set(jar.namelist())
    for name in weapons:
        texture = f"assets/roacw/textures/item/{name}_gui.png"
        if texture not in names or not (root / texture).is_file():
            raise SystemExit(f"Missing imported source icon: {texture}")
        target = root / f"assets/ashenremnants/models/item/{name}.json"
        target.parent.mkdir(parents=True, exist_ok=True)
        target.write_text(json.dumps({
            "parent": "minecraft:item/generated",
            "textures": {"layer0": f"roacw:item/{name}_gui"}
        }, indent=2) + "\n", encoding="utf-8")
print(f"Linked {len(weapons)} source weapon inventory icons")
