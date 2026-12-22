#!/usr/bin/env python3
"""Read-only audit of a supplied Modrinth pack; no downloads or game launch."""
import argparse
import json
from pathlib import PurePosixPath
import zipfile


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('pack', help='Path to .mrpack file')
    args = parser.parse_args()
    with zipfile.ZipFile(args.pack) as pack:
        index = json.loads(pack.read('modrinth.index.json'))
        deps = index.get('dependencies', {})
        print('Minecraft:', deps.get('minecraft', 'not declared'))
        print('NeoForge:', deps.get('neoforge', 'not declared'))
        target = {'minecraft': '1.21.1', 'neoforge': '21.1.266'}
        matches = all(deps.get(k) == v for k, v in target.items())
        print('Target versions:', 'match' if matches else 'DIFFER')
        print('\nRelevant declared mod files:')
        prefixes = ('irons_spellbooks-', 'irons_lib-', 'irons_restrictions-',
                    'curios-', 'accessories-', 'create-')
        for entry in index.get('files', []):
            path = entry.get('path', '')
            if PurePosixPath(path).name.lower().startswith(prefixes):
                print(' ', path)
        print('\nBundled Ashen Remnants and relevant configs:')
        for name in sorted(pack.namelist()):
            lower = name.lower()
            if (lower.startswith('overrides/mods/ashenremnants') or
                lower.startswith(('overrides/config/accessories',
                                  'overrides/config/curios',
                                  'overrides/config/irons_restrictions',
                                  'overrides/config/irons_spellbooks'))):
                if not name.endswith('/'):
                    print(' ', name)
    print('\nManifest inspection only: does not establish runtime compatibility.')
    return 0 if matches else 1


if __name__ == '__main__':
    raise SystemExit(main())
