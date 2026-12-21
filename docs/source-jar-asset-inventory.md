# Remnants of a Cruel World 1.2.4 — Source Asset Inventory

This document is based on a fresh inspection of the user-provided `roacw-1.2.4.jar`.

## Important redistribution restriction

The JAR's `META-INF/mods.toml` explicitly declares:

```toml
license="All Rights Reserved"
```

No permission to redistribute its bundled assets is included in the JAR. Therefore, **do not copy the original geometry, PNGs, animations, sounds, or other bundled assets into this GitHub repository or a distributable Ashen Remnants build unless the rights holder grants permission**. A private GitHub repository does not itself grant redistribution rights.

The JAR can still be used as a local reference to inspect formats, identify asset pairings, and guide independently authored recreations. Do not transplant its code. Keep original source paths in this inventory so assets can be matched if permission is later obtained.

## Archive audit

| Check | Result |
|---|---:|
| Archive entries | 1,341 |
| Geometry JSON files (`.geo.json`) | 59 |
| PNG resources | 230 |
| Animation-related JSON files | 30 |
| Particle JSON files | 6 |
| OGG sound files | 40 |
| PNG animation metadata files (`.png.mcmeta`) | 35 |
| Duplicate archive paths | 0 |

The JAR manifest identifies the source mod as `roacw-1.20.1`, version `1.2.4`, authored by `Kamaarion`. Ashen Remnants targets Minecraft 1.21.1 NeoForge, so formats and renderer behavior must be checked during porting.

## Complete geometry path list (59)

### Armor (9)
- `assets/roacw/geo/item/armor/arsenal_t1_armor.geo.json`
- `assets/roacw/geo/item/armor/arsenal_t1_armor_alt.geo.json`
- `assets/roacw/geo/item/armor/auric_tesla_armor.geo.json`
- `assets/roacw/geo/item/armor/auric_tesla_armor_capeless.geo.json`
- `assets/roacw/geo/item/armor/distorted_envoy_armor.geo.json`
- `assets/roacw/geo/item/armor/earthen_paladin_armor.geo.json`
- `assets/roacw/geo/item/armor/fearmonger_armor.geo.json`
- `assets/roacw/geo/item/armor/mars_armor.geo.json`
- `assets/roacw/geo/item/armor/plaguebringer_armor.geo.json`

### Weapons (12)
- `assets/roacw/geo/item/weapon/belladonna_spirit_staff.geo.json`
- `assets/roacw/geo/item/weapon/corvid_harbinger_staff.geo.json`
- `assets/roacw/geo/item/weapon/defiled_greatsword.geo.json`
- `assets/roacw/geo/item/weapon/earth_splitter.geo.json`
- `assets/roacw/geo/item/weapon/endo_hydra_staff.geo.json`
- `assets/roacw/geo/item/weapon/high_ruler_sword.geo.json`
- `assets/roacw/geo/item/weapon/murasama_blade.geo.json`
- `assets/roacw/geo/item/weapon/phaseblade.geo.json`
- `assets/roacw/geo/item/weapon/phaseslayer.geo.json`
- `assets/roacw/geo/item/weapon/singularity.geo.json`
- `assets/roacw/geo/item/weapon/the_burning_sky.geo.json`
- `assets/roacw/geo/item/weapon/the_hive.geo.json`

### Curios (12)
- `assets/roacw/geo/item/curio/alchemical_decanter.geo.json`
- `assets/roacw/geo/item/curio/burst_sheath.geo.json`
- `assets/roacw/geo/item/curio/eldritch_soul_artifact.geo.json`
- `assets/roacw/geo/item/curio/elemental_gauntlet.geo.json`
- `assets/roacw/geo/item/curio/elemental_gauntlet_alt.geo.json`
- `assets/roacw/geo/item/curio/elemental_gauntlet_slim.geo.json`
- `assets/roacw/geo/item/curio/elemental_quiver.geo.json`
- `assets/roacw/geo/item/curio/ethereal_talisman.geo.json`
- `assets/roacw/geo/item/curio/evasion_scarf.geo.json`
- `assets/roacw/geo/item/curio/high_ruler_shield.geo.json`
- `assets/roacw/geo/item/curio/statis_curse.geo.json`
- `assets/roacw/geo/item/curio/wings_of_rebirth.geo.json`

