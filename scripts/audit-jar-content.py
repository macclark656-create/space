#!/usr/bin/env python3
"""Compare original and built JAR contents. Paths alone do not establish feature parity."""
import argparse
import json
from pathlib import Path
from zipfile import ZipFile

p = argparse.ArgumentParser()
p.add_argument("original")
p.add_argument("built")
p.add_argument("--output", default="jar-content-audit.json")
args = p.parse_args()
with ZipFile(args.original) as original, ZipFile(args.built) as built:
    source = {n for n in original.namelist() if not n.endswith("/")}
    target = {n for n in built.namelist() if not n.endswith("/")}
    data = sorted(n for n in source if n.startswith("data/"))
    assets = sorted(n for n in source if n.startswith("assets/"))
    report = {
        "note": "Exact paths only; NeoForge 1.21.1 changes data directories and formats. Missing paths are not proof of missing functionality.",
        "source_assets_missing": [n for n in assets if n not in target],
        "source_data_missing": [n for n in data if n not in target],
        "source_classes_missing": sorted(n for n in source - target if n.endswith(".class")),
        "exo_and_create_recipes_in_build": sorted(n for n in target if n.startswith("data/ashenremnants/recipe/") and n.endswith(".json") and ("exo" in n or b"create:" in built.read(n))),
        "source_spell_classes": sorted(n for n in source if n.endswith(".class") and "/spell/" in n),
    }
Path(args.output).write_text(json.dumps(report, indent=2) + "\n", encoding="utf-8")
print("Wrote", args.output)
