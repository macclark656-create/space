# Ashen Remnants

An original Iron's Spells 'n Spellbooks addon for Minecraft 1.21.1 / NeoForge 21.1.266, targeting Java 21.

The project follows a Calamity-inspired progression structure while using original code, names, implementation, and newly authored assets. Supplied reference visuals are used as design targets; proprietary source/assets are not transplanted.

## Current foundation

- Ashen Plate and Voidweave armor sets with attribute modifiers and set bonuses.
- Exo-Tech armor items, Create processing/mechanical-crafting recipes, and an Iron's Spells Exo Discharge spell.
- Weapons, accessories, materials, boss progression definitions, progression persistence, and a generic summon-item foundation.
- Eight approved boss encounters are documented in `DEVELOPMENT_ROADMAP.md`.

## Build

Requirements: Java 21 and Gradle 8.10+.

```sh
./scripts/fetch-deps.sh
gradle build
```

The dependency script downloads the pinned compile-time mod jars into `libs/`. GitHub Actions performs this dependency setup and builds the JAR.

## Verification status

- **CI compilation:** GitHub Actions build #38 succeeded on 2026-12-20.
- **In-game verification:** not yet recorded.
- **Automated gameplay tests:** none yet.
- **Content completeness:** work in progress. Detailed custom armor models/textures, complete Exo-Tech piece abilities and progression gating, the remaining armor sets, and all eight boss encounters are still outstanding.

See `PROGRESS.md`, `KNOWN_ISSUES.md`, and `DEVELOPMENT_ROADMAP.md` for the current implementation state and next milestones.
