# Reference armor audit

Inspected the supplied RoACW 1.2.4 JAR. This is an asset inventory, not a claim that the assets are integrated or that a set is complete. Verify redistribution rights before copying assets.

## Geometry files

Under `assets/roacw/geo/item/armor/`:

- `arsenal_t1_armor.geo.json`
- `arsenal_t1_armor_alt.geo.json`
- `auric_tesla_armor.geo.json`
- `auric_tesla_armor_capeless.geo.json`
- `distorted_envoy_armor.geo.json`
- `earthen_paladin_armor.geo.json`
- `fearmonger_armor.geo.json`
- `mars_armor.geo.json`
- `plaguebringer_armor.geo.json`

## Confirmed Auric Tesla resources

- `assets/roacw/animations/auric_tesla_armor.animation.json`
- `assets/roacw/textures/item/armor/auric_tesla_armor.png` and `auric_tesla_armor_glowmask.png`
- Item model and texture names: `auric_tesla_boots`, `auric_tesla_cuirass`, `auric_tesla_cuisses`, `auric_tesla_royal_helm`.
- Matching recipe files under `data/roacw/recipes/`.

## Remaining verification

Issue #3 is authoritative. Active sets are Catastrophe, Cataclysm, Auric Tesla, Demonshade and Exo-Tech. Do not infer a one-to-one mapping between other source names and these sets. Verify source references and approved mappings before implementation. Ashen Plate and Voidweave are excluded. Check model alignment, textures, animation binding, equipment bonuses, recipes and multiplayer in game. No build or in-game test was performed for this audit.
