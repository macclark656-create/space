# Exo-Tech Texture Workflow Note

## Confirmed working state

- The original JAR geometry file `assets/roacw/geo/item/armor/mars_armor.geo.json` imports into Blockbench with the correct placement.
- The original `mars_armor.png` texture displays correctly on the geometry.
- The original `mars_armor_glowmask.png` is a separate mask and must not replace the base texture.
- A brightened preview texture was generated for visual inspection only. It does not provide actual emissive lighting.

## Do not repeat previous mistakes

- Do not convert or rebuild the Mars geometry.
- Do not change its bone hierarchy, pivots, cube positions, or UVs.
- Do not assign the glow mask as the base texture.
- Preserve the original base texture and mask separately.

## Next implementation step

Implement the original glow mask in the Minecraft 1.21.1 NeoForge renderer as an emissive pass. Verify in-game before marking the glow effect complete.

## Remaining source armor work

Use the source inventory in `docs/source-armor-asset-inventory.md`. Repeat the texture inspection process for the other source JAR armor models, retaining original geometry and UVs. Confirm each model visually in Blockbench before declaring it done.
