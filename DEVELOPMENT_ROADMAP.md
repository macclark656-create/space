# DEVELOPMENT ROADMAP

Target: playable core first, then expand breadth. Use original code and replacement art; reference mods inform gameplay goals and progression structure.

## Boss encounters

| Encounter inspiration | Internal ID | Stage | Environment |
|---|---|---:|---|
| Desert Scourge | dune_wyrm | 1 | Desert |
| Calamitas Clone | ember_echo | 2 | Overworld |
| Leviathan + Anahita | tidebreaker (two entities, one encounter) | 2 | Ocean |
| Providence | profaned_seraph | 3 | Overworld, day |
| Devourer of Gods | star_devourer | 4 | Overworld, night |
| Yharon | cinder_drake | 4 | Jungle |
| Exo Mechs | ironclad_trinity | 5 | Overworld |
| Supreme Witch, Calamitas | ashen_witch_queen | 5 | Overworld |

The two stage-5 encounters are independent of each other; each requires the stage-4 progression.

## Implementation order

1. Foundation: progression tracking, summon framework and documentation.
2. Validate the build and fix compile errors; configure Create/GeckoLib dependencies correctly.
3. Implement dune_wyrm end-to-end as the quality baseline.
4. Implement remaining encounters in progression order.
5. Add armor sets and set bonuses; implement Exo-Tech manufacturing through Create processing.
6. Integrate Iron's Spells materials/spells; add sounds, particles, balancing and polish.
7. Test multiplayer, performance, persistence, recipes and all summon conditions.
