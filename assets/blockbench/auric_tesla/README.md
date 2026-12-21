# Auric Tesla armor — first model port

This is the first one-at-a-time armor model task for Ashen Remnants.

## Source findings

The supplied RoACW 1.2.4 archive contains the original Auric Tesla model files:

- `assets/roacw/geo/item/armor/auric_tesla_armor.geo.json` — 41 bones and 74 cubes.
- `assets/roacw/geo/item/armor/auric_tesla_armor_capeless.geo.json` — 40 bones and 73 cubes.
- `assets/roacw/textures/item/armor/auric_tesla_armor.png` — 256×256 armor atlas.
- `assets/roacw/textures/item/armor/auric_tesla_armor_glowmask.png` — glowmask.
- Individual item icons: royal helm, cuirass, cuisses, and boots under `assets/roacw/textures/item/`.

The source geometry includes the articulated royal helm/plume/mask, cape, layered chestplate, segmented pauldrons, gauntlets, leg armor, and boots. Preserve its bone hierarchy, pivots, and UVs when converting it.

## Working order

1. Review the source geometry in Blockbench with no texture applied.
2. Correct the shape/hierarchy conversion until the untextured model looks right.
3. Apply the original atlas and glowmask.
4. Verify UV mapping, emissive regions, and front/side/back appearance.
5. Integrate into the NeoForge renderer only after the art review.

The earlier hand-authored geometry and 128×128 texture in this folder are **unapproved drafts** and are superseded as the source reference by the original RoACW geometry/texture set.

**Status:** source identified and indexed; not yet imported as the final runtime model, not renderer-integrated, and not verified in-game.
