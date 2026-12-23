# Resume Note — Ashen Remnants

Last updated: 2026-12-21  
Repository: https://github.com/macclark656-create/space  
Branch: `main` only

## Current owner direction

**Accessories are paused for now. Do not delete or undo existing accessory work.** Leave the current accessory registrations, resources, and notes intact. Do not continue accessory implementation until the user explicitly asks to resume it.

Active focus is armor first, then safe spell visuals and animations. Ashen Plate and Voidweave have been removed from the active armor lineup because direct inspection of the uploaded RoACW 1.2.4 JAR found no matching armor resources; repository code search also found no matching AshenPlate or Voidweave identifiers. Do not add them unless the owner separately requests original non-JAR armor concepts. Their prior registrations, materials, item models, item textures, armor layer textures, and recipes have now been removed from the project. Follow `docs/ACTIVE_WORK_LIST.md` for the work order and `docs/ASHEN_REMNANTS_SOURCE_FIDELITY_RULES.md` for the standing source-fidelity rules.

## Reference and asset rules

- The supplied RoACW 1.2.4 JAR is the reference to consult whenever original names, appearance, models, textures, animation intent, recipes, or other source details need checking.
- The JAR declares `All Rights Reserved`. Use it as a reference only; do not copy its protected assets or compiled implementation into distributable project resources. Author original code and assets.
- Do not invent source-to-project armor or spell mappings. Record unknown mappings as unassigned until verified.
- Preserve the Mars geometry/base texture/glow mask already in the repository unless a verified, justified change is needed.
- Auric Tesla's source animation file was inspected and contains only an empty looping idle entry; it has no bone channels. Do not claim it provides visible animation.
- Keep restricted weapon-related content out of scope and do not expand damaging combat behavior.

## Work completed in earlier slices

- Exo-Tech: added an original looping idle animation using the existing Mars geometry's `antennaLeft`, `antennaRight`, and `core` bones. Connected the animation resource and controller. The existing glow-mask render layer remains attached.
- Accessories: added localized tooltips to attribute accessory items explaining the compatible-slot requirement and number of attribute effects. Modifier values and application logic were not changed.
- Fourteen non-weapon accessories are already registered in the project. They are **paused, not removed**, and their current implementation may still contain placeholders.
- Exact earlier commits:
  - Animation resource: `230f7819ca3ce368d8a37fe37bc29a9f2461cdf8`
  - Animation controller: `d5fce44cf0f4f7a7e275b1dcb515f88bbdf929f5`
  - Renderer animation resource: `bc2002945c6d33866406476be295c40b294d64bc`
  - Accessory tooltip: `4c7b9637230a56ad5d5f669f9a80d6eb8df48649`
  - Accessory translations: `c99abe6b5ff071e7e53a5a41c5cfbceb31d7eb9a`
- Change notes include `docs/change-notes/2026-12-20-exotech-idle-animation.md`, `docs/change-notes/2026-12-20-accessory-tooltip-and-freshness.md`, and `docs/change-notes/2026-12-20-roacw-accessories.md`.

## Verification status

- Earlier CI run #109 passed for its own earlier commit only.
- Previously noted CI runs #133, #176, and #180 were queued/in progress at the time they were checked. Recheck the latest workflow run before reporting a pass.
- The Exo-Tech animation has not been verified in a running Minecraft client. Dedicated-server startup, armor alignment, emissive appearance, and accessory runtime behavior still require testing.
- A successful Gradle build verifies compilation/packaging only; it does not prove visual or gameplay correctness.

## Active work order

1. **Current armor group:** finish Auric Tesla, Earthen Paladin, Plaguebringer, Arsenal T1, and Mars / Exo-Tech. Preserve working abilities and complete the remaining reference-backed behavior, visuals, and validation.
2. **Final five — do not start early:** after all other armor is complete, work on Fearmonger, then Distorted Envoy, then Catastrophe, then Cataclysm, then Demonshade. Catastrophe, Cataclysm, and Demonshade must be the final three sets worked on. Keep all ten approved armor sets in the lineup; this is only a scheduling order.
3. **Spell presentation and animations:** after the armor priorities, audit safe spell visuals and animation resources, author original assets, and validate resource paths and rendering.
4. **General validation:** validate resources, build, check CI, and separately test client/server startup and in-game rendering where possible.
5. **Accessories:** paused. No accessory implementation work until the user requests it. Do not delete existing accessory work.

