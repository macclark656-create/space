#!/usr/bin/env python3
"""Link registered weapons to the original source geometry display transforms."""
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
        model = f"assets/roacw/models/item/{name}_{'held' if name == 'murasama_blade' else 'model'}.json"
        if model not in names or not (root / model).is_file():
            raise SystemExit(f"Missing imported source model: {model}")
        target = root / f"assets/ashenremnants/models/item/{name}.json"
        target.parent.mkdir(parents=True, exist_ok=True)
        target.write_text(json.dumps({
            "parent": f"roacw:item/{name}_{'held' if name == 'murasama_blade' else 'model'}"
        }, indent=2) + "\n", encoding="utf-8")
print(f"Linked {len(weapons)} source weapon model transforms")
