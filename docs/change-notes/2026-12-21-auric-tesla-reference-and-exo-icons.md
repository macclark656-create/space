# Auric Tesla reference model and Exo-Tech icons — 2026-12-21

## Scope
User requested the supplied Geo followed by its matching texture for Auric Tesla, and improved Exo-Tech inventory icons. Exo-Tech 3D geometry, armor texture, renderer and animation are unchanged.

## Changes
- Replaced the Auric Tesla source and runtime Geo with the existing repository reference `geo/item/armor/auric_tesla_armor.geo.json`. Its Git blob matches the uploaded JAR's `assets/roacw/geo/item/armor/auric_tesla_armor.geo.json` exactly. The model uses a 256x256 atlas and named helmet, plume, mask, chest, belt, arm and boot components.
- Replaced the source and runtime texture with the existing repository reference `armor/auric_tesla_armor.png`, whose blob matches the JAR's `assets/roacw/textures/item/armor/auric_tesla_armor.png`. This is the matching atlas, not the previous 128x128 texture. Reference assets were already present in the repository; reuse rights remain the repository owner's responsibility.
- Replaced only the four Exo-Tech inventory PNGs with the existing Mars reference sprites: visor -> helmet, engine -> chestplate, leg guards -> leggings, boosters -> boots. JAR item models and registry names were inspected. These are inventory textures, not the 3D armor model.

## Verification
The reference blob hashes were checked against the uploaded JAR. Source and runtime Geo and texture copies use identical blobs. The item model files already reference the four destination texture paths. No Gradle build, client launch, in-game rendering, or multiplayer verification was performed. The screenshot match and the fit of the reference geometry with the current renderer still need in-game verification. The reference glowmask is not enabled by this change.
