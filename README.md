# Ashen Remnants

A faithful, playable recreation of the approved *Remnants of a Cruel World* content and progression for Minecraft 1.21.1 / NeoForge 21.1.266, targeting Java 21 and Iron's Spells 'n Spellbooks integration.

The supplied reference JAR, screenshots, and videos are the design and behavior references. Implementations must preserve the recognizable source designs, progression, boss identities, and combat behavior. Use source assets only where redistribution is authorized; otherwise recreate them as original assets. Do not transplant proprietary source code or silently substitute generic redesigns.

## Approved scope

- Eight encounters: Desert Scourge; Calamitas Clone; The Leviathan + Anahita (one combined encounter); Providence; Devourer of Gods; Yharon; Exo Mechs; Supreme Witch, Calamitas.
- Five active armor sets: Catastrophe, Cataclysm, Auric Tesla, Demonshade, and Exo-Tech. Ashen Plate and Voidweave were removed after checking the supplied reference JAR; neither has matching source armor resources.
- Unique summoning item per boss; bosses spawn in the world without special arenas.
- Detailed Minecraft-style 3D models, recognizable source silhouettes, distinct attacks and effects, and 2–4 player multiplayer support.
- Create automation and Exo Mechs progression gating for Exo-Tech; retain the specified Iron's Spells integration.

See [Issue #3](https://github.com/macclark656-create/space/issues/3) and `PROJECT_REQUIREMENTS.md` for the authoritative acceptance criteria.

## Current foundation

- Four Exo-Tech armor items, Create mechanical-crafting recipes, Exo Mechs Core item, and an Iron's Spells Exo Discharge spell.
- Auric Tesla has four registered armor items, a material, a GeckoLib renderer, and an independently authored 3D geometry/texture draft. The current 13-bone/19-cube model and flat swatch/motif texture are not final detailed armor art. Survival recipes, repair ingredient, final inventory art, visual-detail pass, and in-game rendering checks remain outstanding.
- Server-side Exo-Tech passive effects currently exist: visor night vision, cuirass resistance, greaves jump boost, and treads slow falling.
- Boss progression enum, persistent progression data, generic summon-item foundation, and debug command.
- Resource validation for JSON syntax, duplicate keys, language entries, recipe type IDs, and local item-model texture references.

## Build

Requirements: Java 21 and Gradle 8.10+.

```sh
./scripts/fetch-deps.sh
gradle build
```

The dependency script downloads pinned compile-time mod JARs into `libs/`. GitHub Actions performs dependency setup and builds the JAR.

## Verification status

- **CI build:** GitHub Actions build run #50 succeeded on 2026-12-20 (resource validation, dependency fetch, Java/Gradle setup, JAR build, and artifact upload).
- **In-game verification:** not yet recorded.
- **Automated gameplay tests:** none recorded.
- **Incomplete:** detailed custom 3D armor rendering and textures; full Exo-Tech ability design, progression drop, and survival spell acquisition; Catastrophe, Cataclysm, Auric Tesla, and Demonshade implementation; all eight boss entities and encounters; complete weapon/spell behavior; multiplayer and in-game validation.

A successful compile is not proof of gameplay functionality. See `PROGRESS.md`, `KNOWN_ISSUES.md`, and `DEVELOPMENT_ROADMAP.md` for status and next milestones.
