"""Inspect local reference JAR or built mod JAR without extracting assets.

Usage: python scripts/audit_spell_resources.py path/to/file.jar
Reports resource presence and animation names only, not gameplay correctness.
"""
import argparse
import json
from pathlib import Path
from zipfile import ZipFile, BadZipFile

EXPECTED_ICONS = (
    "burning_meteor", "earthly_virtue", "impaling_column",
    "pestilence_cloak", "summon_belladonna_spirit", "summon_dark_raven",
    "summon_endo_hydra", "summon_mini_plaguebringer",
    "summon_plague_charger", "summon_virili",
)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("jar", type=Path)
    args = parser.parse_args()
    try:
        with ZipFile(args.jar) as jar:
            names = set(jar.namelist())
            print("Reference spell icon presence (RoACW namespace):")
            for name in EXPECTED_ICONS:
                path = f"assets/roacw/textures/gui/spell_icons/{name}.png"
                print(f"  {name}: {'present' if path in names else 'missing'}")
            print("Spell icon files across namespaces:")
            for path in sorted(names):
                if "/spell_icons/" in path and path.endswith(".png"):
                    print(f"  {path}")
            print("Armor animation files and animation names:")
            for path in sorted(names):
                if "/animations/" not in path or "armor" not in path or not path.endswith(".json"):
                    continue
                try:
                    data = json.loads(jar.read(path))
                    animations = data.get("animations", {})
                    print(f"  {path}: {', '.join(sorted(animations))}")
                except (ValueError, AttributeError, TypeError) as exc:
                    print(f"  {path}: invalid animation JSON ({exc})")
    except (OSError, BadZipFile) as exc:
        parser.exit(1, f"Cannot read JAR: {exc}\n")
    print("Presence does not establish rendering, behavior, or permission to redistribute.")


if __name__ == "__main__":
    main()
