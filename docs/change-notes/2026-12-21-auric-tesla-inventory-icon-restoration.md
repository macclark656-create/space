# Auric Tesla inventory icon restoration — 2026-12-21

- Restored all four Auric Tesla armor inventory PNGs (boots, chestplate, helmet, leggings) and their item-model references from the earlier known-good repository revision a8ec597c29ba1dbf260b01e674faf4f1b7d816e9.
- This restores the local ashenremnants:item texture references rather than relying on the unavailable roacw: namespace at runtime.
- No Auric Tesla 3D armor geometry, armor texture, renderer, Exo-Tech assets, or item registration was changed.
- Verify with a build and an in-game creative inventory check; the historical assets are restored in source, but runtime appearance is not yet confirmed.
