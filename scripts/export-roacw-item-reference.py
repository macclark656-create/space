#!/usr/bin/env python3
"""Export source item, spell and armor descriptions for porting and verification."""
import argparse
import json
from pathlib import Path
from zipfile import ZipFile

p = argparse.ArgumentParser()
p.add_argument("jar")
p.add_argument("output")
a = p.parse_args()
with ZipFile(a.jar) as z:
    source = json.loads(z.read("assets/roacw/lang/en_us.json"))
    data = {k: v for k, v in source.items() if k.startswith(("item.roacw.", "spell.roacw."))}
out = Path(a.output)
out.parent.mkdir(parents=True, exist_ok=True)
out.write_text(json.dumps(data, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
print(f"Exported {len(data)} source item and spell strings")
