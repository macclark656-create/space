# CHANGELOG

## Unreleased — Exo-Tech armor + Exo Discharge spell
- Added Exo-Tech armor set (Visor, Cuirass, Greaves, Treads), Exo Alloy Ingot, Exo Plating, Exo Circuit and transitional Incomplete Exo Circuit.
- Added Create recipes: superheated mixing, pressing, sequenced assembly, mechanical crafting.
- Added Exo-Tech set bonus (spell power, cooldown reduction, speed, fall-damage reduction).
- Added Exo Discharge spell (registered through Iron's Spells registry) and creative-tab scrolls.
- Added scripts/gen_exo_textures.py (original textures generator).
- Create is now a required dependency in neoforge.mods.toml.

## Unreleased — boss progression foundation
- Added an eight-encounter boss type registry with stages, environment rules and prerequisites.
- Kept the two final encounters independent of one another.
- Added world-wide boss defeat tracking using SavedData and an entity death hook.
- Added a reusable boss summoning item with progression, environment, duplicate and spawn-space checks.
- Added the /ashenremnants bosses progression/debug command.
- Added English localization for boss names and summoning feedback.
- Added development roadmap, progress, known-issues and technical documentation.

These additions are source-level foundation work. Compilation and in-game behavior still need validation.