The detailed checklist is in `docs/ACTIVE_WORK_LIST.md`; the source and implementation audit is in `docs/ARMOR_COMPLETION_AUDIT.md`.

## Freshness rules

- Before each Git write, fetch the latest `main` file and its current SHA.
- Add one dated file under `docs/change-notes/` for every meaningful code, asset, recipe, configuration, or gameplay change.
- Update `PROGRESS.md`, `KNOWN_ISSUES.md`, and this resume note when implementation state or verification changes.
- Record exact commit SHAs and CI run IDs/conclusions. Distinguish resource validation, build/package, client startup, dedicated-server startup, in-game rendering, and multiplayer verification.
- Re-check the live source JAR and CI before resuming after a pause; do not rely on stale notes where current code disagrees.
- Never mark a feature complete merely because it has a registry entry or resource file.

## Latest accessory milestone — retained but paused

- Added 14 JAR-identified non-weapon accessories as original Ashen Remnants implementations: five Affinity Rings, Alchemical Decanter, Auric Codex, Earthen Paladin Oath, Eldritch Soul Artifact, Ethereal Talisman, Evasion Scarf, Nightmare Tome, Statis Curse, and Wings of Rebirth.
- Registered them in the creative tab, gave them passive attribute modifiers, localized names, item model JSONs, and shaped crafting recipes.
- Their current item models use vanilla textures as temporary stand-ins. Custom art, wearable 3D renderers, slot runtime validation, balance, and in-game testing remain outstanding.
- Added data tags assigning rings to `ring`, the decanter/artifact/talisman to `belt`, the codex/oath/tome to `charm`, scarf/curse to `necklace`, and wings to `back`.
- Excluded Burst Sheath, Elemental Gauntlet, Elemental Quiver, and High Ruler Shield because they are weapon/shield-associated.
- Keep this work intact. Do not expand or remove it while accessories are paused.


## Armor scope correction — 2026-12-20

- Rechecked the actual uploaded JAR archive, not just the earlier audit summary. It contains 1,341 entries; searching armor-related resource names and the Ashen Plate/Voidweave spelling variants returned no matches.
- The active armor lineup is five sets: Catastrophe, Cataclysm, Auric Tesla, Demonshade, and Exo-Tech. Do not restore Ashen Plate or Voidweave unless the owner explicitly approves original non-JAR concepts.
- GitHub Issue #3 and the armor work notes now reflect this correction. No source JAR assets were copied into the project.


## Armor implementation checkpoint — 2026-12-21

- Reused the existing independently authored Auric Tesla Blockbench geometry and texture already in the repository. Staged runtime copies at `src/main/resources/assets/ashenremnants/geo/armor/auric_tesla_armor.geo.json` and `src/main/resources/assets/ashenremnants/textures/armor/auric_tesla_armor.png`. Geometry and UVs were left unchanged. Commit: `582110a19a65f030202363e10062ced5ec7828fa`.
- Auric Tesla is not yet connected to a runtime renderer or registered as a playable four-piece set. Do not claim completion.
- Removed Ashen Plate/Voidweave registrations and all related project item models, textures, armor-layer textures, and recipes. Commits: `a660ddac33d82a00f6161a3d8064162da8461050`, `9994df6bf1e41b09fb55405f4a30601df5f5ed6f`, `f83cbc4d3204ef782a3ea46953e06d1a8f39f77a`.
- Demonshade work was explicitly deferred; no Demonshade assets or code were changed in this slice.
- No build, client startup, or in-game rendering test has been recorded for these changes. Recheck CI before reporting compile status.


## Auric Tesla integration preflight — 2026-12-21

