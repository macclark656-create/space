# Armor Completion Audit — 2026-12-21

Repository: `macclark656-create/space`  
Branch: `main`  
Scope: armor only. Accessories remain paused.

## Purpose

Record the current armor implementation state before making further changes. This audit prevents source mappings and visual details from being guessed. It is not a claim that the armor sets are complete.

## Current Ashen Remnants implementation

| Planned set | Current repository state | Remaining work |
|---|---|---|
| Exo-Tech | Four armor items, material, Create recipes, passive per-piece effects, Mars-based GeckoLib renderer, original idle animation, and glow-mask layer are present. | Validate equipped rendering and animation in-game; verify alignment and emissive output; replace/finish any temporary inventory presentation; verify survival progression and final piece abilities. |
| Ashen Plate | Four basic armor items and armor material are registered. | Detailed custom 3D equipped model, authored texture set, effects, and in-game verification. |
| Voidweave | Four basic armor items and armor material are registered. | Detailed custom 3D equipped model, authored texture set, effects, and in-game verification. |
| Auric Tesla | No playable armor item set or project renderer integration found in the inspected Java/resource tree. | Confirm approved project identity and source mapping; author original model, texture, renderer, item registrations, animation, and progression. |
| Demonshade | No playable armor item set or project renderer integration found in the inspected Java/resource tree. | Use the owner's supplied reference; preserve the recognizable flame-like headpiece; author original geometry, texture, renderer, registrations, and progression. |
| Catastrophe | No playable armor item set or project renderer integration found in the inspected Java/resource tree. | Confirm its intended source mapping and requirements before authoring. |
| Cataclysm | No playable armor item set or project renderer integration found in the inspected Java/resource tree. | Confirm its intended source mapping and requirements before authoring. |

## Source JAR armor inventory

The inspected RoACW 1.2.4 JAR contains these armor geometry resources:

- `arsenal_t1_armor.geo.json`
- `arsenal_t1_armor_alt.geo.json`
- `auric_tesla_armor.geo.json`
- `auric_tesla_armor_capeless.geo.json`
- `distorted_envoy_armor.geo.json`
- `earthen_paladin_armor.geo.json`
- `fearmonger_armor.geo.json`
- `mars_armor.geo.json`
- `plaguebringer_armor.geo.json`

The source inventory is also recorded in `docs/source-armor-asset-inventory.md`. The JAR's source filenames are not automatically one-to-one mappings to the seven planned Ashen Remnants sets. Keep unverified mappings unassigned.

## Existing Exo-Tech technical state

- `ExoTechArmorItem` is a GeckoLib armor item and registers the `animation.mars_armor.idle` controller.
- `ExoTechArmorRenderer` points to `assets/ashenremnants/geo/armor/mars_armor.geo.json`, `textures/armor/mars_armor.png`, and `animations/mars_armor.animation.json`.
- The renderer attaches `AutoGlowingGeoLayer`.
- The animation resource contains authored antenna sway and subtle core rotation channels.
- These files existing and being connected do not prove correct equipped rendering, slot alignment, animation playback, or emissive appearance. Those require a running client test.

## Important source-fidelity and rights boundary

The JAR is a reference only and declares All Rights Reserved. Do not copy its protected model, texture, animation, or compiled implementation files into distributable project resources. Author independent Ashen Remnants assets and code. Use source inspection to confirm visual and technical facts, and document uncertain mappings.

## Next implementation order

1. Finish and validate Exo-Tech's equipped model/texture/animation pipeline.
2. Implement Auric Tesla as the next new custom armor set after confirming its approved mapping.
3. Implement Demonshade from the owner's reference, especially its flame-like headpiece.
4. Implement the remaining planned sets: Catastrophe and Cataclysm.
5. Finish Ashen Plate and Voidweave custom presentation.
6. Run resource validation, Gradle build, CI, client startup, and in-game armor checks. Record each verification level separately.

Do not call the armor program finished until all seven planned sets have their intended four-piece content, original custom visuals, required safe abilities/progression, and appropriate verification. If any source or testing dependency remains unavailable, mark that specific part incomplete rather than claiming completion.
