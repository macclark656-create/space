# Reference spell inventory

Source: supplied RoACW 1.2.4 JAR. This is an inventory, not an implementation or proof of gameplay behavior.

## Spell icons

Under `assets/roacw/textures/gui/spell_icons/`:

- burning_meteor
- earthly_virtue
- impaling_column
- pestilence_cloak
- summon_belladonna_spirit
- summon_dark_raven
- summon_endo_hydra
- summon_mini_plaguebringer
- summon_plague_charger
- summon_virili

These are icon names, not necessarily a complete spell registry. Other spell-related assets include burning meteor geometry and textures, earth splitter shards, earthly virtue shards, final rend textures and quick strike textures. An asset's existence does not establish its spell behavior or permission to redistribute it.

## Integration checks

For each approved spell, verify its registry entry, icon, casting animation, effects, cooldown, mana cost, targeting, sound and cleanup against the approved references. Verify compatibility with the pinned Iron's Spells version. Check server authority and multiplayer synchronization. Do not infer behavior from an icon alone. Keep implemented, compiled and in-game verified statuses separate. No build or in-game test was run for this inventory.
