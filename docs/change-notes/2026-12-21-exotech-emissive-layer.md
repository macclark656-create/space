# Change Note — Exo-Tech emissive armor layer

Date: 2026-12-21  
Branch: `main`  
Implementation commit: `5c0dc822cea174f94e8b3b51010773965565dfd4`

## Changed

- Updated `src/main/java/com/ashenremnants/client/ExoTechArmorRenderer.java`.
- Added GeckoLib 4's `AutoGlowingGeoLayer` to the Exo-Tech `GeoArmorRenderer`.
- Kept the existing Mars base texture and the separate `mars_armor_glowmask.png` resource unchanged.
- Kept the current model geometry and UV layout unchanged.

## Reference basis

The JAR audit identifies:
- `assets/roacw/geo/item/armor/mars_armor.geo.json`
- `assets/roacw/textures/item/armor/mars_armor.png`
- `assets/roacw/textures/item/armor/mars_armor_glowmask.png`

The source audit records a 256×256 texture and 53-bone / 132-cube geometry. The glow mask remains a separate resource; it was not copied or altered in this change.

## Why

GeckoLib 4 provides `AutoGlowingGeoLayer` for textures paired with a `_glowmask.png` sibling. The renderer now asks GeckoLib to render the existing mask as an emissive layer rather than treating the base texture as emissive.

## Verification

- Source/API reference checked against GeckoLib's GeckoLib 4 emissive-texture documentation.
- CI/build for this exact commit: not yet checked.
- In-game glow appearance, armor-slot alignment, and render-layer ordering: not tested.
- This does not add armor animation. The source Mars idle animation has no bone channels, so no visible animation is claimed.

## Next

Check the GitHub Actions build for this commit. If it compiles, verify the glow in a running client and then continue with the next approved armor/spell implementation slice. Do not mark the glow as in-game verified until seen in-game.
