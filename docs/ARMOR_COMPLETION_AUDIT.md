# Armor Completion Audit — 2026-12-21

Repository: `macclark656-create/space`  
Branch: `main`  
Scope: armor only. Accessories remain paused.

## Purpose

Record the current armor implementation state and distinguish JAR-confirmed source armor from project-specific concepts. This is not a claim that the armor sets are complete.

## Confirmed source JAR inventory

The uploaded RoACW 1.2.4 JAR was inspected directly. Its armor geometry resources are:

- `arsenal_t1_armor.geo.json`
- `arsenal_t1_armor_alt.geo.json`
- `auric_tesla_armor.geo.json`
- `auric_tesla_armor_capeless.geo.json`
- `distorted_envoy_armor.geo.json`
- `earthen_paladin_armor.geo.json`
- `fearmonger_armor.geo.json`
- `mars_armor.geo.json`
- `plaguebringer_armor.geo.json`

Related armor textures exist for Arsenal T1, Auric Tesla, Distorted Envoy, Earthen Paladin, Fearmonger, Mars, and Plaguebringer.

**Ashen Plate and Voidweave are not present in the JAR.** A direct archive inventory found no matching armor geometry, texture, animation, or item resource names for either. They have been removed from the active armor lineup. The earlier repository audit was wrong to say no registrations existed: four item registrations, two materials, item models, textures, and recipes were present. Those registrations and their associated item/model/recipe/armor-layer resources have now been deleted. The eight obsolete item localization keys were also removed from both staged and runtime English language files. Do not restore them unless the owner separately requests original non-JAR armor concepts.

The JAR's source filenames are not automatically one-to-one mappings to every planned Ashen Remnants armor name. Keep unverified mappings unassigned.

## Current Ashen Remnants implementation

| Planned set | Current repository state | Remaining work |
|---|---|---|
| Exo-Tech | Four armor items, material, Create recipes, passive per-piece effects, Mars-based GeckoLib renderer, original idle animation, and glow-mask layer are present. | Validate equipped rendering and animation in-game; verify alignment and emissive output; finish inventory presentation; verify survival progression and final piece abilities. |
| Auric Tesla | Four armor items, material, creative-tab entries, item models/localization, GeckoLib renderer, and runtime-adapted geometry are registered. The original independent 13-bone/19-cube model and 128×128 swatch texture remain draft art. | Complete original detailed geometry/texture and inventory icons (current icons are temporary vanilla gold armor); add approved survival progression/repair material after confirming Cataclysm compatibility; validate equipped rendering, glow, and client/server startup. |
| Demonshade | No playable armor item set or project renderer integration found in the inspected Java/resource tree. | Use the owner's supplied reference; preserve the recognizable flame-like headpiece; author original geometry, texture, renderer, registrations, and progression. |
| Catastrophe | No complete playable armor item set found in the inspected project tree. | Confirm its approved requirements and source mapping before authoring. |
| Cataclysm | No complete playable armor item set found in the inspected project tree. | Confirm its approved requirements and source mapping before authoring. |

## Auric Tesla asset staging checkpoint — 2026-12-21 (historical)

This section records the initial asset-only checkpoint. Its statements that runtime registrations and the renderer were missing were superseded by the later runtime integration section below.

