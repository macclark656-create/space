# Source Armor Asset Inventory

Source: user-provided Remnants of a Cruel World 1.2.4 JAR.

This inventory records the source armor assets found in the JAR. The source filenames are preserved; they are not assumed to map one-to-one to Ashen Remnants' seven planned armor sets.

| Source asset | Bones | Cubes | Base texture | Glow mask | Notes |
|---|---:|---:|---|---|---|
| arsenal_t1_armor | 25 | 24 | Yes | Yes | Original geometry and UVs preserved |
| arsenal_t1_armor_alt | 25 | 24 | Yes | No | Alternate geometry variant |
| auric_tesla_armor | 41 | 74 | Yes | Yes | Original animation file also present |
| auric_tesla_armor_capeless | 40 | 73 | Yes | No | Capeless geometry variant |
| distorted_envoy_armor | 32 | 43 | Yes | No | No source glow mask found |
| earthen_paladin_armor | 46 | 73 | Yes | Yes | Original geometry and UVs preserved |
| fearmonger_armor | 40 | 59 | Yes | Yes | Original geometry and UVs preserved |
| mars_armor | 53 | 132 | Yes | Yes | Used as the Exo-Tech source model in this work; original animation file also present |
| plaguebringer_armor | 62 | 101 | Yes | Yes | Original geometry and UVs preserved |

## Texture workflow

- Keep each source base PNG assigned as the regular model texture.
- Keep each source glow-mask PNG separate.
- A brightened color preview can help inspect mask-marked pixels in Blockbench, but it is not a true emissive texture/shader.
- Actual emission must be implemented in the Minecraft 1.21.1 NeoForge rendering path.
- Do not modify geometry, bone pivots, cube positions, or UVs during texture-only work unless separately requested and verified.

## Project rule

Treat the JAR as the source of truth for matching models, textures, masks, and animations. Do not invent mappings between source armor names and the Ashen Remnants armor-set list without verification.
