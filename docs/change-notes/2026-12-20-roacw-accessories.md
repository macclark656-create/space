# Add RoACW-inspired accessories

Date: 2026-12-20

## Reference inventory

Inspected the owner-provided RoACW 1.2.4 JAR. Its Curios resources identify five affinity rings and these non-weapon accessories: Alchemical Decanter, Auric Codex, Earthen Paladin Oath, Eldritch Soul Artifact, Ethereal Talisman, Evasion Scarf, Nightmare Tome, Statis Curse, and Wings of Rebirth.

## Implemented in Ashen Remnants

- Registered all 14 accessory items in `ModItems` and added them to the Ashen Remnants creative tab.
- Implemented original attribute-based passive effects using the existing Accessories integration and Iron's Spells attributes where available.
- Added localized names and item model JSON files for all 14 items.
- Added shaped crafting recipes for all 14 items using vanilla and existing Ashen Remnants materials.
- Added Accessories item tags assigning the five rings to `ring`, Alchemical Decanter/Eldritch Soul Artifact/Ethereal Talisman to `belt`, Auric Codex/Earthen Paladin Oath/Nightmare Tome to `charm`, Evasion Scarf/Statis Curse to `necklace`, and Wings of Rebirth to `back`.
- Recipe progression: Auric Codex and Wings of Rebirth require the Exo Mechs Core; this currently makes them late-game recipe gates, but survival acquisition of the core remains a separate unfinished boss-progression task.

## Design and licensing boundary

- These are original Ashen Remnants item registrations, recipes, and attribute effects guided by the JAR's item identities and accessory grouping.
- No JAR textures, models, recipes, or compiled code were copied into the project.
- The current item models use vanilla Minecraft item textures as temporary visual stand-ins. Original item artwork and wearable 3D accessory renderers are still outstanding.
- Weapon-associated Curios (Burst Sheath, Elemental Gauntlet, Elemental Quiver, and High Ruler Shield) were not added in this slice.

## Verification

- Resource JSON and Java compilation must be checked by the GitHub Actions run triggered by these commits.
- The slot tags follow Accessories' documented `data/<namespace>/tags/item/<slot>.json` binding format and its built-in `ring`, `belt`, `charm`, `necklace`, and `back` slots. Runtime slot loading and equip behavior still require in-game verification.
- No in-game crafting, slot compatibility, balance, or visual verification is claimed.
- Confirm Accessories slot availability and test that each modifier is active only while equipped. Review all attribute magnitudes in-game before treating them as final.
