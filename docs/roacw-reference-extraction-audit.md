# RoACW 1.2.4 Reference Extraction Audit

Audit date: 2026-12-21  
Source: owner-provided `roacw-1.2.4.jar`  
Purpose: map source assets and animation definitions for faithful Ashen Remnants implementation.

## Extraction result

The archive contains 1,341 entries. A working inspection extraction was made from `assets/roacw/` for JSON, PNG, texture metadata, and OGG resources:

- 245 JSON resources
- 230 PNG textures
- 35 `.mcmeta` texture metadata files
- 40 OGG sound files
- 550 files extracted for inspection

The working extraction is local inspection material and is not committed to this repository. The archive declares `All Rights Reserved`; no redistribution permission was supplied. Existing authorized assets already in the repository remain unchanged.

## Armor reference mapping

### Mars / Exo-Tech current renderer target

- Geometry: `assets/roacw/geo/item/armor/mars_armor.geo.json`
- Base texture: `assets/roacw/textures/item/armor/mars_armor.png`
- Separate glow mask: `assets/roacw/textures/item/armor/mars_armor_glowmask.png`
- Animation: `assets/roacw/animations/mars_armor.animation.json`
- Geometry facts from the source inventory: 53 bones, 132 cubes, 256×256 texture.

The current Ashen Remnants resource tree already contains the Mars geometry, base texture, and glow mask. Preserve these files and their UV/pivot structure. The animation JSON has an `idle` entry but its bone channel map is empty in the inspected file; do not claim visible animation playback from this definition alone.

### Auric Tesla

- Geometry variants: `assets/roacw/geo/item/armor/auric_tesla_armor.geo.json` and `auric_tesla_armor_capeless.geo.json`
- Base and glow-mask texture pair: `assets/roacw/textures/item/armor/auric_tesla_armor.png`, `auric_tesla_armor_glowmask.png`
- Item icons: `auric_tesla_royal_helm.png`, `auric_tesla_cuirass.png`, `auric_tesla_cuisses.png`, `auric_tesla_boots.png` under `assets/roacw/textures/item/armor/`
- Animation: `assets/roacw/animations/auric_tesla_armor.animation.json` (contains an `idle` entry; inspect its channels and renderer compatibility before connecting).

Do not select the capeless variant for a slot without checking the source's intended use.


## Full armor geometry inventory (9 files)

The archive has nine armor geometry JSON files (including the capeless Auric Tesla variant), not only the Mars and Auric Tesla models discussed above:

| Source geometry | Texture dimensions | Bones | Cubes |
|---|---:|---:|---:|
| `arsenal_t1_armor.geo.json` | 128×128 | 25 | 24 |
| `arsenal_t1_armor_alt.geo.json` | 128×128 | 25 | 24 |
| `auric_tesla_armor.geo.json` | 256×256 | 41 | 74 |
| `auric_tesla_armor_capeless.geo.json` | 256×256 | 40 | 73 |
| `distorted_envoy_armor.geo.json` | 128×128 | 32 | 43 |
| `earthen_paladin_armor.geo.json` | 128×128 | 46 | 73 |
| `fearmonger_armor.geo.json` | 128×128 | 40 | 59 |
| `mars_armor.geo.json` | 256×256 | 53 | 132 |
| `plaguebringer_armor.geo.json` | 128×128 | 62 | 101 |

Matching armor texture files are under `assets/roacw/textures/item/armor/`. Base/glow pairs are present for Arsenal T1, Auric Tesla, Earthen Paladin, Fearmonger, Mars, and Plaguebringer. Distorted Envoy has a base texture in this folder but no matching glow-mask PNG was found in this path listing. Do not assume these source armor sets map one-to-one to the seven Ashen Remnants armor sets; verify approved mapping first.

## Weapon references

All 12 source weapon geometry files are present:

1. `belladonna_spirit_staff.geo.json`
2. `corvid_harbinger_staff.geo.json`
3. `defiled_greatsword.geo.json`
4. `earth_splitter.geo.json`
5. `endo_hydra_staff.geo.json`
6. `high_ruler_sword.geo.json`
7. `murasama_blade.geo.json`
8. `phaseblade.geo.json`
9. `phaseslayer.geo.json`
10. `singularity.geo.json`
11. `the_burning_sky.geo.json`
12. `the_hive.geo.json`

Their geometry directory is `assets/roacw/geo/item/weapon/`; matching base texture names are under `assets/roacw/textures/item/weapon/`. Separate glow masks are present for Corvid Harbinger Staff, Endo Hydra Staff, Murasama Blade, Phaseblade, Phaseslayer, and Singularity. Phaseblade, Phaseslayer, and Singularity base/glow textures also have `.png.mcmeta` animation metadata.

These source names are not automatically Ashen Remnants item IDs. Map each to approved project content only when requirements support it; leave unmatched references explicitly unassigned.

## Spell and projectile references

