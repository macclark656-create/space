# Use original RoACW accessory inventory icons

- Corrected the four accessory item models to reference the exact GUI/inventory sprites shipped by the installed RoACW mod namespace:
  - Elemental Gauntlet: `roacw:item/elemental_gauntlet_gui`
  - Elemental Quiver: `roacw:item/elemental_quiver_gui`
  - Burst Sheath: `roacw:item/burst_sheath_gui`
  - High Ruler Shield: `roacw:item/high_ruler_shield_gui`
- Verified each texture path exists in `roacw-1.2.4.jar` under `assets/roacw/textures/item/`.
- Removed the four earlier locally redrawn PNGs; no copied JAR texture files are included in this repository. Minecraft resolves the original sprites from the RoACW mod at runtime.
- This supersedes the previous redraw-only icon pass. No registry entries, recipes, gameplay behavior, or armor assets were changed.
- Build and in-game verification pending; RoACW must be installed alongside Ashen Remnants for these cross-mod texture references to resolve.
