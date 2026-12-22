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

## Asset packaging update
- Commit 336cedf adds --assets-only to the importer, allowing legacy data packs to be withheld until migrated.
- Commit 41a581e adds the importer to the NeoForge build workflow, using the same source JAR path as the existing armor icon extraction step. It packages original assets under their original namespace, after resource validation and before the Gradle build.
- No workflow run was returned for commit 41a581e when checked. No successful build or in-game compatibility test has been verified. Packaging assets does not register spells, port Java behavior, or connect renderers. Legacy data remains excluded.

## Validation ordering
- Commit eb7a4ca moves original asset import before resource validation, so the validation step can inspect imported resources. No workflow run was returned for this commit at the time of checking. This does not implement unique weapon or spell behavior; those remain outstanding.

## Source weapon inventory
- Commit 844374b adds scripts/audit-roacw-weapons.py to inventory geometry, textures, item models and related assets directly from the source JAR.
- Inspection of the supplied JAR found 12 weapon geometry files, including singularity, which is not among the 11 previously registered generic swords. This is an asset inventory, not a gameplay implementation.
- The audit script has not been run in the build workflow. Weapon rendering, unique behavior and spells remain unverified and unfinished.

## Build inventory step
- Commit 999c1a0 adds the weapon audit to the build workflow and uploads its JSON inventory as a separate artifact. This is not a gameplay port. The workflow has not been verified to run successfully.

## Source weapon inventory icons
- Commit bf7b61d adds a script linking the 11 registered weapon item models to original RoACW GUI PNGs, checking each imported texture exists. Commit 8f798d1 runs it after asset import in the build workflow.
- This changes inventory models only; it does not implement held 3D rendering, abilities or spells. No build or in-game verification has been completed.

## Initial weapon hit effects

Added SourceWeaponItem and wired the 11 registered weapons to it. These are provisional vanilla status effects, not verified reproductions of RoACW attacks. Unique held models, spell casting and source-specific attack logic remain unimplemented. No successful build or in-game test has been verified.

## Source JAR spell inspection

Commit 367f3b3 records weapon spell presets and levels recovered from the original JAR's initializeSpellContainer bytecode. Eight weapons have presets: Belladonna Spirit Staff, Corvid Harbinger, Earth Splitter, Endo Hydra Staff, Murasama Blade, Phaseblade, Phaseslayer, and The Burning Sky. See docs/roacw-weapon-spells.json. These are source references only; the spell classes and their entities have not yet been ported to NeoForge 1.21.1. The provisional hit effects added earlier are not source-derived and should not be treated as faithful attacks. Original 3D rendering and attack logic still require porting and testing.
