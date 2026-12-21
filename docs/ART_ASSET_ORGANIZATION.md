# Art Asset Organization and Review Notes

Branch: `main`

## Current repository layout

The original RoACW reference assets are already present in the repository in these locations:

- Geometry: `geo/`
  - Armor models: `geo/item/armor/`
  - Curios: `geo/item/curio/`
  - Weapons: `geo/item/weapon/`
  - Entities and projectiles: `geo/entity/`
  - Spells: `geo/spell/`
- Original armor textures and glow masks: repository-root `armor/`
- Other original textures: repository-root folders such as `weapon/`, `entity/`, `particle/`, `gui/`, and `mob_effect/`
- Working Blockbench models: `assets/blockbench/<model-name>/`

Do not move the existing source folders just to make the layout look neater. Existing model/resource references may depend on these paths. Keep the original source files intact and use the Blockbench folders for reviewed working copies.

## Geometry-first workflow

1. Work on one armor model at a time, starting with Auric Tesla.
2. Copy the relevant source geometry into its own `assets/blockbench/<model-name>/` working folder. Preserve the source file and record its original path.
3. Review the untextured geometry first: overall silhouette, scale, proportions, front/side/back shape, armor-piece separation, pivots, and depth.
4. Do not apply or adjust textures until the geometry has been reviewed and approved.
5. After geometry approval, apply the matching original texture and glow mask. Then check UV placement, color accuracy, transparency, and emissive areas.
6. Only after the textured model is reviewed should it be considered ready for runtime integration.

## Auric Tesla source set

Geometry:
- `geo/item/armor/auric_tesla_armor.geo.json`
- `geo/item/armor/auric_tesla_armor_capeless.geo.json`

Textures:
- `armor/auric_tesla_armor.png`
- `armor/auric_tesla_armor_glowmask.png`
- `auric_tesla_royal_helm.png`
- `auric_tesla_cuirass.png`
- `auric_tesla_cuisses.png`
- `auric_tesla_boots.png`

Use the matching source texture set and preserve the original hierarchy, pivots, UVs, and distinctive armor details when converting or adapting the model. The capeless geometry is a separate source variant; do not discard it.

## Current Blockbench working copies

- `assets/blockbench/auric_tesla/auric_tesla_armor.geo.json`
- `assets/blockbench/demonshade/demonshade_armor.geo.json`

Treat these as working copies, not proof that the source models have already passed geometry review. In particular, compare the Auric Tesla working copy against the original source geometry before approving it.

## Rules

- Keep all project work and art assets on `main`.
- Preserve original source files; do not overwrite them with converted or reconstructed models.
- Keep each model in its own Blockbench folder.
- Label each asset as original source, converted source, or reconstructed.
- Never claim a model is approved or works in-game solely because it exists or the project builds.
- Do not begin texturing until the geometry review is complete.
