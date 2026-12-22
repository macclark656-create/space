#!/usr/bin/env python3
"""Import missing matching source item display names; preserve explicit project names.
Run after source assets have been imported. Does not register items or spells.
"""
import json
from pathlib import Path

root = Path("src/main/resources/assets")
source = json.loads((root / "roacw/lang/en_us.json").read_text(encoding="utf-8"))
target = root / "ashenremnants/lang/en_us.json"
names = json.loads(target.read_text(encoding="utf-8"))
added = []
for key, value in source.items():
    if not key.startswith("item.roacw.") or not isinstance(value, str):
        continue
    suffix = key.removeprefix("item.roacw.")
    if "." in suffix:
        continue
    dest = "item.ashenremnants." + suffix
    if dest not in names:
        names[dest] = value
        added.append(dest)
target.write_text(json.dumps(names, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
print(f"Imported {len(added)} missing source item names (existing names preserved).")
