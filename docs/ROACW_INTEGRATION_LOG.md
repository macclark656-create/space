# RoACW integration log

## 2026-12-22
- Registered eleven source weapon IDs in the main creative tab in ModItems.java (commit a00f677). These currently use generic sword behavior, not their original abilities. Registration alone does not establish in-game visibility or correct rendering.
- Added scripts/import-roacw-assets.py (commit 41199f4). It copies original asset resources from the supplied RoACW 1.2.4 JAR while preserving the roacw namespace.
- Extended the importer to include data/roacw/ as well as assets/roacw/ (commit cf34025). This is an import utility, not an executed import or a version migration.
- Source JAR targets Forge 1.20.1; this project targets NeoForge 1.21.1. Imported data and assets require compatibility review. Original Java classes cannot simply be copied into the new runtime.

## Remaining work
- Run the importer against the original JAR in the build environment and inspect the resulting resources.
- Integrate original weapon geometry, textures, inventory icons, and rendering; check all referenced resource IDs.
- Port unique weapon behavior and spell bindings to the current APIs. Belladonna Spirit Staff originally uses a level 5 summon spell.
- Inspect source armor sets, including Catastrophe and Cataclysm, and port their geometry, textures, icons and effects.
- Review recipes, spells, dependencies and data format changes before enabling imported data.
- Build the mod, test in game, and publish a verified JAR artifact. No finished build is claimed by this log.

Append future changes, commit IDs, tests and remaining blockers here.