- Reused the existing independently authored `assets/blockbench/auric_tesla/auric_tesla_armor.geo.json` and `auric_tesla_armor.png` already in the repository.
- Added copies to the runtime resource paths `src/main/resources/assets/ashenremnants/geo/armor/auric_tesla_armor.geo.json` and `src/main/resources/assets/ashenremnants/textures/armor/auric_tesla_armor.png`.
- Geometry, bone pivots, cube positions, and UVs were not modified. Texture is 128×128.
- This is asset staging only: no Auric Tesla item registration, material, renderer, recipe, animation, or in-game verification has been added yet.
- Integration preflight found 13 bones with six top-level bones named `head`, `body`, `rightArm`, `leftArm`, `rightLeg`, and `leftLeg`. The existing Exo-Tech GeckoLib renderer uses the conventional `bipedHead`, `bipedBody`, `bipedRightArm`, `bipedLeftArm`, `bipedRightLeg`, and `bipedLeftLeg` roots. The current Auric Tesla draft must receive a deliberate Blockbench/renderer compatibility pass before it is connected; do not assume it is plug-compatible.
- The source JAR's Auric Tesla animation has an empty looping `idle` entry with no bone channels. It cannot be used as a visible animation.
- The source material's reference values are boots 13, chestplate 18, leggings 16, helmet 13 protection; durability multiplier 45; enchantment value 18; toughness 10; and zero knockback resistance. These are recorded for reference only, not copied compiled implementation.
- The four source crafting recipes depend on Cataclysm armor/items and a source-specific tech-armor tag. Confirm equivalent approved project dependencies before creating any Ashen Remnants recipe.

## Existing Exo-Tech technical state

- `ExoTechArmorItem` is a GeckoLib armor item and registers the `animation.mars_armor.idle` controller.
- `ExoTechArmorRenderer` points to `assets/ashenremnants/geo/armor/mars_armor.geo.json`, `textures/armor/mars_armor.png`, and `animations/mars_armor.animation.json`.
- The renderer attaches `AutoGlowingGeoLayer`.
- The animation resource contains authored antenna sway and subtle core rotation channels.
- These files existing and being connected do not prove correct equipped rendering, slot alignment, animation playback, or emissive appearance. Those require a running client test.

## Important source-fidelity and rights boundary

The JAR is a reference only and declares All Rights Reserved. Do not copy its protected model, texture, animation, or compiled implementation files into distributable project resources. Author independent Ashen Remnants assets and code. Use source inspection to confirm visual and technical facts, and document uncertain mappings.

## Next implementation order

Follow the owner's updated 2026-12-23 work order. The approved ten-set lineup is unchanged; this is scheduling only.

1. Finish Auric Tesla, including proper homing projectile behavior, remaining ability fidelity, independent visual detail, survival progression, and client validation.
2. Finish Earthen Paladin's ability/visual validation and progression gaps.
3. Finish Plaguebringer's bee waves, jet visuals, and validation. The first bee-wave implementation currently uses vanilla Bee entities as a documented approximation of the reference custom projectile.
4. Finish Arsenal T1's narrowly scoped shock protection only if a concrete weapon/effect mapping is found; do not add broad immunity.
5. Finish Mars / Exo-Tech's cannon orientation, flight behavior, equipped model, texture, animation, and progression validation.
6. Only after all other armor work, complete the final five in this exact order: Fearmonger, Distorted Envoy, Catastrophe, Cataclysm, Demonshade. Catastrophe, Cataclysm, and Demonshade must be the final three sets worked on.
7. Run resource validation, Gradle build, CI, client startup, and in-game armor checks. Record each verification level separately.

Do not call the armor program finished until all remaining approved sets have their intended four-piece content, original custom visuals, required safe abilities/progression, and appropriate verification. Ashen Plate and Voidweave are not part of the current lineup.


## Auric Tesla runtime integration and visual follow-up — 2026-12-21

The runtime bone adapter, renderer, material, and four item registrations are now present. The independent geometry remains a 13-bone/19-cube blockout and the 128×128 texture is a flat swatch/motif atlas; these are not final detailed armor art. Temporary inventory icons use vanilla golden armor sprites. The next armor task is visual detailing and client validation, not another registration pass. Full details and commits are in `docs/change-notes/2026-12-21-auric-tesla-runtime-integration.md`.


## User screenshot target and required correction — 2026-12-20

The central gold/brass Minecraft-style armor circled in the user's new screenshot is the target reference. It has a tall helmet crest, stepped brow/cheek plates, dark face recess with cyan eyes, layered gold/brass plates, dark joint gaps, and a pale cyan chest focal accent. Confirm exact set identity against the JAR before implementation. The previous generic geometry/texture pass was rejected and is not complete. Follow the detailed JAR rule and comparison workflow in `docs/reference-notes/2026-12-20-jar-rule-and-armor-reference-direction.md`.


