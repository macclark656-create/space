# Arsenal T1 source audit — 2026-12-21

Scope: the Arsenal T1 armor only. This is an inspection checkpoint, not a completed runtime integration.

## Source inspected
Uploaded Remnants of a Cruel World 1.2.4 JAR. Exact paths:
- assets/roacw/geo/item/armor/arsenal_t1_armor.geo.json
- assets/roacw/geo/item/armor/arsenal_t1_armor_alt.geo.json
- assets/roacw/textures/item/armor/arsenal_t1_armor.png
- assets/roacw/textures/item/armor/arsenal_t1_armor_glowmask.png

Both PNGs are 128 × 128. The main geometry declares a 128 × 128 texture atlas. It has 24 bones and 24 cubes, including the eyePiece, poncho, hood, paired pauldrons and tilted pauldrons, and paired boots. The six biped roots are bipedHead, bipedBody, bipedRightArm, bipedLeftArm, bipedLeftLeg, bipedRightLeg. Preserve the actual hierarchy, pivots, cube transforms and UVs when evaluating an authorized adaptation; do not replace the design with generic armor.

## Variant comparison
The alternate file has the same bone names and cube count. A comparison by bone found differences in the hood parent and the cubes of pauldronTiltRight and pauldronTiltLeft. Do not assume the alternate is interchangeable with the primary model. The intended in-game variant and any renderer-specific visibility behavior still need verification.

## Integration and verification
The existing project Arsenal T1 presentation has been described as temporary iron visuals. Verify the current implementation before replacing it. The source files above are not proof of an integrated or tested model. The reference JAR declares All Rights Reserved; the project's source-fidelity rules require authorization before copying protected assets into a distributable build. No source assets were copied in this checkpoint.

Next: confirm asset reuse permission, then connect the chosen source geometry and texture to the existing armor renderer, keep the glow mask separate, and validate each equipped slot, alignment, texture, and emissive layer in a client. Record build and in-game verification separately. No in-game testing was performed in this checkpoint.
