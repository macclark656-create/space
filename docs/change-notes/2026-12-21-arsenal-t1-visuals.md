# Arsenal T1 visual implementation

- Added original segmented armor geometry, a GeckoLib renderer and item integration.
- Added a Gradle resource generator for a palette atlas, emissive mask and four inventory icons. Item models reference the generated icons.
- CI generates these resources before validating local texture references.
- The reference JAR was inspected for general design; no reference geometry or textures were copied into these new resources.
- Exo-Tech, Arctic, Demonshade and gameplay are unchanged.

## Verification outstanding

The geometry and artwork are an initial original visual implementation, not a verified recreation. Build and client rendering have not been confirmed. Check the generated assets, armor bone alignment, texture orientation, glow, item icons and all four equipment slots in game. Recipes, passive attributes and progression remain deferred.
