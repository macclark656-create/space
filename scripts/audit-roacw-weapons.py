#!/usr/bin/env python3
"""Inventory original RoACW weapon assets; does not port or register gameplay."""
import argparse
import json
from pathlib import Path
from zipfile import ZipFile

parser = argparse.ArgumentParser(description=__doc__)
parser.add_argument("jar", type=Path)
parser.add_argument("--output", type=Path)
args = parser.parse_args()
with ZipFile(args.jar) as jar:
    names = set(jar.namelist())
    prefix = "assets/roacw/geo/item/weapon/"
    suffix = ".geo.json"
    weapons = sorted(n[len(prefix):-len(suffix)] for n in names
                     if n.startswith(prefix) and n.endswith(suffix)
                     and "/" not in n[len(prefix):])
    if not weapons:
        raise SystemExit("No weapon geometry found; check source JAR")
    report = {}
    for name in weapons:
        required = [
            prefix + name + suffix,
            "assets/roacw/textures/item/weapon/" + name + ".png",
            "assets/roacw/models/item/" + name + ".json",
        ]
        related = sorted(n for n in names if n.startswith("assets/roacw/")
                         and not n.endswith("/")
                         and (n.rsplit("/", 1)[-1].startswith(name + ".")
                              or n.rsplit("/", 1)[-1].startswith(name + "_")))
        report[name] = {"required": {n: n in names for n in required},
                        "related_assets": related}
    result = json.dumps(report, indent=2) + "\n"
    if args.output:
        args.output.write_text(result, encoding="utf-8")
    else:
        print(result, end="")
