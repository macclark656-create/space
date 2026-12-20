# KNOWN ISSUES

- The new boss foundation patch has not yet been compiled; run CI and address any NeoForge 1.21.1 API issues.
- BossSummonItem is not registered for any boss yet because boss entity types do not exist.
- Boss entities, custom 3D models, animations, AI, boss bars, sounds and particles remain unimplemented.
- Armor models and textures still need the planned custom implementations.
- libs/ is populated by scripts/fetch-deps.sh; Create 6.0.10 and GeckoLib 4.9.6 are listed in deps.tsv, but build.gradle currently uses compileOnly fileTree(libs). Verify development/runtime dependency setup.
- neoforge.mods.toml does not yet declare Create or GeckoLib dependencies.
- The repository contains Create-Cosmonautics-main.zip at its root; it appears unrelated to the mod build and should be reviewed before removal.