- Rechecked the staged independent model and source reference. The current 13-bone project draft uses six root names (`head`, `body`, `rightArm`, `leftArm`, `rightLeg`, `leftLeg`) that differ from the existing Exo-Tech renderer's `biped*` root convention. Do not connect it directly without a deliberate Blockbench/GeckoLib compatibility pass that preserves its silhouette and texture.
- The source JAR's Auric Tesla `idle` animation has no bone channels. It cannot provide visible motion.
- Source Auric Tesla material reference values: boots 13, chestplate 18, leggings 16, helmet 13 protection; durability multiplier 45; enchantment value 18; toughness 10; zero knockback resistance. Treat as reference facts, not a mandate to copy source implementation.
- Source crafting recipes require Cataclysm items and a source-specific tech-armor tag. Confirm equivalent project dependencies before making Ashen Remnants recipes.
- No code or asset files were changed during this preflight. See `docs/change-notes/2026-12-21-auric-tesla-integration-preflight.md`.


## Auric Tesla runtime integration — 2026-12-21

- Auric Tesla now has four registered armor items, a material, a GeckoLib renderer, an adapted runtime geometry, item model JSONs, localization, and creative-tab entries. See `docs/change-notes/2026-12-21-auric-tesla-runtime-integration.md`.
- The runtime adapter preserves the independent model's 19 cubes, pivots, and UVs, but changes root names and inserts standard armor child bones. Test actual armor-slot rendering before treating the geometry mapping as confirmed.
- Protection reference values are helmet 13, chestplate 18, leggings 16, boots 13; durability multiplier 45; enchantment 18; toughness 10; knockback resistance 0. Repair ingredient remains empty.
- No survival recipes/progression, dedicated item icons, glow layer, or visible animation are implemented. Source recipes rely on unconfirmed Cataclysm items/tags.
- CI run #223 was queued at last check. No build or in-game verification is claimed.


## Auric Tesla art quality note — 2026-12-21

The runtime hookup exists, but a direct visual inspection of the existing 128×128 PNG shows a flat color-swatch/geometric-motif atlas rather than finished armor texturing. The 13-bone/19-cube geometry is also a compact draft. Continue with a dedicated detail pass against an approved reference before considering Auric Tesla's visuals complete. The current renderer hookup is not in-game verified.


Reference comparison: the JAR's Auric Tesla geometry is 41 bones/74 cubes at 256×256; the current independent draft is 13 bones/19 cubes at 128×128. Visual-detail pass should add original articulated armor forms and an independently painted gold/brass, charcoal, red/orange, and restrained cool-highlight palette. Do not copy protected source geometry or texture files.


- Auric Tesla inventory models now use vanilla golden-armor icons as temporary placeholders instead of showing the full 128×128 swatch atlas. Original per-piece inventory icons remain outstanding.


## Latest CI failure and repair — 2026-12-21

- Latest checked failure was run #272, which passed resource validation and failed `:compileJava` with 16 unresolved symbols.
- Root causes: obsolete Ashen Plate/Voidweave references remained in `GearAttributeHandler`; `ModTiers` and the creative-tab icon still referenced removed `ASH_INGOT`.
- Fixes pushed in commits `51846cc58dc33a33b273403becb88dbfe059a912`, `fcca4dfe72e696eeae2c76ede6997090cf7df3c4`, and `340291ebeb560e628f88acf9d53ad0097eec6d77`. A change note was added in `625f0f4c3ae06a1dcce649c33ec7ba9912bd9646`.
- Runs #273 and #274 were queued after the first two fixes at last check. Recheck current CI; do not claim compilation or packaging success until a run completes successfully.


## Follow-up CI syntax correction — 2026-12-21

- Run #279 got past resource validation and dependency retrieval, then failed at compileJava due to a dangling `else if` at `GearAttributeHandler.java:39` after stale armor branches were removed.
- Corrected the first Exo-Tech attribute condition to `if` in commit `776f3e841c4ca061934b915c99cabb51219f9d83`.
- Change note: `docs/change-notes/2026-12-21-ci-conditional-fix.md`.
- Recheck the workflow triggered by this commit. Compilation/package success is not yet verified.

