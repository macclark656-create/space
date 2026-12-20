# KNOWN ISSUES

- The new boss foundation patch has not yet been compiled; run CI and address any NeoForge 1.21.1 API issues.
- BossSummonItem is not registered for any boss yet because boss entity types do not exist.
- Boss entities, custom 3D models, animations, AI, boss bars, sounds and particles remain unimplemented.
- Armor models and textures still need the planned custom implementations.
- libs/ is populated by scripts/fetch-deps.sh; Create 6.0.10 and GeckoLib 4.9.6 are listed in deps.tsv, but build.gradle currently uses compileOnly fileTree(libs). Verify development/runtime dependency setup.
- neoforge.mods.toml does not yet declare Create or GeckoLib dependencies.
- The repository contains Create-Cosmonautics-main.zip at its root; it appears unrelated to the mod build and should be reviewed before removal.
- Exo-Tech: uses vanilla humanoid armor layers (no custom 3D armor model yet); textures are procedurally generated placeholders.
- Exo-Tech: not yet gated behind a boss material; recipes use ash ingot, brass, iron and Create parts only.
- Exo Discharge: obtainable only via creative-tab scrolls for now (no survival source); Iron's API usage not yet compiled.
- Create is now a required dependency; verify the `[6.0.0,)` version range matches the installed Create.
