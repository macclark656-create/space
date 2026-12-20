# Development Log — Ashen Remnants

This log records what is working, what is incomplete or broken, and what should happen next. It separates confirmed facts from items that still need verification.

Last updated: 2026-12-19

## What is good

- The project repository is established: `macclark656-create/space`.
- The target platform is defined: Minecraft 1.21.1, NeoForge 21.1.266, Java 21.
- A GitHub Actions build workflow already exists and a previous version of the project built successfully before the latest boss-foundation patch.
- The build workflow uses Java 21 and Gradle 8.10.2.
- Dependency-fetching support exists through `scripts/fetch-deps.sh`.
- The project has a documented scope and progression plan for all eight selected boss encounters.
- The boss progression foundation has been written: `BossType`, stage/prerequisite data, `BossProgressData`, a death-tracking hook, a generic `BossSummonItem` class, and a debug command.
- The project now has roadmap, progress, changelog, known-issues, and technical-documentation files.
- The planned final-stage encounters, Exo Mechs and Supreme Witch, Calamitas, are independent of each other after the required earlier progression.

## What is bad, incomplete, or not yet verified

- **The latest boss-foundation patch has not been confirmed to compile.** The earlier successful build does not prove that the new files compile.
- No boss entity types are registered yet.
- No actual boss summoning items are registered yet; the generic summon-item class is only a foundation.
- Boss models, textures, animations, AI, attacks, phases, health bars, sounds, and particles are not implemented yet.
- The planned armor models, textures, abilities, and complete set bonuses are not implemented yet.
- Auric Tesla, Demonshade, and Exo-Tech armor still need implementation.
- Create-based Exo-Tech manufacturing is not implemented yet.
- Iron's Spells 'n Spellbooks content integration is still planned.
- The dependency setup needs review: Create 6.0.10 and GeckoLib 4.9.6 are listed in `deps.tsv`, while `build.gradle` currently uses `compileOnly fileTree(libs)`. Confirm that dependencies are fetched and available in the correct development and runtime configurations.
- `neoforge.mods.toml` does not yet declare Create or GeckoLib dependencies; decide and implement the correct mandatory/optional dependency declarations.
- The repository contains `Create-Cosmonautics-main.zip`, which appears unrelated to the mod. Review it before deciding whether it should remain.
- No in-game testing of the new boss foundation has been recorded.

## Next actions (in priority order)

1. Run the current GitHub Actions build against the latest commit. Record the exact result and fix all compile errors.
2. Verify dependency fetching and runtime loading for NeoForge, Create, and GeckoLib.
3. Review the unrelated ZIP file and confirm whether it belongs in the repository.
4. Register and test the first complete encounter end-to-end: entity type, summon item, model, animation, AI, attacks, drops, progression, and boss bar.
5. Only after the first encounter works, use it as the implementation pattern for the remaining seven encounters.
6. Add armor and equipment in progression order, then implement and test Create-based Exo-Tech manufacturing.
7. Test persistence, multiplayer behavior, recipes, summon restrictions, rendering, and performance.

## Verification rules

Use these labels in future updates:

- **Planned** — not implemented.
- **Written** — source files exist, but no successful build is confirmed.
- **Compiled** — the current source successfully builds.
- **Tested** — the feature has been exercised in a test environment.
- **Verified in-game** — the feature has been checked in Minecraft itself.

Never treat an earlier successful build as proof that later commits compile. Never describe a feature as working merely because its class or documentation exists.

## Session notes

### 2026-12-19 — Foundation review

- Good: the repository contains the boss-progression foundation and project tracking documents.
- Bad: the foundation has not yet been compiled; boss entities and actual summon registrations are still absent.
- Result: no new build or in-game verification is claimed in this log.
- Next milestone: get a clean CI build, then complete and test the first boss encounter.
