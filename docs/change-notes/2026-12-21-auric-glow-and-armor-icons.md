# Auric Tesla glow and inventory icons — 2026-12-21

## Changes
- Enabled GeckoLib's AutoGlowingGeoLayer in AuricTeslaArmorRenderer and placed the matching auric_tesla_armor_glowmask.png in the runtime armor texture directory. This uses the reference mask already present in the repository.
- Replaced vanilla golden armor inventory model references for the four Auric Tesla pieces with the existing Auric Tesla reference sprites: royal helm, cuirass, cuisses and boots. The four item models now reference the corresponding mod textures.
- Exo-Tech 3D model and renderer remain unchanged. Its four inventory sprites were updated in the preceding reference pass.

## Reference and scope
Follow the JAR rule in docs/reference-notes/2026-12-20-work-session-history-and-current-scope.md. The user's supplied Geo and matching texture were applied in the previous pass. The Calamity Wiki was consulted for the armor set and helmet variants. The royal helm sprite is the current helmet reference; other variants are not added. Existing reference assets are used here; verify reuse rights before distribution.

## Validation and remaining work
GitHub changes are committed. No build or in-game test has been run. Confirm the GeckoLib layer compiles with the project's dependency version and verify the glowmask in game. Check armor slot visibility and fit with the reference geometry, including boots. The request to fix all inventory icons is not complete: audit the remaining non-weapon item icons, missing textures, and placeholder models against the JAR and Wiki, then validate in game. Weapon-related assets are excluded. Do not change Exo-Tech 3D assets. 
