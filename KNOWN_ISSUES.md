# KNOWN ISSUES

This list reflects the repository state inspected on 2026-12-20. Re-check items as implementation advances.

## Exo-Tech — first priority

- Four Exo-Tech armor items and four Create mechanical-crafting recipes are registered, but the item models still use `minecraft:item/generated` with flat placeholder-sized textures.
- Armor uses the ordinary vanilla humanoid armor layer; there is no dedicated detailed 3D armor geometry or custom equipped renderer yet.
- The current four pieces have distinct attribute modifiers, but the requested individual piece abilities are not yet implemented as complete, player-facing abilities.
- Current Exo-Tech crafting uses alloy, plating, circuit parts, and Create precision mechanisms; it is not yet gated behind the required Exo Mechs progression/drop material.
- Exo Discharge is added to creative-tab scrolls for testing. A balanced survival acquisition path is still missing.
- Verify the Create processing/assembly recipes in a running game and validate their intended automation chains.

## Boss encounters

- Boss progression types, summon-item framework, and persistent progression tracking exist as foundations.
- Boss summon items are not yet registered to implemented boss entity types.
- The eight actual boss entity types, custom models, animations, AI, attack phases, boss bars, sounds, particles, loot, and complete encounter behavior remain unfinished.
- Multiplayer scaling and full encounter testing remain outstanding.

## Integration and validation

- `deps.tsv` and `scripts/fetch-deps.sh` provide pinned compile-time jars, and `build.gradle` currently declares them with `compileOnly`. Confirm the correct development/runtime arrangement before relying on local game launches.
- Create and Accessories are declared as required mod dependencies in `META-INF/neoforge.mods.toml`; optional-compatibility behavior still needs review.
- Automated CI builds have passed on the previously inspected main commit, but there are no meaningful automated gameplay tests yet. A successful build does not prove client rendering, survival progression, or multiplayer behavior.
- The repository contains `Create-Cosmonautics-main.zip` at its root; review whether it is still needed before removing it.
