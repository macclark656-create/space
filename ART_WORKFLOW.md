# Art Branch Workflow

This branch is the dedicated home for Ashen Remnants art work: model geometry and texture files.

## Required review order

1. **Geometry first:** open the `.geo.json` in Blockbench with no texture. Check the silhouette, proportions, armor-piece separation, depth, and shape against the RoACW reference.
2. **Get the geometry looking right:** do not polish or approve the texture until the untextured model looks correct.
3. **Texture second:** apply the matching `.png` atlas after geometry review. Check UV placement, color regions, transparency, and glow/emissive areas.
4. **Final visual check:** inspect the textured model from front, side, and back.
5. **Runtime integration last:** keep art/source models separate from runtime assets until format conversion and renderer integration are verified.

## Organization

- Store every model geometry file (`.geo.json`) and its related texture files (`.png`) on this `art` branch.
- Keep each armor set, boss, and other entity in its own folder.
- Keep matching geometry and textures together; preserve original filenames where practical.
- Record whether each asset is a direct source reference, converted, or reconstructed.
- Do not mark a model complete until both geometry-first and textured reviews pass.

## Current priority: Auric Tesla

Auric Tesla is the first model. The earlier hand-made draft is unapproved and should be replaced or refined using the original RoACW geometry and textures as the reference. Work on one model at a time.
