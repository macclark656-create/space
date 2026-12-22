#!/usr/bin/env python3
"""Import original RoACW spell visual resources, without building the mod.

Usage: python3 scripts/import-roacw-spell-visuals.py
The reference JAR must be present at the repository root, or pass --jar.
This copies visual resources only; it does not register or implement spells.
"""
import argparse
from pathlib import Path, PurePosixPath
from zipfile import ZipFile

p = argparse.ArgumentParser(description=__doc__)
p.add_argument("--jar", type=Path, default=Path("roacw-1.2.4.jar"))
p.add_argument("--destination", type=Path, default=Path("src/main/resources"))
args = p.parse_args()
root = args.destination.resolve()
prefixes = (
    "assets/roacw/geo/spell/",
    "assets/roacw/textures/entity/spell/",
    "assets/roacw/textures/gui/spell_icons/",
    "assets/roacw/animations/entity/summon/",
    "assets/roacw/geo/entity/projectile/endo_hydra_beam_",
    "assets/roacw/geo/entity/projectile/belladonna_petal.",
    "assets/roacw/textures/entity/projectile/endo_hydra_beam",
    "assets/roacw/textures/entity/projectile/belladonna_petal.",
    "assets/roacw/animations/entity/projectile/endo_hydra_beam.",
    "assets/roacw/textures/mob_effect/pestilence_cloak_buff.",
    "assets/roacw/geo/entity/summon/",
    "assets/roacw/textures/entity/summon/",
)
exact = {
    "assets/roacw/animations/entity/earthly_virtue_shards.animation.json",
    "assets/roacw/animations/entity/impaling_column_shards.animation.json",
    "assets/roacw/animations/entity/endo_hydra_body.animation.json",
    "assets/roacw/animations/entity/endo_hydra_head.animation.json",
}
count = 0
with ZipFile(args.jar) as archive:
    for entry in archive.infolist():
        name = entry.filename
        if entry.is_dir() or not (name.startswith(prefixes) or name in exact):
            continue
        parts = PurePosixPath(name).parts
        if ".." in parts or "\\" in name:
            raise ValueError("Unsafe archive path: " + name)
        target = root.joinpath(*parts)
        if not target.resolve().is_relative_to(root):
            raise ValueError("Unsafe destination: " + name)
        data = archive.read(entry)
        if target.exists() and target.read_bytes() == data:
            continue
        if target.exists():
            raise ValueError("Refusing to overwrite modified resource: " + str(target))
        target.parent.mkdir(parents=True, exist_ok=True)
        target.write_bytes(data)
        count += 1
print(f"Imported {count} original spell visual resources. No build was run.")
