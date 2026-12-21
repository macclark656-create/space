# Armor work checkpoint — 2026-12-21

## Auric Tesla assets staged
- Reused existing independently authored files already in GitHub:
  - `assets/blockbench/auric_tesla/auric_tesla_armor.geo.json`
  - `assets/blockbench/auric_tesla/auric_tesla_armor.png`
- Added runtime copies:
  - `src/main/resources/assets/ashenremnants/geo/armor/auric_tesla_armor.geo.json`
  - `src/main/resources/assets/ashenremnants/textures/armor/auric_tesla_armor.png`
- Geometry pivots, cube positions, and UVs were preserved.
- This is not yet a playable armor set. Item/material registrations, renderer integration, recipes/progression, and in-game verification remain.

## Ashen Plate and Voidweave removed
- Neither set has matching source armor assets in the RoACW 1.2.4 JAR.
- Removed their item registrations and material registrations.
- Deleted their item models, item textures, armor layer textures, and eight crafting recipes.
- This corrects the previous note that incorrectly said no implementation files existed.

## Scope
- Active armor lineup remains Exo-Tech, Auric Tesla, Demonshade, Catastrophe, and Cataclysm.
- Demonshade was deliberately deferred and left untouched in this work slice.
- No build or in-game test was run. Do not claim the armor work is complete or build-verified.
