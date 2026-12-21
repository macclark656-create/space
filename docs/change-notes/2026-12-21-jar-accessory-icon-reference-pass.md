# JAR accessory icon reference pass

- Inspected `roacw-1.2.4.jar` `ROACWItemRegistry` and verified these registered Curios: `elemental_gauntlet`, `elemental_quiver`, `burst_sheath`, and `high_ruler_shield`.
- Reviewed the JAR's GUI sprites, item textures, and item models for visual reference. The distributed project uses newly drawn 16x16 pixel icons rather than copied JAR sprite files, respecting the JAR's All Rights Reserved notice.
- Added matching generated-item model JSON files for all four icons.
- These are visual resource assets only. No item registrations, equipment behavior, weapon mechanics, recipes, or gameplay effects were added. They will not appear as obtainable inventory items until separately registered/implemented.
- Build and in-game rendering validation pending.
