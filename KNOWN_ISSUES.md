# KNOWN ISSUES

Status cross-checked against `PROGRESS.md` and source notes on 2026-12-21. Re-check these items as implementation advances.

## Exo-Tech — first priority

- Four Exo-Tech armor items and four Create mechanical-crafting recipes are registered. A first-pass GeckoLib renderer references the Mars geometry/base texture, but equipped rendering is not in-game verified. The renderer factory is now marked `@OnlyIn(Dist.CLIENT)` (commit `feea121bfde5d8574c910ec9b85991a987e31e52`) as a classloading-safety measure; dedicated-server startup and client rendering still need testing. Armor-slot alignment also needs testing. Inventory art remains basic.
- The item controller still returns `PlayState.STOP`, the renderer returns no animation resource, and no emissive glow-mask pass exists.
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
- Build run #109 passed the resource validator, Java 21 setup, Gradle JAR build, and artifact upload for its recorded commit. Later code changes still need their own CI run. No successful in-game or multiplayer test is recorded.
- Automated gameplay tests are absent.
- The repository contains `Create-Cosmonautics-main.zip` at its root; review whether it is still needed before removing it.

## Reference extraction findings — 2026-12-21

- The RoACW 1.2.4 reference extraction audit is recorded in `docs/roacw-reference-extraction-audit.md`.
- The JAR has 12 weapon geometry references, two spell geometry references, multiple animated spell texture groups, and 22 exact animation JSON files under its animations directory.
- Mars armor's source animation file has an `idle` identifier but no bone channels. Do not report source animation integration as complete.
- Exo-Tech's separate glow-mask texture is in the mod resource tree, but an emissive render pass is absent.
- `ExoDischargeSpell` is the only inspected Ashen Remnants spell implementation in this slice. Its survival acquisition path remains incomplete, and no source spell geometry is connected to a project projectile renderer.
- Weapon and spell references have not yet been mapped to approved in-mod items/entities. Do not invent source-to-project mappings.
