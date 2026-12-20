# Ashen Remnants — implementation status

Last checked: 2026-12-20. This file distinguishes source presence, CI compilation, and actual in-game verification.

## Verified repository state

- Minecraft 1.21.1 / NeoForge 21.1.266 / Java 21 target.
- GitHub Actions build run **#38** completed successfully: dependency fetch, Java/Gradle setup, JAR build, and artifact upload all passed.
- CI compilation is not gameplay verification. No successful in-game or multiplayer test has been recorded.
- Four Exo-Tech armor items, their item models/textures, armor material, per-piece attribute modifiers, full-set modifiers, and four Create mechanical-crafting recipes are present.
- Exo Discharge is registered with Iron's Spells and exposed through five test scrolls in the creative tab.
- Boss progression enum, world-wide progression data, generic summon-item class, and a debug command are present as foundations.

## Recent code maintenance

- Boss summon environment checks compare the dimension resource key by value rather than relying on object identity.
- Armor set bonuses are reconciled on the server each player tick as well as on equipment changes, so transient bonuses are restored after player data loads. This has been committed; CI for the latest commit is pending.
## Remaining work — not complete

| Area | Current state |
|---|---|
| Exo-Tech detailed custom 3D equipped model | Not implemented; current armor uses the vanilla humanoid armor layer |
| Reference-matched Exo-Tech textures and inventory art | Existing assets are tiny/basic and need replacement |
| Four distinct player-facing Exo-Tech piece abilities | Not complete; existing per-piece attributes are not the requested complete abilities |
| Exo-Tech progression gate | Not complete; recipes are not gated by an Exo Mechs drop |
| Exo Discharge survival acquisition | Not complete; current scroll access is creative-tab testing only |
| Auric Tesla and Demonshade sets | Not implemented |
| Other reference-matched armor sets and custom models | Not implemented |
| Eight boss entity types, models, animations, AI, attacks, phases, boss bars, sounds, loot | Not implemented |
| Registered boss summon items linked to real entity types | Not implemented |
| Multiplayer encounter scaling and gameplay validation | Not tested |
| Optional Create/Accessories compatibility | Not complete; both are currently declared required in mod metadata |
| Automated gameplay tests | None; Gradle test task has no test sources |

## Next implementation sequence

1. Finish Exo-Tech as a playable set: detailed original 3D model/rendering, faithful newly authored textures, four actual piece abilities, Create-only recipes, Exo Mechs progression gate, and survival spell acquisition.
2. Implement the remaining armor sets in the approved order, preserving the reference appearances while implementing approved ability redesigns for Auric Tesla and Demonshade.
3. Implement the eight approved boss encounters end-to-end, beginning with Desert Scourge, then following the approved progression order.
4. Recreate the approved spell and weapon behaviors, then complete recipes, loot, sounds, particles, and progression.
5. Validate resource loading, client/server startup, survival recipes, boss encounters, persistence, and 2–4 player multiplayer in-game.

Do not label a feature complete merely because its registry entry, recipe JSON, or source class exists. Mark it **verified in-game** only after an actual game test.
