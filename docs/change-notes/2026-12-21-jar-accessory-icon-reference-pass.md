# Remaining inventory icons: original RoACW JAR sprite references

- Audited the remaining Ashen Remnants item models against the exact texture/model resources in `roacw-1.2.4.jar`.
- Updated matching item models to reference original RoACW textures at runtime rather than local redraws:
  - Five affinity rings (Brimstone, Dragonfire, Earthen, Exo, Plague).
  - Alchemical Decanter GUI icon.
  - Auric Codex GUI icon.
  - Four Auric Tesla armor inventory textures (boots, cuirass/chestplate, royal helm/helmet, cuisses/leggings).
  - Earthen Paladin Oath, Eldritch Soul Artifact, Ethereal Talisman, Evasion Scarf, Nightmare Tome, Statis Curse, and Wings of Rebirth GUI icons.
  - Exo Circuit now references the JAR's Mysterious Circuitry sprite.
  - Exo Plating now references the JAR's Dubious Plating sprite; the old local Exo Plating icon was removed so there is one plating sprite.
- The four previously corrected accessories (Elemental Gauntlet, Elemental Quiver, Burst Sheath, High Ruler Shield) remain linked to their original RoACW GUI textures.
- Removed superseded local PNGs for these items. No JAR artwork was copied into this repository; all models resolve the original RoACW assets from the installed mod.
- Left custom Ashen Remnants items without a verified one-to-one JAR equivalent unchanged. Kept the user-supplied Exo Prism icon for Exo Mechs Core and did not touch the Exo-Tech wearable model/texture.
- Build and in-game rendering verification pending. RoACW must be installed alongside Ashen Remnants.
