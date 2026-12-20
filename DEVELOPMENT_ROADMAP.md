# DEVELOPMENT ROADMAP

Target: deliver a faithful, playable recreation of the reference mod's content and progression, plus only owner-approved Ashen Remnants additions. Use original implementation code and newly authored assets while matching the supplied visual references closely.

## Confirmed project requirements

See [PROJECT_REQUIREMENTS.md](PROJECT_REQUIREMENTS.md) for the owner's confirmed scope, visual-fidelity requirements, compatibility targets, multiplayer expectations, and release-quality criteria.

## Implementation order

1. **Exo-Tech first:** inspect the current implementation and installed APIs; replace placeholder textures and flat item presentation with detailed original Minecraft-style 3D armor geometry, equipped rendering, inventory icons, and faithful screenshot-matched textures.
2. Complete all four Exo-Tech piece abilities, full-set behavior, Create-only mechanical crafting for each piece, progression gating, and a survival acquisition route for Exo Discharge.
3. Complete remaining armor sets and equipment in reference progression order, matching supplied reference visuals closely. Auric Tesla and Demonshade retain their reference appearance while receiving redesigned abilities.
4. Implement the eight approved boss encounters, in the specified progression order, with reference-matched phases, AI, attacks, models, animations, boss bars, sounds, particles, summon items, loot, and progression.
5. Recreate reference spells and their combat behavior as closely as practical; implement weapon special attacks, projectiles, and animations.
6. Complete crafting, boss-drop material progression, Create processing, optional compatibility integrations, and progression guidance.
7. Validate clean builds, data/resource loading, server startup, multiplayer behavior for 2–4 players, persistence, recipes, summon conditions, and combat. Clearly distinguish CI/build validation from in-game verification.

## Approved boss encounter order

| Encounter | Internal ID | Stage | Environment |
|---|---|---:|---|
| Desert Scourge | dune_wyrm | 1 | Desert |
| Calamitas Clone | ember_echo | 2 | Overworld |
| Leviathan + Anahita (one encounter, two entities) | tidebreaker | 2 | Ocean |
| Providence | profaned_seraph | 3 | Overworld, day |
| Devourer of Gods | star_devourer | 4 | Overworld, night |
| Yharon | cinder_drake | 4 | Jungle |
| Exo Mechs | ironclad_trinity | 5 | Overworld |
| Supreme Witch, Calamitas | ashen_witch_queen | 5 | Overworld |

The two stage-5 encounters are independent of each other; each requires stage-4 progression. Do not add other bosses without approval.