## Direct source comparison checkpoint — 2026-12-23

This checkpoint supersedes any older table above where it conflicts with the current `main` Java tree.

| Owner order | Current implementation evidence | Status | Remaining work |
|---:|---|---|---|
| 1. Auric Tesla | Four registered items/material, `AuricTeslaArmorItem`, `AuricTeslaArmorRenderer`, revive/charge/dash in `ArmorAbilityHandler` | PARTIAL | Correct fixed 16-health dash heal to 10 + 20% of actual damage dealt; replace vanilla Arrow stand-in with an original homing dart entity; finish armor visual detail/icons/progression; verify client/server behavior. |
| 2. Earthen Paladin | Four registered items/material, `EarthenPaladinArmorItem`, renderer, pulse and effects | PARTIAL | Verify temporary attribute cleanup, 10-block recipient filtering, effect duration/cooldown, pulse visuals, recipes, and multiplayer behavior. |
| 3. Plaguebringer | Four registered items/material, renderer, 20-second bounded flight and 5-second support wave cadence | APPROXIMATION | Replace vanilla Bee stand-ins with an original custom Plague Bee; finish directional jet control and canister/booster presentation; verify flight permission lifecycle and multiplayer. |
| 4. Arsenal T1 | Four registered items/material and `ArsenalT1ArmorRenderer` | PARTIAL | Finish intended geometry/texture/icons/progression; inspect Arsenal weapon source for the exact self-shock effect. The current armor item class does not implement a narrow shock handler; do not add broad immunity. |
| 5. Mars / Exo-Tech | Four registered items/material, item renderer, bounded 60/60 flight, cannon activation/session/entity/client-renderer classes | PARTIAL | Verify cannon yaw/pitch tracking, placement, lock-on, both attack modes, 60/60 timer, permission preservation, respawn/relog/dimension cleanup, equipped appearance and emissive rendering in-game. |
| 6. Fearmonger | Four item registrations, `FearmongerArmorItem`, renderer and source-mapped resources | NOT STARTED FOR SCHEDULE | Wait until sets 1–5 are complete; then verify passive stats, recipes, visual alignment and source behavior. |
| 7. Distorted Envoy | Four item registrations, `DistortedEnvoyArmorItem`, renderer and source-mapped resources | NOT STARTED FOR SCHEDULE | Wait until Fearmonger is complete; inspect its source animation and verify passive stats, recipes and equipped appearance. |
| 8. Catastrophe | No dedicated armor item class/registration found in the current Java tree; no source-JAR armor item class | NOT STARTED | Obtain/confirm approved external design and ability requirements; keep eighth in sequence. |
| 9. Cataclysm | No dedicated armor item class/registration found in the current Java tree; no source-JAR armor item class | NOT STARTED | Obtain/confirm approved external design and ability requirements; keep ninth in sequence. |
| 10. Demonshade | No dedicated armor item class/registration found in the current Java tree; no source-JAR armor item class | NOT STARTED | Obtain/confirm approved external design and ability requirements; keep tenth in sequence. |

No in-game, dedicated-server, or multiplayer test is claimed by this source inspection. A registered item, renderer class, or passing CI run is not sufficient evidence of armor completion.


## Auric Tesla update — 2026-12-23

- `ArmorAbilityHandler.auricDash`: fixed the confirmed flat-16 healing mismatch. Successful hits now measure target health plus absorption before/after the hit and award `10 + 0.20 × measured damage`.
- Knockback is now limited to successful hits.
- Reference basis: previously inspected RoACW 1.2.4 bytecode finding recorded in `docs/REFERENCE_JAR_WORK_LIST.md`; no fresh full JAR audit is claimed.
- Status: PARTIAL. Build/CI, client, server, in-game, and multiplayer checks remain pending. Vanilla Arrow darts are still an approximation.
- Commit: `e8c57b777eb6556c049767b0909cc4115e8b5a0c`.
