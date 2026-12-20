# Remnants of a Cruel World 1.2.4 — Source Asset Inventory (working)

This document records the source-asset audit already performed against the user-provided JAR. It is a **working inventory, not a claim that every JAR entry has been catalogued**. The earlier audit found 1,341 archive entries and 74 geometry JSON entries.

## Handling rules

- Use the supplied JAR as a local reference for identifying the correct appearance, texture pairing, animation, and sound.
- Do not alter source geometry, pivots, bone hierarchy, or UVs when the intended task is a faithful visual port.
- Keep base textures, glow masks, and animated-texture metadata separate.
- A Blockbench import only validates model/texture compatibility. It does not validate NeoForge rendering, emissive passes, animation playback, AI, attacks, or gameplay.
- Before copying any third-party source asset into a public repository or distributable build, confirm that its licence/permission allows redistribution. This repository should track original paths and implementation notes where redistribution rights are not established.
- Ashen Remnants must remain an original implementation; do not transplant proprietary code.

## Confirmed geometry groups

Earlier archive inspection identified 74 `.geo.json` entries across armor, item weapons, spells, projectiles, entities, summons, and curios. The following lists capture the entries specifically identified in the audit.

### Weapons (12)

Source geometry directory: `assets/roacw/geo/item/weapon/`

| Model | Base texture | Glow mask / animation note |
|---|---|---|
| belladonna_spirit_staff | yes | — |
| corvid_harbinger_staff | yes | separate glow mask |
| defiled_greatsword | yes | — |
| earth_splitter | yes | — |
| endo_hydra_staff | yes | separate glow mask |
| high_ruler_sword | yes | — |
| murasama_blade | yes | separate glow mask |
| phaseblade | yes | separate glow mask; animated texture metadata |
| phaseslayer | yes | separate glow mask; animated texture metadata |
| singularity | yes | separate glow mask; animated texture metadata |
| the_burning_sky | yes | — |
| the_hive | yes | — |

Matching texture directory: `assets/roacw/textures/item/weapon/`

### Standalone spell geometry (2)

- `burning_meteor`
- `earth_splitter_shards`

### Projectile geometry (13)

- `belladonna_petal`
- `endo_hydra_beam_8`
- `endo_hydra_beam_16`
- `endo_hydra_beam_24`
- `energy_cannon_beam`
- `god_killer_dart`
- `homing_plague_missile`
- `mars_missile`
- `plague_bee`
- `plague_charger_stinger`
- `plague_missile`
- `plague_nuke`
- `plague_rocket`

### Particle / visual-effect definitions identified

- Auric Charge Lightning
- Booster Exhaust
- Plague Cloud
- Plague Nano particles (green and red variants)
- Shadowflame

### Animation and sound families identified

The archive audit also found projectile animation files, spell-casting animation JSON, and related audio. Examples include Endo Hydra beam, Energy Cannon beam, and Plague Bee projectile animations; burning meteor impact, Burning Sky cast, Endo Hydra firing/summon, Energy Cannon charge/fire, Hive nuke/rocket, Mars missile explosion, Plague missile/rocket/nuke, and weapon-swing sounds.

These names are a discovery summary, not a complete sound-file manifest. Exact file paths and animation-controller relationships still need a full archive pass.

## Blockbench verification reported by project owner

- Six source armor test models: user reported successful geometry-first, matching-texture-second imports.
- All 12 weapon models: user reported successful imports using that workflow.
- Spell/projectile test pack: user reported successful imports using that workflow.
- Exo-Tech / Mars armor: original `mars_armor.geo.json` imports at the correct position and `mars_armor.png` displays correctly. Keep `mars_armor_glowmask.png` separate.

## Known remaining work

1. Complete a path-by-path manifest for all 74 geometry entries, including entities, summons, curios, and all armor.
2. Complete exact texture, glow-mask, animation, particle, and sound path manifests.
3. Map each asset to its intended Ashen Remnants item/entity and record licence/redistribution status.
4. Integrate authorized model/texture assets into the NeoForge renderer and verify in-game.
5. Implement actual emissive rendering for glow masks; brightened preview textures are not emissive.
6. Keep Demonshade as custom work based on the user's supplied reference sprite. Earlier generic drafts were rejected and must not be treated as approved.

## Status

Inventory: **partial / working**.  
Blockbench checks: user-reported success for the groups listed above.  
In-game validation: **not established**.  
Full JAR extraction/import: **not complete**.
