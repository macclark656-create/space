# Source Weapon, Spell, and Animation Inventory

Source inspected: user-provided `roacw-1.2.4.jar`.
This is a path-level inventory for implementation planning, not an authorization to redistribute the files. The JAR declares `All Rights Reserved`.

## Weapon geometry (12)

All 12 paths below are present in the archive:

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

Matching base texture paths use `assets/roacw/textures/item/weapon/<basename>.png`. Glow masks exist for Corvid Harbinger Staff, Endo Hydra Staff, Murasama Blade, Phaseblade, Phaseslayer, and Singularity. Phaseblade, Phaseslayer, and Singularity base/glow textures also have `.png.mcmeta` metadata. Verify each geometry's texture dimensions and UVs before any renderer implementation.

## Spell geometry and texture groups

Geometry:
- `assets/roacw/geo/spell/burning_meteor.geo.json`
- `assets/roacw/geo/spell/earth_splitter_shards.geo.json`

Spell texture groups:
- Burning Meteor: `assets/roacw/textures/entity/spell/burning_meteor/burning_meteor.png` plus a separate `burning_meteor_glowmask.png`; both have animation metadata.
- Earth Splitter: `assets/roacw/textures/entity/spell/earth_splitter/earth_splitter_shards.png`.
- Earthly Virtue shards: `assets/roacw/textures/entity/spell/earthly_virtue/earthly_virtue_shards.png` plus animation metadata.
- Final Rend: four frame textures, `final_rend_1.png` through `final_rend_4.png`.
- Quick Strike: four frame textures, `quick_strike_1.png` through `quick_strike_4.png`.

Projectile and summon geometry/textures are indexed in `docs/source-jar-asset-inventory.md`; do not assume every projectile texture has a corresponding standalone geometry.

## Animation JSON paths (22)

- `assets/roacw/animations/auric_tesla_armor.animation.json`
- `assets/roacw/animations/mars_armor.animation.json`
- `assets/roacw/animations/entity/armorset_summon/mars_railgun_cannon.animation.json`
- `assets/roacw/animations/entity/armorset_summon/mars_unstable_energy_cannon.animation.json`
- `assets/roacw/animations/entity/earthly_virtue_shards.animation.json`
- `assets/roacw/animations/entity/endo_hydra_body.animation.json`
- `assets/roacw/animations/entity/endo_hydra_head.animation.json`
- `assets/roacw/animations/entity/impaling_column_shards.animation.json`
- `assets/roacw/animations/entity/mob/earthen_paladin.animation.json`
- `assets/roacw/animations/entity/mob/plague_charger.animation.json`
- `assets/roacw/animations/entity/projectile/endo_hydra_beam.animation.json`
- `assets/roacw/animations/entity/projectile/energy_cannon_beam.animation.json`
- `assets/roacw/animations/entity/projectile/plague_bee.animation.json`
- `assets/roacw/animations/entity/summon/baby_plaguebringer.animation.json`
- `assets/roacw/animations/entity/summon/belladonna_spirit.animation.json`
- `assets/roacw/animations/entity/summon/dark_raven.animation.json`
- `assets/roacw/animations/entity/summon/endo_hydra.animation.json`
- `assets/roacw/animations/entity/summon/mini_plaguebringer.animation.json`
- `assets/roacw/animations/entity/summon/plague_charger.animation.json`
- `assets/roacw/animations/entity/summon/virili.animation.json`
- `assets/roacw/animations/item/armor/distorted_envoy_armor.animation.json`
- `assets/roacw/animations/item/curio/wings_of_rebirth.animation.json`

The archive-level audit previously counted 30 animation-related JSON files when including additional animation-related resource JSONs outside this directory. The 22 paths above are the exact `.animation.json` files under `assets/roacw/animations/`.

## Inventory notes

- The 12 weapon geometry paths correspond to the 12 models the owner reported importing successfully in Blockbench.
- The spell/projectile test pack was also reported as imported successfully in Blockbench. This does not establish in-game renderer or animation compatibility.
- Source animation identifiers, loop settings, keyframes, and bone channels still need per-file inspection when a compatible implementation is authorized and scheduled.
- Keep glow masks and animated texture metadata separate from base textures.
- Preserve geometry, pivots, cube placement, and UVs; do not redesign or flatten source assets.
- Map source assets to Ashen Remnants' approved content only when project documentation supports that mapping. Mark unmatched source assets as unassigned rather than inventing a mapping.