### Entity, summon, and projectile models (24)
- `assets/roacw/geo/entity/armorset_summon/mars_railgun_cannon.geo.json`
- `assets/roacw/geo/entity/armorset_summon/mars_unstable_energy_cannon.geo.json`
- `assets/roacw/geo/entity/mob/plague_charger.geo.json`
- `assets/roacw/geo/entity/projectile/belladonna_petal.geo.json`
- `assets/roacw/geo/entity/projectile/endo_hydra_beam_16.geo.json`
- `assets/roacw/geo/entity/projectile/endo_hydra_beam_24.geo.json`
- `assets/roacw/geo/entity/projectile/endo_hydra_beam_8.geo.json`
- `assets/roacw/geo/entity/projectile/energy_cannon_beam.geo.json`
- `assets/roacw/geo/entity/projectile/god_killer_dart.geo.json`
- `assets/roacw/geo/entity/projectile/homing_plague_missile.geo.json`
- `assets/roacw/geo/entity/projectile/mars_missile.geo.json`
- `assets/roacw/geo/entity/projectile/plague_bee.geo.json`
- `assets/roacw/geo/entity/projectile/plague_charger_stinger.geo.json`
- `assets/roacw/geo/entity/projectile/plague_missile.geo.json`
- `assets/roacw/geo/entity/projectile/plague_nuke.geo.json`
- `assets/roacw/geo/entity/projectile/plague_rocket.geo.json`
- `assets/roacw/geo/entity/summon/baby_plaguebringer.geo.json`
- `assets/roacw/geo/entity/summon/belladonna_spirit.geo.json`
- `assets/roacw/geo/entity/summon/dark_raven.geo.json`
- `assets/roacw/geo/entity/summon/endo_hydra.geo.json`
- `assets/roacw/geo/entity/summon/hydra_body.geo.json`
- `assets/roacw/geo/entity/summon/hydra_head.geo.json`
- `assets/roacw/geo/entity/summon/mini_plaguebringer.geo.json`
- `assets/roacw/geo/entity/summon/virili.geo.json`

### Spell models (2)
- `assets/roacw/geo/spell/burning_meteor.geo.json`
- `assets/roacw/geo/spell/earth_splitter_shards.geo.json`

## Supporting resources found

- **230 PNG resources:** includes model textures, glow masks, item icons, GUI textures, particles, and other images. Not all PNGs are model textures.
- **30 animation-related JSON files:** includes armor, entity, projectile, summon, item, attack, and player-casting animation definitions.
- **6 particle JSON files:** Auric Charge Lightning, Booster Exhaust, Plague Cloud, Plague Nano green/red, and Shadowflame.
- **40 OGG sounds:** includes weapon, spell, projectile, summon, and other sound effects.
- **35 PNG animation metadata files:** `.png.mcmeta` files that must remain paired with their exact texture when authorized for use.

Exact supporting paths can be re-listed from the supplied JAR when implementation reaches a particular model. Preserve base textures, glow masks, and animation metadata as separate resources; do not flatten glow masks into base textures.

## Existing repository overlap check

A repository tree audit found one geometry JSON file under `assets/blockbench`: the earlier custom Demonshade draft. It is not an extracted RoACW asset, was previously rejected by the project owner, and is not approved for use. No original RoACW `.geo.json` files are currently present in the repository.

The repository also contains texture files in both root-level `assets/ashenremnants` and `src/main/resources/assets/ashenremnants` locations. Treat these as a potential duplicate-layout issue; compare contents and build/resource usage before deleting or moving anything.

## Blockbench verification reported by project owner

- Six source armor test models: user reported successful geometry-first, matching-texture-second imports.
- All 12 weapon models: user reported successful imports using that workflow.
- Spell/projectile test pack: user reported successful imports using that workflow.
- Exo-Tech / Mars armor: `mars_armor.geo.json` reportedly imports at the correct position and `mars_armor.png` displays correctly. Keep `mars_armor_glowmask.png` separate.

These are Blockbench import checks only. They do not prove NeoForge rendering, emissive passes, animation playback, entity AI, attacks, or gameplay.

## Required workflow

1. Inspect the exact source geometry and all same-purpose texture, glow-mask, animation, metadata, and sound dependencies before implementing a feature.
2. Check the asset's licence/permission before copying it into GitHub or a mod build.
3. If redistribution is not authorized, use the source only as a reference and create an independently authored replacement; do not copy the original file and rename it.
4. Map each authorized asset to the corresponding Ashen Remnants item/entity and verify it in-game.
5. Implement a real emissive rendering path for glow masks; a brightened preview texture is not emissive.
6. Keep Demonshade as custom work based on the user's supplied reference sprite. The rejected draft is not an approved model.

## Status

- Source archive audit: **freshly checked; 1,341 entries, 59 geometry JSON files, no duplicate archive paths**.
- Original asset redistribution: **not authorized by the JAR metadata; no original model/texture files copied to GitHub**.
- Repository source-asset extraction: **not performed**.
- Blockbench checks: user-reported for the groups listed above.
- In-game validation: **not established**.
