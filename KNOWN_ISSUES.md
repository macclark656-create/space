# KNOWN ISSUES

Status cross-checked against `PROGRESS.md` and the source tree notes on 2026-12-20. Re-check these items as implementation advances.

## Exo-Tech — first priority

- Four Exo-Tech armor items and four Create mechanical-crafting recipes are registered, but the current item presentation is still flat/basic and the equipped armor uses the vanilla humanoid armor layer. Detailed custom 3D geometry, inventory art, textures, and equipped rendering remain outstanding.
- Distinct passive effects are present server-side: visor night vision, cuirass resistance, greaves jump boost, and treads slow falling. These are an initial implementation, not verified final player-facing abilities; test and refine their balance, feedback, and behavior in-game.
- The Exo Mechs Core item is registered and required by the four mechanical-crafting recipes, but no Exo Mechs encounter exists to provide it as a survival progression drop.
- Exo Discharge is registered with Iron's Spells and currently exposed through creative-tab test scrolls. A balanced survival acquisition path is missing.
- Verify all Create recipes and automation chains in a running game.

## Remaining armor

- Catastrophe, Cataclysm, Auric Tesla, and Demonshade are not implemented as complete playable sets.
- Ashen Plate and Voidweave foundations exist, but source-matched detailed 3D models, textures, visual effects, and full in-game validation remain outstanding.
- Demonshade must be recreated from the owner's supplied sprite/reference. Previous generic drafts were rejected and are not approved.

## Boss encounters

- Boss progression types, persistent progression tracking, generic summon-item framework, and a debug command exist as foundations.
- The eight actual boss entity types, custom models, animations, AI, attack phases, boss bars, sounds, particles, loot, and complete encounter behavior remain unfinished.
- Unique registered summoning items must be linked to each implemented entity. Leviathan and Anahita must remain one combined encounter with two entities.
- Multiplayer scaling and 2–4 player encounter testing remain outstanding.

## Weapons, spells, and progression

- Weapon, spell, projectile, and accessory foundations are not equivalent to complete reference-matched behavior.
- Implement signature attacks, animations, projectile behavior, sounds, effects, drops, recipes, and progression links; test in-game.
- Survival acquisition and Create progression paths need end-to-end validation.

## Integration and validation

- `deps.tsv` and `scripts/fetch-deps.sh` provide pinned compile-time jars, and `build.gradle` currently declares them with `compileOnly`. Confirm the correct development/runtime arrangement before relying on local game launches.
- Create and Accessories are declared as required mod dependencies in `META-INF/neoforge.mods.toml`; optional-compatibility behavior still needs review against the requirement to preserve compatibility without making optional integrations mandatory.
- CI build run #50 passed, including the original resource validation and JAR artifact upload. The expanded geometry/bone/PNG-dimension checks were added afterward and are awaiting their first CI result. No successful in-game or multiplayer test is recorded.
- Automated gameplay tests are absent.
- The repository contains `Create-Cosmonautics-main.zip` at its root; review whether it is still needed before removing it.