## Owner visual quality direction — 2026-12-21

- Treat Auric Tesla and Exo-Tech as a quality-focused armor milestone: the owner wants detailed, polished, reference-faithful results they can be proud of, not placeholder-looking models or a renderer-only implementation.
- Build Auric Tesla from the existing GitHub geometry/texture and replace its four temporary golden-armor inventory icons with correct individual art. Compare Exo-Tech's actual equipped appearance to the detailed reference and fix gaps in model, texture, alignment, icons, glow, and animation.
- Check helmet, chestplate, leggings, and boots individually in inventory and equipped, including front/side/back and full-set appearance. Do not treat a successful build as visual verification.
- Use the JAR as a reference, but do not redistribute its protected PNGs without authorization; author original matching item art if permission is not established.
- Full acceptance criteria: `docs/change-notes/2026-12-21-armor-pride-quality-target.md`.


## Auric Tesla Geo/texture refinement — 2026-12-20

The existing owner-provided Geo model now has layered helmet, cuirass, shoulder, arm, knee, shin, and boot details. Its flat 128×128 swatch atlas was replaced with original gold/brass and cyan-enamel pixel art. Blockbench source and runtime copies were both updated. Build and in-game rendering remain unverified. See `docs/change-notes/2026-12-20-auric-tesla-geo-texture-refinement.md`.


## Owner priority clarification — 2026-12-20

Armor model and texture work is first priority. Improve the supplied Geo/texture assets directly, then improve the safe non-weapon inventory icons visible in the owner's screenshot. Safe spell visuals follow after armor and item presentation. Accessories remain paused.


## Resume instructions — 2026-12-20

Start by reading `docs/reference-notes/2026-12-20-jar-rule-and-armor-reference-direction.md`. The supplied screenshot's red-circled central gold armor is the visual target. First inspect JAR registry/model/texture data and current GitHub state, then correct that armor. Next update only the four Exo-Tech inventory icons. Exo-Tech 3D model and all other Exo-Tech presentation files are explicitly off-limits. Do not assume the previous rollback happened; compare current main to the pre-pass commit first. Do not copy protected assets without permission or claim unverified build/render success.

## Inventory icon repair update — 2026-12-21

The user explicitly resumed inventory icon work, including icon-only updates for accessories despite the general accessory-feature pause. Read `docs/change-notes/2026-12-21-original-inventory-icon-redraws.md`. Original pixel-art redraws were committed for affinity rings, utility accessories, Wings of Rebirth, Auric Tesla inventory pieces, Exo Mechs Core, Exo Circuit and Exo Alloy Ingot. The user's Exo Prism, Dubious Plating and Mysterious Circuitry image references remain the source references for those icons. Do not copy additional protected JAR sprites; inspect the JAR for exact names/details and create original redraws. One plating item only: registry ID `exo_plating`, display name Dubious Plating; preserve the Create pressing recipe input/output IDs. Exo-Tech wearable model/texture/renderer/animation remain off-limits. Next: run CI build, inspect logs, then ask for/inspect a fresh in-game inventory screenshot to refine remaining visual mismatches. Accessory gameplay/features remain paused; icon-only edits are allowed by explicit request.

## Follow-up Exo inventory sprite fixes — 2026-12-21

See `docs/change-notes/2026-12-21-armor-icons-and-exo-reference-sprites.md`. Auric Tesla helmet/chestplate/leggings/boots inventory icons restored to pre-redraw versions from `a51daf95cc1b41be5b8d6bb447d9637e3137903e`. `exo_circuit.png` uses the supplied Mysterious Circuitry image; `exo_mechs_core.png` uses supplied Exo Prism image. Keep the user's JAR rule: inspect JAR for source truth, don't substitute invented visuals or bulk distribute protected JAR sprites. Preserve one Dubious Plating item and its existing recipe; don't alter armor models or Exo-Tech wearable assets. Next: validate build and inspect a fresh in-game inventory screenshot.

