# Auric Tesla source verification — 2026-12-24

## Scope

Read-only source review and documentation checkpoint on `main`. No gameplay source, assets, recipes, or tests were changed.

## Repository state

- Starting HEAD: `e9d5253a0f8e53c9568daa9580aa4c80fe635f6d`.
- Master requirements: GitHub Issue #3.
- Minecraft 1.21.1 / NeoForge / Java 21.
- Documentation commits are listed in the session report and Git history.

## God Slayer Inferno

- Only supported reference fact available in the existing audit: duration 100 ticks.
- Trigger conditions, direct-hit/proximity application, mechanics, damage/attribute behavior, stacking/refresh, icon, and client visuals: **UNVERIFIED**.
- No authorized method-level reference inspection was available in this checkpoint. No implementation was guessed.

## God Killer Dart

- Target acquisition and homing use `Monster`.
- Proximity query and `onHitEntity` accept eligible `LivingEntity`.
- Owner and allied entities are excluded.
- Dart entity registration: `MobCategory.MISC`, 0.25×0.25 dimensions, tracking range 8, update interval 1.
- Client renderer is registered in a `Dist.CLIENT` mod-bus subscriber.
- This is source inspection only. The target-class discrepancy remains **UNVERIFIED** against reference behavior. No change was made.

## Revive / Auric Exhaustion

- Existing revive remains chestplate-only, restores 10 health, grants 300-tick Auric Charge, and uses a 6,300-player-tick persistent cooldown copied on `PlayerEvent.Clone`.
- `ModEffects` registers Auric Charge; no Auric Exhaustion effect class or registration was found.
- The root-level Exhaustion icon is outside active Ashen Remnants resources. Authorization and exact effect mechanics are not established.
- No effect or asset was added. No `src/test` directory or established focused test framework was found.

## Armor presentation

- Active renderer uses `geo/armor/auric_tesla_armor_runtime.geo.json`, the Auric texture, the idle animation, and `AutoGlowingGeoLayer`.
- Runtime geometry remains 41 bones / 74 cubes and includes cape bones.
- The separate capeless geometry is not wired into runtime resources.
- Master Issue #3 does not require a capeless option.
- Fit, alignment, front/side/back appearance, glow, animation, and cape behavior remain **UNVERIFIED** in-game.

## Recipes and repair

- Four armor-piece recipes remain **MISSING**.
- Repair material remains **MISSING/UNVERIFIED**.
- No inputs, drops, item IDs, or progression gates were invented.

## Build and runtime status

- The repository workflow runs resource validation and a Java 21 Gradle build on pushes to `main`.
- This checkpoint did not execute Gradle locally; hosted repository tools do not provide a local Gradle runtime.
- CI status for the documentation commits must be read from the corresponding Actions run; do not infer success from the commit.
- No client, dedicated-server, multiplayer, or in-game tests were performed.
