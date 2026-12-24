# Ashen Remnants

A faithful recreation of approved *Remnants of a Cruel World* content and progression for Minecraft 1.21.1 / NeoForge 21.1.266, targeting Java 21 and Iron's Spells 'n Spellbooks integration.

The supplied reference JAR, screenshots, and videos are behavior/design references. The JAR declares All Rights Reserved: do not transplant its proprietary source code or redistribute its assets without permission. Recreate implementation code and assets independently; use authorized project assets and owner-provided references.

## Approved scope

- Eight encounters: Desert Scourge; Calamitas Clone; The Leviathan + Anahita (one combined encounter); Providence; Devourer of Gods; Yharon; Exo Mechs; Supreme Witch, Calamitas.
- Ten owner-approved armor sets: Catastrophe, Cataclysm, Auric Tesla, Demonshade, Exo-Tech / Mars, Earthen Paladin, Plaguebringer, Arsenal T1, Fearmonger, and Distorted Envoy.
- The inspected RoACW JAR armor package contains class groups for Auric Tesla, Mars, Earthen Paladin, Plaguebringer, Arsenal T1, Fearmonger, and Distorted Envoy. Catastrophe, Cataclysm, and Demonshade remain in the owner-approved lineup but were not found as armor classes in that JAR package; use other approved references for their implementation.
- Ashen Plate and Voidweave remain excluded.
- Unique summoning item per boss; bosses spawn in the world without special arenas.
- Detailed Minecraft-style 3D models, recognizable silhouettes, distinct attacks/effects, and 2–4 player multiplayer support.
- Create automation and Exo Mechs progression gating for Exo-Tech; retain specified Iron's Spells integration.

See [Issue #3](https://github.com/macclark656-create/space/issues/3), `PROJECT_REQUIREMENTS.md`, and [the armor ability reference audit](docs/armor-abilities-reference-audit.md) for authoritative scope and source findings.

## Current foundation

- Four Exo-Tech armor items, Create mechanical-crafting recipes, Exo Mechs Core item, and Iron's Spells Exo Discharge spell.
- Auric Tesla, Arsenal T1, Earthen Paladin, Plaguebringer, Fearmonger, and Distorted Envoy have four registered armor items and renderer classes; this does not mean their reference abilities are implemented.
- Server-side Exo-Tech passive effects currently exist: visor night vision, cuirass resistance, greaves jump boost, and treads slow falling.
- Mars full-set flight currently has a 60-second airborne budget and 60-second recharge; the HUD status message has been added in source but awaits the current CI result and in-game verification.
- Mars cannons have server-authoritative summon/attack/target payloads. Their visual aiming and combat still require in-game verification.
- Boss progression enum, persistent progression data, generic summon-item foundation, and debug command.
- Resource validation for JSON syntax, duplicate keys, language entries, recipe type IDs, and local item-model texture references.

## Armor ability reference constants

- Auric Tesla chestplate tooltip: lethal-hit revive to 5 hearts, Auric Charge, 5-minute cooldown. Full-set dash creates eight God Killer Darts; compiled code sets a 24-block target search radius. Remaining dash constants still require bytecode audit.
- Earthen Paladin compiled pulse: 15-second duration, 60-second cooldown, 10-block ally radius. Tooltip says 5 minutes; compiled implementation is the default.
- Plaguebringer compiled jet boost: 20-second duration, 90-second cooldown. Tooltip says 5 minutes; compiled implementation is the default.
- Arsenal T1 shock defense must be restricted to the intended Arsenal weapon effect.
- Fearmonger and Distorted Envoy have no confirmed unique armor ability yet; continue auditing before deciding absence.
- Mars flight is an owner-approved limited adaptation, not the source JAR's infinite flight tooltip behavior.

## Build

Requirements: Java 21 and Gradle 8.10+.

```sh
./scripts/fetch-deps.sh
gradle build
```

GitHub Actions performs dependency setup and builds the JAR.

## Verification status

- **Latest CI build:** GitHub Actions run `51458243656` succeeded on current `main` commit `148b873d3007c289fc8d80d37a1999f2d1e3c26e` ([workflow run](https://github.com/macclark656-create/space/actions/runs/51458243656)). Java 21 setup, dependency fetch, resource generation/validation, Gradle build, JAR packaging, reference extraction, and JAR audit steps all passed. This confirms build/resource-pipeline success only, not gameplay.
- In-game and multiplayer verification of armor abilities is not yet recorded.
- See `PROGRESS.md`, `KNOWN_ISSUES.md`, and `DEVELOPMENT_ROADMAP.md` for current status.