Geometry:
- `assets/roacw/geo/spell/burning_meteor.geo.json`
- `assets/roacw/geo/spell/earth_splitter_shards.geo.json`

Texture groups:
- Burning Meteor: animated base texture and separate animated glow mask.
- Earth Splitter shards: `earth_splitter_shards.png`.
- Earthly Virtue shards: `earthly_virtue_shards.png` with texture metadata.
- Final Rend: `final_rend_1.png` through `final_rend_4.png`.
- Quick Strike: `quick_strike_1.png` through `quick_strike_4.png`.

Keep animated texture metadata and glow masks as separate resource concerns. A texture sequence is not proof that the source spell uses a particular projectile or attack phase; verify its source mapping before implementation.

## Animation inventory and identifiers

There are 22 `.animation.json` files under `assets/roacw/animations/`:

- `auric_tesla_armor.animation.json`
- `mars_armor.animation.json`
- `entity/armorset_summon/mars_railgun_cannon.animation.json`
- `entity/armorset_summon/mars_unstable_energy_cannon.animation.json`
- `entity/earthly_virtue_shards.animation.json`
- `entity/endo_hydra_body.animation.json`
- `entity/endo_hydra_head.animation.json`
- `entity/impaling_column_shards.animation.json`
- `entity/mob/earthen_paladin.animation.json`
- `entity/mob/plague_charger.animation.json`
- `entity/projectile/endo_hydra_beam.animation.json`
- `entity/projectile/energy_cannon_beam.animation.json`
- `entity/projectile/plague_bee.animation.json`
- `entity/summon/baby_plaguebringer.animation.json`
- `entity/summon/belladonna_spirit.animation.json`
- `entity/summon/dark_raven.animation.json`
- `entity/summon/endo_hydra.animation.json`
- `entity/summon/mini_plaguebringer.animation.json`
- `entity/summon/plague_charger.animation.json`
- `entity/summon/virili.animation.json`
- `item/armor/distorted_envoy_armor.animation.json`
- `item/curio/wings_of_rebirth.animation.json`

Selected animation identifiers observed in the source JSON:

- Mars railgun cannon: `RailgunSpawn`, `RailgunUncompressedIdle`, `RailgunUncompressedTransition`, `RailgunCompressed`, `RailgunCompressedSpin`, `RailgunCompressedSpinLunge`, `RailgunCompressedSpinSwipe`, `RailgunCompressedSpin360`.
- Mars unstable energy cannon: `UnstableEnergyCannonSpawn`, `UnstableEnergyCannonIdle`, `UnstableEnergyCannonChargeup`, `UnstableEnergyCannonShoot`.
- Endo Hydra summon: `BodyIdle`, `Head1Attack` through `Head5Attack`, `HeadFullAttack`.
- Belladonna Spirit summon: `Idle`, `attack`.
- Dark Raven summon: `ravenIdle`, `ravenchargeStart`, `ravenchargeLoop`.
- Plague Charger summon: `idle`, `walking`, `charge`, `instant_cast`.
- Virili summon: `animation.Virili.idle`, `animation.Virili.ForwardChargeStart`, `animation.Virili.ForwardChargeLoop`, `animation.Virili.ForwardChargeEnd`, `animation.Virili.Charge`.
- Energy cannon beam: `animation.beam.pew`; Endo Hydra beam: `BeamExpansion`.

The exact file and channel must be paired with the matching geometry before writing a GeckoLib controller. Do not attach summon/projectile animation files to unrelated items or entities.

## Current implementation gap identified

- Exo-Tech's current renderer points to the Mars geometry and base texture, but returns no animation resource.
- The Exo-Tech item controller currently always returns `PlayState.STOP`.
- The source Mars armor `idle` definition has no bone channels in the inspected JSON, so connecting that identifier alone would not create meaningful visible motion.
- The Mars glow mask is present in the mod resources, but no separate emissive render pass is implemented.
- `ExoDischargeSpell` is registered with Iron's Spells and implements a radial lightning discharge; current documented survival acquisition is incomplete and creative test scrolls are not a survival progression path.
- No source spell geometry has yet been connected to an Ashen Remnants projectile renderer in the reviewed source tree.

## Next implementation sequence

1. Finish and verify Exo-Tech's client-safe renderer lifecycle and separate glow-mask path; do not fake animation where the source has no bone channels.
2. Inspect and map Auric Tesla geometry, texture dimensions, glow mask, and animation channels before creating its renderer.
3. Map each weapon's geometry, texture, glow/animated texture metadata, and intended behavior before registering new items.
4. Map spell/projectile assets to the corresponding spell and entity behavior, then implement renderer and animation controllers against the exact GeckoLib 4.9.6 API.
5. Run resource validation and CI after each focused change; keep build verification separate from in-game verification.

## Verification boundary

This audit verifies archive paths, selected JSON identifiers, and extraction counts. It does not verify runtime rendering, spell behavior, sound playback, multiplayer behavior, or source-to-Calamity gameplay fidelity.
