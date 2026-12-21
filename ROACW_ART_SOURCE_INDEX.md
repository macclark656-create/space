# RoACW 1.2.4 Art Source Index

Source inspected locally: user-provided `roacw-1.2.4.jar`.

This is the working index for art extraction/reconstruction on the `art` branch. The archive contains **59 geometry JSON files** and **229 PNG textures** under `assets/roacw/`. Geometry is reviewed first in Blockbench without a texture; texture mapping begins only after the shape is accepted.

## Auric Tesla — first priority

Geometry:
- `assets/roacw/geo/item/armor/auric_tesla_armor.geo.json` — 41 bones, 74 cubes, 256×256 UV atlas.
- `assets/roacw/geo/item/armor/auric_tesla_armor_capeless.geo.json` — 40 bones, 73 cubes, 256×256 UV atlas.

Textures:
- `assets/roacw/textures/item/armor/auric_tesla_armor.png` — main armor atlas.
- `assets/roacw/textures/item/armor/auric_tesla_armor_glowmask.png` — emissive/glow mask.
- `assets/roacw/textures/item/auric_tesla_royal_helm.png`
- `assets/roacw/textures/item/auric_tesla_cuirass.png`
- `assets/roacw/textures/item/auric_tesla_cuisses.png`
- `assets/roacw/textures/item/auric_tesla_boots.png`

The geometry is a Bedrock/Blockbench-style hierarchical model. It has named biped bones, a royal helm/plume/mask assembly, cape, layered chestplate, segmented pauldrons, gauntlets, leg armor, and boots. Preserve the hierarchy and pivots when converting; do not flatten it into a generic cuboid armor model.

## Other source geometry groups

### Armor — 9
- `arsenal_t1_armor.geo.json`
- `arsenal_t1_armor_alt.geo.json`
- `auric_tesla_armor.geo.json`
- `auric_tesla_armor_capeless.geo.json`
- `distorted_envoy_armor.geo.json`
- `earthen_paladin_armor.geo.json`
- `fearmonger_armor.geo.json`
- `mars_armor.geo.json`
- `plaguebringer_armor.geo.json`

All are under `assets/roacw/geo/item/armor/`.

### Weapons — 12
`belladonna_spirit_staff`, `corvid_harbinger_staff`, `defiled_greatsword`, `earth_splitter`, `endo_hydra_staff`, `high_ruler_sword`, `murasama_blade`, `phaseblade`, `phaseslayer`, `singularity`, `the_burning_sky`, `the_hive`.

All are under `assets/roacw/geo/item/weapon/` with `.geo.json` suffix.

### Curios — 12
`alchemical_decanter`, `burst_sheath`, `eldritch_soul_artifact`, `elemental_gauntlet`, `elemental_gauntlet_alt`, `elemental_gauntlet_slim`, `elemental_quiver`, `ethereal_talisman`, `evasion_scarf`, `high_ruler_shield`, `statis_curse`, `wings_of_rebirth`.

All are under `assets/roacw/geo/item/curio/` with `.geo.json` suffix.

### Entities, summons, and projectiles — 24
- Armorset summons: `mars_railgun_cannon`, `mars_unstable_energy_cannon`.
- Mob: `plague_charger`.
- Projectiles: `belladonna_petal`, `endo_hydra_beam_16`, `endo_hydra_beam_24`, `endo_hydra_beam_8`, `energy_cannon_beam`, `god_killer_dart`, `homing_plague_missile`, `mars_missile`, `plague_bee`, `plague_charger_stinger`, `plague_missile`, `plague_nuke`, `plague_rocket`.
- Summons: `baby_plaguebringer`, `belladonna_spirit`, `dark_raven`, `endo_hydra`, `hydra_body`, `hydra_head`, `mini_plaguebringer`, `virili`.

These are under `assets/roacw/geo/entity/`.

### Spells — 2
- `assets/roacw/geo/spell/burning_meteor.geo.json`
- `assets/roacw/geo/spell/earth_splitter_shards.geo.json`

## Texture groups

The 229 PNGs include armor/item, weapon, curio, entity/projectile/summon, spell, block, particle, mob-effect, and GUI textures. Matching glowmask files exist for some assets and must be kept paired with their base texture. Texture names and paths are retained in the source archive; do not assume every geometry has a one-to-one texture filename.

## Workflow / status

- [x] Inspect source archive and count geometry/textures.
- [x] Identify Auric Tesla geometry variants and texture set.
- [ ] Open Auric Tesla geometry in Blockbench without a texture and review its shape.
- [ ] Approve/refine geometry.
- [ ] Apply main atlas and glowmask; verify UVs and emissive areas.
- [ ] Convert/integrate only after art review.
- [ ] Move to the next model only after Auric Tesla passes review.

No model is considered finished merely because its source file exists or the mod compiles.