## JAR accessory icon update — 2026-12-21

See `docs/change-notes/2026-12-21-jar-accessory-icon-reference-pass.md`. Added original redraw textures and item models for the four verified JAR Curios: Elemental Gauntlet, Elemental Quiver, Burst Sheath, High Ruler Shield. JAR registry and visual references were inspected; JAR sprite files were not redistributed. These are resource-only placeholders, not registered or functional inventory items. Next: run CI build and inspect icons in a client before any item registration.

## Accessory icons now reference original JAR sprites — 2026-12-21

The earlier local redraws for Elemental Gauntlet, Elemental Quiver, Burst Sheath, and High Ruler Shield were removed. Their item model JSONs now reference the exact GUI sprite assets inside RoACW (`roacw:item/elemental_gauntlet_gui`, `roacw:item/elemental_quiver_gui`, `roacw:item/burst_sheath_gui`, `roacw:item/high_ruler_shield_gui`). This follows the JAR rule while avoiding copying All Rights Reserved images into Ashen Remnants. RoACW must be installed at runtime. See `docs/change-notes/2026-12-21-jar-accessory-icon-reference-pass.md`. Build and client validation pending.

## Remaining inventory icons now use original JAR textures — 2026-12-21

Expanded the RoACW reference pass to the five affinity rings, Alchemical Decanter, Auric Codex, all four Auric Tesla armor item icons, Earthen Paladin Oath, Eldritch Soul Artifact, Ethereal Talisman, Evasion Scarf, Nightmare Tome, Statis Curse, Wings of Rebirth, Exo Circuit -> Mysterious Circuitry, and Exo Plating -> Dubious Plating. Old local PNGs for these mapped items were removed. The four prior accessory refs remain. Custom items without verified JAR equivalents stay unchanged; Exo Mechs Core retains the supplied Exo Prism. No Exo-Tech wearable model/texture changed. RoACW must be installed for cross-mod texture references. See `docs/change-notes/2026-12-21-jar-accessory-icon-reference-pass.md`. Next: build and inspect in-game inventory.

## Runtime compatibility warning — 2026-12-21

The supplied `roacw-1.2.4.jar` metadata identifies a Forge 1.20.1 build, while this Ashen Remnants project targets NeoForge 1.21.1. The current `roacw:` item-model texture references are therefore source-accurate references but are **not proven resolvable in the project's target modpack**. The resource validator now permits this explicitly external namespace so it can proceed with the build; it does not claim those textures are bundled or runtime-loadable. Do not mark inventory rendering complete until a compatible RoACW asset provider/version is confirmed. Do not copy the All Rights Reserved JAR sprites into the project without redistribution permission.


## Plating and circuitry icon repair — 2026-12-21

- The exo_plating item model now uses local ashenremnants:item/dubious_plating; the exo_circuit item model uses local ashenremnants:item/mysterious_circuitry.
- Original 16×16 pixel-art textures were added. The official Calamity Wiki pages were used as naming/theme references; exact third-party sprites were not copied.
- Item IDs and existing recipes are unchanged. One plating item only; its display name remains Dubious Plating.
- Recheck CI, then inspect both icons in the Minecraft creative inventory. Do not claim rendering verified until a client test confirms it.


## Inventory icon resource repair — 2026-12-21

- Local packaged icon textures now exist for the five affinity rings and the listed accessory/material items shown in the user's contact sheet.
- Their 20 item models now point to `ashenremnants:item/...` textures, so they no longer depend on the Forge 1.20.1 `roacw:` namespace at runtime.
- Armor icons and all Auric Tesla armor icons/models were intentionally left untouched. Exo Mechs Core remains linked to Exo Prism. Existing IDs and recipes unchanged.
- Check the next GitHub Actions build and inspect the client inventory before declaring the visual issue fully resolved.


## Creative-tab cleanup and Exo Prism icon — 2026-12-21

