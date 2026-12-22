#!/usr/bin/env python3
"""Extract original spell constructor and behavior bytecode for porting reference.
Requires JDK javap. This is reference material, not executable NeoForge code.
"""
import argparse
import subprocess
from pathlib import Path
from zipfile import ZipFile

p = argparse.ArgumentParser()
p.add_argument("jar")
p.add_argument("output")
args = p.parse_args()
out = Path(args.output)
out.mkdir(parents=True, exist_ok=True)
with ZipFile(args.jar) as jar:
    classes = sorted(n[:-6].replace("/", ".") for n in jar.namelist()
                     if n.startswith("net/kamaarion/roacw/spells/") and n.endswith("Spell.class") and "$" not in n)
for name in classes:
    result = subprocess.run(["javap", "-classpath", args.jar, "-c", "-p", name],
                            capture_output=True, text=True, check=True)
    (out / (name.rsplit(".", 1)[-1] + ".txt")).write_text(result.stdout, encoding="utf-8")
print(f"Extracted {len(classes)} source spell classes to {out}")