- Removed Mysterious Circuitry from the Ashen Remnants creative-tab display order (the registry ID remains registered to avoid breaking existing worlds or recipes).
- Changed the Exo Mechs Core inventory model to use the existing `ashenremnants:item/exo_prism` texture resource instead of the missing `exo_mechs_core` texture.
- Did not change armor icons, Auric Tesla icons/models, Exo-Tech wearable assets, or the other marked icons.
- The newly uploaded WebP was not converted because data analysis is temporarily unavailable; this change uses the Exo Prism PNG already present in the repository. Confirm it visually in-game after the build.


## Exo Prism source image applied — 2026-12-21

- Converted the user's uploaded `Exo_Prism(1).webp` directly to PNG at its native 32×52 dimensions with alpha transparency preserved.
- Replaced `src/main/resources/assets/ashenremnants/textures/item/exo_prism.png` with that exact converted image. The Exo Mechs Core item model already points to `ashenremnants:item/exo_prism`.
- No armor icons, Auric Tesla icons/models, Exo-Tech wearable assets, other item icons, or item registrations were changed in this step.
- Build and in-game visual verification are pending.


## Exo Prism icon proportion adjustment — 2026-12-21

- Widened the user's supplied Exo Prism PNG from 32×52 to 36×52 pixels using nearest-neighbor scaling, retaining transparency and crisp pixel edges.
- The Exo Mechs Core model continues to reference `ashenremnants:item/exo_prism`.
- No other item icons, armor icons, Auric Tesla icons/models, Exo-Tech assets, IDs, or recipes were changed.
- CI build and in-game appearance require verification.


## Exo Prism proportion refinement — 2026-12-21

- Widened the Exo Prism sprite again from 36×52 to 40×52 pixels (25% wider than the original 32×52 upload), using nearest-neighbor scaling to keep pixel edges crisp and alpha transparency intact.
- Exo Mechs Core continues to use the `ashenremnants:item/exo_prism` texture.
- No other item icons, armor icons, Auric Tesla assets, Exo-Tech assets, registrations, or recipes were changed.
- Build and in-game appearance still need verification.


## Exo Prism icon scaled down without distortion — 2026-12-21

- Rebuilt the Exo Prism texture from the original user-uploaded 32×52 artwork, scaled proportionally to 10×16 and centered on a transparent 16×16 item-texture canvas.
- This reduces the on-icon footprint while preserving the source artwork's tall proportions instead of stretching it to fill the square texture.
- Exo Mechs Core continues to reference `ashenremnants:item/exo_prism`.
- No other item or armor icons, Auric Tesla assets, Exo-Tech assets, registrations, or recipes were changed.
- Verify the CI build and in-game inventory appearance.


## Arsenal T1 — registration foundation (2026-12-21)

- Registered `arsenal_t1_visor`, `arsenal_t1_cloak`, `arsenal_t1_pants`, and `arsenal_t1_boots`. Source protection, durability multiplier, enchantment override, and non-damageable behavior were confirmed from the uploaded JAR.
- All visuals are temporary vanilla iron placeholders. Independently author the recognizable hooded poncho/shoulder silhouette, texture/glow art, and four inventory icons. Add the source-confirmed +125 mana and +5% spell power attributes, verify material sound/repair behavior, and create a progression recipe only after its source ingredients are confirmed.
- CI run `50880823771` for the progress documentation commit was in progress when checked. No build pass or in-game rendering test is claimed.


## Armor ability continuation — 2026-12-23

- Plaguebringer now has a 5-second bee-wave schedule during its 20-second flight boost. The current independent implementation uses 1–3 vanilla Bee entities when hostile targets are within 24 blocks; bees are configured for 3 attack damage and apply the existing Plague effect for 200 ticks on hit. This is a gameplay approximation, not the reference custom Plague Bee projectile. Custom bee visuals/animation and jet booster visuals remain outstanding. Wave scheduling build #689 passed; bee hit-effect refinement commit `1c7508a1738bc1191c1a075771e51b59fedd95c6` is pending build #696.
- Experimental Auric projectile homing changes were reverted in commit `2ac5307e6607e7d426a6066ba9e7a3d7b4bd4d40` and are not part of current `main`. The custom God Killer Dart entity/model and source-matched behavior remain incomplete. Do not count the reverted experiment as finished.
- Plague flight cleanup now clears its bee-wave timer without revoking flight it did not grant. Build #695 passed.
- Current active code commits include `37388b0`, `b6d3004`, `aaffcab`, `2ac5307`, and the armor tooltip commits. The project now includes Earthen Paladin, Plaguebringer flight, and Exo-Tech passive ability tooltips. Progress, source audit, known issues, and Issue #3 record the current state and owner work order.
- No in-game or multiplayer testing has been performed. CI compilation and packaging must not be reported as gameplay verification.

## Development milestone roadmap — 2026-12-23

The current 17-milestone roadmap is in [`docs/DEVELOPMENT_MILESTONES.md`](DEVELOPMENT_MILESTONES.md). Preserve the approved ten-set order. The roadmap is preliminary against existing recorded JAR findings; a complete class-by-class audit of every relevant compiled class is still an open task and must not be claimed complete until evidence is recorded.


## Direct reference JAR audit checkpoint — 2026-12-23

The supplied `roacw-1.2.4.jar` was opened and enumerated directly. Confirmed: 1,341 ZIP entries; 443 compiled classes; 379 JSON resources; 230 PNGs; 40 OGG files; 36 mcmeta files; and 5 other files. All 443 class-file structures parsed successfully, indexing 3,496 methods and 1,902 fields. The archive declares All Rights Reserved and Forge 1.20.1. Ashen Remnants targets NeoForge 1.21.1.

**Coverage boundary:** archive entry enumeration and class-structure indexing are complete. The full method-by-method bytecode/behavior audit and whole-mod feature comparison are not complete. Do not claim otherwise. See `docs/REFERENCE_JAR_WORK_LIST.md` and `docs/DEVELOPMENT_MILESTONES.md`.

**Confirmed immediate Auric Tesla defect in current main:** `ArmorAbilityHandler.auricDash` currently awards a fixed 16 health per successful hit. The source reference rule is 10 health plus 20% of actual damage dealt. Correct this before implementing the custom dart. Current project darts remain vanilla Arrow approximations.

The focused comparison also confirms: Earthen Paladin's pulse is implemented but needs lifecycle/visual/progression verification; Plaguebringer uses vanilla Bee stand-ins rather than a custom Plague Bee; Arsenal T1's exact self-shock source is still unidentified; Mars/Exo-Tech needs in-game cannon orientation, lock-on, flight and lifecycle verification. Fearmonger and Distorted Envoy remain later in the approved schedule. Catastrophe, Cataclysm and Demonshade have no matching source-JAR armor item classes and need approved project-specific references.

Keep the owner-approved armor order unchanged. Accessories remain paused. After armor, continue safe spell visuals/animations. No in-game, dedicated-server, or multiplayer verification is claimed by this audit checkpoint.


## Latest implementation checkpoint — 2026-12-23

The Auric Dash healing mismatch has been corrected in `ArmorAbilityHandler.auricDash` (commit `e8c57b777eb6556c049767b0909cc4115e8b5a0c`). Each successful hit now grants 10 health plus 20% of measured damage removed from the target's health and absorption; knockback only occurs on successful hits. Existing 30-damage hit request, dash, eight-arrow count, and cooldown were preserved.

**Next task:** independently implement the custom Auric homing dart. The current project still uses vanilla Arrow stand-ins. Build/CI and in-game validation for the healing correction are not yet confirmed. Continue with Earthen Paladin, Plaguebringer, Arsenal T1, and Mars / Exo-Tech after Auric is complete; do not start Fearmonger early. Accessories remain paused.

Data analysis is temporarily unavailable in this session, so no fresh local JAR inspection was performed. Existing recorded bytecode findings were used for this narrowly scoped fix; the full JAR behavior audit remains incomplete.
