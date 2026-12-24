# Historical armor ability continuation — 2026-12-23 (superseded by the 2026-12-24 Auric Tesla updates below)

- Followed the owner-confirmed armor schedule: complete Auric Tesla, Earthen Paladin, Plaguebringer, Arsenal T1, and Mars / Exo-Tech first; then save the final five in this exact order: Fearmonger, Distorted Envoy, Catastrophe, Cataclysm, Demonshade. Catastrophe, Cataclysm, and Demonshade are the final three. The approved ten-set lineup is unchanged. Issue #3, `docs/ACTIVE_WORK_LIST.md`, `docs/ARMOR_COMPLETION_AUDIT.md`, and `docs/RESUME_WHILE_AWAY.md` record this order.
- Plaguebringer: added 5-second bee-wave scheduling during the 20-second boost, spawning 1–3 vanilla Bee approximations when hostile targets are nearby. The current hit effect uses the existing Plague effect for 200 ticks. Dedicated custom Plague Bee visual/animation and jet booster visuals remain outstanding. Commit `37388b0adb7696908513acedb149371f3fdc51fb`; build #689 passed. NeoForge post-damage event integration is in `aaffcab7fee907aeeeae614532fd86004c17ea0b`; build #702 passed.
- Auric Tesla (historical status at the time): an experimental projectile homing enhancement had been reverted in commit `2ac5307e6607e7d426a6066ba9e7a3d7b4bd4d40`. Subsequent 2026-12-24 work added and registered the custom God Killer Dart, original model/renderer/texture, reference homing/proximity/retarget behavior, and server-side impact visuals. See the current Auric Tesla continuation section below for the updated status.
- Plague flight cleanup now clears the next-bee timer even when the armor ability did not grant flight permission. Commit `b6d300437eaec4c5cd14897609056bee216f097f`; build #695 passed.
- No in-game or multiplayer verification has been performed. CI confirms compilation/resource packaging only. See `docs/armor-abilities-reference-audit.md` for the detailed source mapping and limitations.



## Armor lineup and ability implementation — 2026-12-23

- Owner-approved armor lineup expanded to ten sets in Issue #3, `PROJECT_REQUIREMENTS.md`, and `README.md`: Catastrophe, Cataclysm, Auric Tesla, Demonshade, Exo-Tech/Mars, Earthen Paladin, Plaguebringer, Arsenal T1, Fearmonger, and Distorted Envoy.
- Source audit is documented in `docs/armor-abilities-reference-audit.md`. The supplied JAR contains armor class groups for Auric Tesla, Mars, Earthen Paladin, Plaguebringer, Arsenal T1, Fearmonger, and Distorted Envoy. Catastrophe, Cataclysm, and Demonshade remain owner-approved project sets but were not found in the JAR armor package.
- Implemented in source: Auric Tesla chestplate revive (10 health/5 hearts, 15-second Auric Charge, exhaustion-based revive lockout), Auric Charge attribute bonuses/healing, full-set Auric Dash with eight projectile approximations and forward damage/healing, full-set Earthen pulse and ally buffs, and full-set Plaguebringer 20-second flight activation with 90-second cooldown.
- Added controls: H = Auric Dash, B = Earthen Protection, N = Plaguebringer Jet Boost. Requests are sent to the server; armor and cooldown checks are server-side.
- Compiled reference values used where tooltips conflict: Auric dash 600 ticks (30 seconds) vs 1-minute tooltip; Earthen 300 ticks active / 1,200 ticks cooldown (15 seconds / 60 seconds) vs 5-minute tooltip; Plaguebringer 400 ticks active / 1,800 ticks cooldown (20 seconds / 90 seconds) vs 5-minute tooltip.
- Mars limited flight remains 60 seconds airborne / 60 seconds recharge with status display in source.
- Not implemented yet: Arsenal's narrowly scoped shock protection (no dedicated shock effect/handler found in the inspected JAR), custom God Killer Dart entity/homing/model (current eight arrows are a gameplay approximation), Plague Bee waves/booster visuals, and missing Catastrophe/Cataclysm/Demonshade armor item/ability references. Fearmonger and Distorted Envoy have no confirmed special armor ability in the inspected classes.
- The first effect-registration build failed because the ally effect source file had not yet been created at that commit; subsequent commits add the missing class. GitHub Actions build #684 succeeded on commit `1ba7f7bba8f293a5aaab790e4a681b42564d46ff` ([run #684](https://github.com/macclark656-create/space/actions/runs/51389292951)); resource validation, Java compilation, JAR packaging, and artifact upload passed. This confirms compilation/package only, not in-game behavior.
- No in-game or multiplayer verification has been performed. A successful CI build will confirm compilation/package only.

# Ashen Remnants — implementation status

## Arsenal T1 build checkpoint — 2026-12-21

- [CI run 50880887841](https://github.com/macclark656-create/space/actions/runs/50880887841) completed successfully for `80ab1ba1419b9b00eba72b0212375c8c4df407f6`. Resource validation, Java 21 setup, dependency fetching, JAR build and artifact upload passed.
- This confirms compilation and packaging only. Arsenal T1 still uses temporary iron visuals; independent 3D assets, glow rendering, individual icons, mana/spell-power bonuses and repair progression remain outstanding. No in-game or multiplayer verification is recorded.

Last refreshed: 2026-12-20 after direct JAR recheck and armor scope correction. Accessories remain paused. See `docs/ACTIVE_WORK_LIST.md` and `docs/ARMOR_COMPLETION_AUDIT.md` for the current armor-first work order.

Last checked: 2026-12-20 (freshness pass after RoACW-inspired accessory registration and recipe commits). This file distinguishes source presence, CI compilation, and actual in-game verification.

## Verified repository state

- Minecraft 1.21.1 / NeoForge 21.1.266 / Java 21 target.
- GitHub Actions build run **#109** completed successfully on commit `61dd9ca02308755ff98d9d56ff917952d0ce8636`. Resource validation, Java 21 setup, Gradle JAR build, and artifact upload all passed. This verifies compilation and packaging only, not in-game rendering.
- CI compilation is not gameplay verification. No successful in-game or multiplayer test has been recorded. The earlier `ArmorItem.Type` switch omission was fixed, and the latest build #109 passed on the current checkpoint.
- Four Exo-Tech armor items, their item models/textures, armor material, per-piece attribute modifiers, and full-set modifiers are present. A new server-side armor ability handler now grants a distinct passive subsystem per equipped piece: visor night vision, cuirass resistance, greaves jump boost, and treads slow falling. The four Create mechanical-crafting recipes require an `Exo Mechs Core`; the core item is registered, but its boss-drop acquisition is not yet implemented.
- Exo Discharge is registered with Iron's Spells and exposed through five test scrolls in the creative tab.
- Boss progression enum, world-wide progression data, generic summon-item class, and a debug command are present as foundations.

## Recent code maintenance

- Fixed the Exo-Tech `exoArmor(...)` switch to explicitly reject `ArmorItem.Type.BODY`, resolving the non-exhaustive switch compile error found in CI run #106. Subsequent CI runs #107–#109 passed; latest known checkpoint is `61dd9ca02308755ff98d9d56ff917952d0ce8636`.
- **2026-12-21, commit `feea121bfde5d8574c910ec9b85991a987e31e52`:** marked `ExoTechArmorItem.createGeoRenderer(...)` as `@OnlyIn(Dist.CLIENT)` and documented the intent to keep renderer construction on the physical client. This is a classloading-safety improvement only; dedicated-server startup, client startup, and in-game rendering remain unverified. Detailed note: `docs/change-notes/2026-12-21-exotech-client-renderer-boundary.md`.
- The reference RoACW 1.2.4 JAR declares `All Rights Reserved`. Its bundled binary assets must not be copied into the repository or distributable build without rights-holder permission; use it as local reference only and create original/authorized replacements.

- Boss summon environment checks compare the dimension resource key by value rather than relying on object identity.
- Armor set bonuses are reconciled on the server once per second as well as immediately on equipment changes, reducing repeated attribute lookups while still restoring transient bonuses after player data loads.
- Added `scripts/validate_resources.py` and made CI run it. It checks packaged JSON syntax and duplicate keys, language-file values, recipe type IDs, local item-model texture references, imported Bedrock geometry structure and duplicate bone names, plus Mars base/glow PNG dimensions against the geometry texture dimensions. The expanded checks are included in the latest successful CI run #109.
- Added `MODPACK_COMPATIBILITY.md` documenting the uploaded `create test 1.0.0` profile inventory and integration risks.

## Armor runtime integration — first asset package milestone

- Added the original Mars armor Bedrock geometry to the actual Gradle resource tree at `src/main/resources/assets/ashenremnants/geo/armor/mars_armor.geo.json`.
- Added byte-for-byte source copies of `mars_armor.png` and `mars_armor_glowmask.png` to `src/main/resources/assets/ashenremnants/textures/armor/`. Their Git blob SHAs match the original source files, confirming exact copies. The earlier root-level `assets/ashenremnants/` archive copies are not relied on for runtime packaging.
- The geometry and both textures are now in `src/main/resources`, so Gradle can package them as mod resources. This does **not** mean the model is rendered by the game yet.
- GeckoLib 4.9.6 is pinned in `deps.tsv`, added to the Gradle runtime classpath, and declared as a required NeoForge mod dependency. The Exo-Tech renderer now references the Mars geometry, base texture, separate glow-mask layer, and a newly authored idle animation. The item controller is connected to that animation. The latest changes are committed, but their CI build and in-game rendering remain unverified.
- The new resource validator now guards the imported geometry and texture dimensions against accidental corruption. Next: confirm the source-model-to-armor-item mapping, implement a client-side GeoArmorRenderer with a verified GeckoLib 4.9.6 API, preserve the separate glow mask for a later emissive pass, then run the target client and inspect the equipped model. Do not claim in-game rendering until tested.

## Remaining work — not complete

| Area | Current state |
|---|---|
| Exo-Tech detailed custom 3D equipped model | GeckoLib renderer uses Mars geometry; glow-mask layer and original idle animation are connected; build and in-game rendering still unverified |
| Reference-matched Exo-Tech textures and inventory art | Existing assets are tiny/basic and need replacement |
| Four distinct player-facing Exo-Tech piece abilities | First implementation added as passive per-piece effects (night vision, resistance, jump boost, slow falling); requires in-game balance/UX verification and may be refined |
| Exo-Tech progression gate | Partially implemented: all four Create recipes require `ashenremnants:exo_mechs_core`; item registration and name are present, but the Exo Mechs boss does not yet exist to drop it |
| Exo Discharge survival acquisition | Not complete; current scroll access is creative-tab testing only |
| Auric Tesla and Demonshade sets | Not implemented |
| Other reference-matched armor sets and custom models | Not implemented |
| Eight boss entity types, models, animations, AI, attacks, phases, boss bars, sounds, loot | Not implemented |
| Registered boss summon items linked to real entity types | Not implemented |
| Multiplayer encounter scaling and gameplay validation | Not tested |
| Optional Create/Accessories compatibility | Not complete; both are currently declared required in mod metadata |
| Automated gameplay tests | None; Gradle test task has no test sources |

## Next implementation sequence

1. Finish Exo-Tech as a playable set: detailed original 3D model/rendering, faithful newly authored textures, four actual piece abilities, implement an Exo Mechs encounter drop for `exo_mechs_core`, and add survival spell acquisition.
2. Implement the remaining active armor sets—Auric Tesla, Demonshade, Catastrophe, and Cataclysm—in the approved order, preserving source appearances and only applying approved ability redesigns. Ashen Plate and Voidweave are excluded.
3. Implement the eight approved boss encounters end-to-end, beginning with Desert Scourge, then following the approved progression order.
4. Recreate the approved spell and weapon behaviors, then complete recipes, loot, sounds, particles, and progression.
5. Validate resource loading, client/server startup, survival recipes, boss encounters, persistence, and 2–4 player multiplayer in-game.

Do not label a feature complete merely because its registry entry, recipe JSON, or source class exists. Mark it **verified in-game** only after an actual game test.

## Owner handoff — 2026-12-21

The owner asked to use the supplied RoACW 1.2.4 archive as the reference basis for all remaining armor, spell, weapon, and animation work, and will be away for a while. See `docs/RESUME_WHILE_AWAY.md` for the full ordered continuation checklist. The archive declares `All Rights Reserved`; do not bulk-copy or redistribute its remaining assets without rights-holder permission. Continue asset mapping, implementation against already-authorized repository resources, and build verification.

Current Exo-Tech renderer inspection confirms:
- `ExoTechArmorRenderer` returns no animation resource.
- The Exo-Tech item controller returns `PlayState.STOP`; source animation playback is not connected.
- The renderer now attaches `AutoGlowingGeoLayer`; its in-game result is not yet verified.
- The first-pass renderer has not been verified in-game.

## RoACW reference extraction audit — 2026-12-21

- Inspected the owner-provided JAR and extracted 550 resource files to the temporary working area for local inspection: 245 JSON resources, 230 PNGs, 35 texture metadata files, and 40 OGG files.
- Added `docs/roacw-reference-extraction-audit.md` with the checked source paths, weapon/spell/armor groupings, selected animation identifiers, and implementation gaps. The source files themselves were not added to GitHub.
- Confirmed 12 weapon geometry references, Burning Meteor and Earth Splitter spell geometry, animated spell texture groups, and 22 exact `.animation.json` files.
- Important animation finding: the source Mars armor animation JSON contains an `idle` entry with no bone channels. The current Exo-Tech controller is still STOP/no-op, so no visible armor animation can be claimed.
- Current spell code includes Exo Discharge registration and radial lightning behavior, but survival acquisition remains unfinished. No source spell geometry is connected to an Ashen Remnants projectile renderer yet.
- No new armor/weapon/spell runtime feature is marked complete by this audit. The next code milestone is to resolve Exo-Tech client-safe renderer lifecycle and glow-mask rendering, then map Auric Tesla and individual weapon/spell assets to approved implementations.


## Freshness checkpoint — 2026-12-20

- Commits `230f7819ca3ce368d8a37fe37bc29a9f2461cdf8`, `d5fce44cf0f4f7a7e275b1dcb515f88bbdf929f5`, and `bc2002945c6d33866406476be295c40b294d64bc` add and connect an original Exo-Tech idle animation. It uses the existing Mars geometry's `antennaLeft`, `antennaRight`, and `core` bones. This is authored motion, not animation copied from the reference JAR.
- Commits `4c7b9637230a56ad5d5f669f9a80d6eb8df48649` and `c99abe6b5ff071e7e53a5a41c5cfbceb31d7eb9a` add localized Accessories-slot and effect-count tooltips to the four attribute accessory items. Their attribute values and slot behavior were not changed.
- Change notes: `docs/change-notes/2026-12-20-exotech-idle-animation.md` and `docs/change-notes/2026-12-20-accessory-tooltip-and-freshness.md`.
- The reference Auric Tesla animation file was inspected and contains only an empty looping idle entry. It has no bone channels, so it does not provide usable movement as-is. Auric Tesla's model is not yet integrated into this repository.
- CI runs triggered by the recent pushes were queued/in progress at the time of this update. Do not mark these changes build-passed until the relevant run completes successfully.
- Freshness policy: update this file and `KNOWN_ISSUES.md` when implementation or verification changes; add a dated change note for each meaningful code/asset/config/gameplay change; record exact commit and CI status; keep in-game and dedicated-server verification separate from compilation.


## RoACW accessory implementation — 2026-12-20

- Added 14 non-weapon accessory items based on the JAR's accessory identities: five Affinity Rings (Brimstone, Dragonfire, Earthen, Exo, Plague), Alchemical Decanter, Auric Codex, Earthen Paladin Oath, Eldritch Soul Artifact, Ethereal Talisman, Evasion Scarf, Nightmare Tome, Statis Curse, and Wings of Rebirth.
- Each is registered through the existing Accessories-backed `AttributeAccessoryItem` and receives original Ashen Remnants passive attribute modifiers. All are present in the creative tab.
- Added item model JSONs, localized names, and shaped crafting recipes. Item models currently use vanilla Minecraft item textures as temporary stand-ins; original artwork and wearable 3D renderers remain incomplete.
- The Auric Codex and Wings of Rebirth recipes require Exo Mechs Core. The boss drop that would provide the core is still not implemented.
- Weapon-associated Curios (Burst Sheath, Elemental Gauntlet, Elemental Quiver, High Ruler Shield) were not added in this slice.
- Change note: `docs/change-notes/2026-12-20-roacw-accessories.md`.
- Build, Accessories slot availability, equipped modifier behavior, crafting, and in-game visuals remain unverified pending CI and game testing.


## Armor audit checkpoint — 2026-12-21

- Added `docs/ARMOR_COMPLETION_AUDIT.md` after inspecting the current armor Java/resource tree and the source JAR's armor geometry inventory.
- Exo-Tech is currently the only planned set with a connected custom GeckoLib renderer and animation resource. Its equipped appearance, animation playback, alignment, and emissive output remain unverified in-game.
- Ashen Plate and Voidweave are not source-JAR armor sets and are excluded from the active lineup. The previous project tree did contain registrations and related assets; these have now been removed from the active runtime registry/resources.
- Auric Tesla, Demonshade, Catastrophe, and Cataclysm do not yet have complete playable armor-set implementations in the inspected project tree.
- Source JAR geometry inventory contains Arsenal T1, Auric Tesla, Distorted Envoy, Earthen Paladin, Fearmonger, Mars, and Plaguebringer resources. These source names are not assumed to map one-to-one to the planned Ashen Remnants sets.
- No armor gameplay or asset implementation was claimed complete in this audit. Next code task remains Exo-Tech equipped-rendering validation, followed by original Auric Tesla implementation once its project mapping is confirmed.


## Armor scope correction — 2026-12-21

- Direct inspection of the uploaded RoACW 1.2.4 JAR found no Ashen Plate or Voidweave armor resources. Neither name appears in its armor geometry or texture inventory.
- Repository code search also returned no matching AshenPlate or Voidweave identifiers. The earlier audit claim that both had four-piece registrations was incorrect and has been corrected.
- Removed Ashen Plate and Voidweave from the active lineup and deleted their four armor item registrations, two material registrations, item models, item textures, armor layer textures, and crafting recipes. They may only return if the owner explicitly requests new, non-JAR armor concepts.
- Updated `docs/ARMOR_COMPLETION_AUDIT.md`, `docs/ACTIVE_WORK_LIST.md`, and `docs/RESUME_WHILE_AWAY.md`. Accessories remain paused.


## Direct JAR recheck and armor scope correction — 2026-12-20

- Reopened the uploaded `roacw-1.2.4.jar` and searched archive paths for `ashen_plate`, `ashenplate`, `voidweave`, `void_weave`, and `ash_plate`: zero matches for each.
- Inspected the complete archive entry inventory (1,341 entries). The armor geometry resources include Arsenal T1, Auric Tesla, Distorted Envoy, Earthen Paladin, Fearmonger, Mars, and Plaguebringer. The armor texture inventory likewise contains no Ashen Plate or Voidweave resources.
- Ashen Plate and Voidweave are therefore removed from the active armor lineup. This corrects the earlier progress paragraph that described them as registered sets; that statement was unsupported and should not be used as current status.
- The active lineup is now Catastrophe, Cataclysm, Auric Tesla, Demonshade, and Exo-Tech. The master requirements in GitHub Issue #3 have been aligned.
- This is a scope/documentation correction only. No armor code or assets were deleted or newly implemented by this change. The JAR remains a reference only; its All Rights Reserved restriction still applies.


## Armor implementation checkpoint — 2026-12-21

- **Auric Tesla asset staging:** reused the existing independently authored Blockbench geometry and 128×128 texture already in GitHub. Added runtime copies at `src/main/resources/assets/ashenremnants/geo/armor/auric_tesla_armor.geo.json` and `src/main/resources/assets/ashenremnants/textures/armor/auric_tesla_armor.png`. Geometry, pivots, cube positions, and UVs were not changed. Commit: `582110a19a65f030202363e10062ced5ec7828fa`.
- Auric Tesla is **not yet a playable set**: item/material registration, GeckoLib renderer, recipes/progression, and in-game verification remain.
- **Ashen Plate/Voidweave removal:** removed item registrations, material registrations, item models, item textures, armor layer textures, and eight recipes. Commits: `a660ddac33d82a00f6161a3d8064162da8461050`, `9994df6bf1e41b09fb55405f4a30601df5f5ed6f`, and `f83cbc4d3204ef782a3ea46953e06d1a8f39f77a`.
- Demonshade was intentionally left untouched and deferred, per owner direction. No Demonshade assets were altered.
- No build or in-game test has yet been run for these changes. The asset stage and removals are implementation changes, not a claim of armor completion.


## Auric Tesla integration preflight — 2026-12-21

- Reopened the independent Auric Tesla geometry, the Exo-Tech GeckoLib item/renderer pattern, and the uploaded RoACW 1.2.4 JAR's Auric Tesla resources.
- Confirmed the staged geometry is a 13-bone draft with six top-level bones named `head`, `body`, `rightArm`, `leftArm`, `rightLeg`, and `leftLeg`. The existing Exo-Tech renderer uses `bipedHead`, `bipedBody`, `bipedRightArm`, `bipedLeftArm`, `bipedRightLeg`, and `bipedLeftLeg` roots. Directly connecting the current draft risks incorrect armor-slot binding; perform a deliberate compatibility pass first.
- Confirmed the source Auric Tesla animation's looping `idle` has no bone channels. It cannot provide visible motion.
- Confirmed source material reference values: protection boots 13, chestplate 18, leggings 16, helmet 13; durability multiplier 45; enchantment value 18; toughness 10; knockback resistance 0. These values are recorded as source facts, not copied implementation.
- Source crafting recipes depend on Cataclysm armor/items and a source-specific tech-armor tag; no recipe was added until equivalent project dependencies are confirmed.
- No code or asset files were modified in this preflight. No Gradle build, client startup, or in-game rendering test was performed.
- Change note: `docs/change-notes/2026-12-21-auric-tesla-integration-preflight.md`.
- Current CI run #205 for commit `3126ea2b775da8678d5997e3a13d073d2c5eeb54` was queued when checked. It does not verify the subsequent documentation commits.


## Auric Tesla runtime integration — 2026-12-21

- Added a GeckoLib-compatible runtime geometry adaptation from the existing independent Blockbench model. All 19 cubes and their pivots/UVs remain unchanged; six body roots now use GeckoLib's `biped*` convention with `armor*` child bones. Commit: `30391d87bd2307dcaef3c468850d5485cd838c63`.
- Added `AuricTeslaArmorItem`, `AuricTeslaArmorRenderer`, an empty animation resource, and the Auric Tesla armor material. Commits: `ff34b8592e6ab27d377c201968c48555784d7c0c`, `96cef3d348c4824df4b9a84ceab5434812c23b7d`, `d515e77d4ab7d315e4f45ad9094f5ab8b33e8a34`, `349ff092365e520c68b439fc008a38b40967e511`.
- Registered helmet, chestplate, leggings, and boots; added creative-tab entries, item models, and localization. Commits: `fbb92396b2b0f95b2be8dc91d1e68d5472b8ceff`, `3bbd782b0c836ff454adca1159469701089afe42`, `0754f4333bc955486e777f56c88b4e14df0cd6a2`, `9a2924da98daa8c78cf1a286fb49650e3c0019da`, `0b142f3caaa1de6e0587dff295af3aa2f8090888`, `fadea522f5732a39487583851d8688770fd8b2f7`.
- Reference-confirmed protection values: helmet 13, chestplate 18, leggings 16, boots 13; enchantment 18; toughness 10; zero knockback resistance. Durability multiplier 45. Repair ingredient remains empty pending an approved progression material.
- No survival recipes/progression were added because source recipes depend on Cataclysm items/tags not confirmed in the project. No visible animation or glow layer was invented.
- JSON hierarchy/parent validation passed (19 bones, 19 cubes). CI run #223 was queued at the last check; no build, client, dedicated-server, or in-game render pass is claimed.
- Change note: `docs/change-notes/2026-12-21-auric-tesla-runtime-integration.md`.


## Auric Tesla visual quality recheck — 2026-12-21

- Inspected the actual staged 128×128 PNG rather than relying only on its filename/README. It is currently a simple flat-color swatch atlas with geometric motifs, not finished detailed armor texturing. The 13-bone/19-cube model is likewise a compact draft.
- The renderer and four armor registrations are implemented, but the set does not yet meet the detailed Minecraft-style final-art goal. A dedicated model/texture detail pass and approved visual reference are still needed.


- Replaced the Auric Tesla inventory model's unsuitable full texture-atlas swatch with temporary vanilla golden-armor icons for the four slots. This is explicitly a placeholder until original piece icons are authored; it does not change the equipped 3D renderer or texture.


## CI failure and compile cleanup — 2026-12-21

- GitHub Actions run #272 failed in `:compileJava` with 16 unresolved-symbol errors. The resource validation step passed. Errors were stale Ashen Plate/Voidweave references in `GearAttributeHandler`, plus missing `ASH_INGOT` references in `ModTiers` and the creative-tab icon.
- Removed the obsolete armor attribute/set-bonus references; changed the Ashen tier repair ingredient to vanilla iron ingots; changed the creative-tab icon to the registered Exo Alloy Ingot.
- Fix commits: `51846cc58dc33a33b273403becb88dbfe059a912`, `fcca4dfe72e696eeae2c76ede6997090cf7df3c4`, `340291ebeb560e628f88acf9d53ad0097eec6d77`; documentation commit: `625f0f4c3ae06a1dcce649c33ec7ba9912bd9646`.
- CI runs #273 and #274 were queued after the first two fixes when last checked. No successful build is claimed yet. See `docs/change-notes/2026-12-21-ci-compile-reference-cleanup.md`.

- **2026-12-21 follow-up:** CI run #279 exposed one remaining syntax error in `GearAttributeHandler.java`: the Exo-Tech chain began with `else if` after its preceding branches had been removed. Changed it to `if` in commit `776f3e841c4ca061934b915c99cabb51219f9d83`; added `docs/change-notes/2026-12-21-ci-conditional-fix.md`. The follow-up workflow has not yet been verified successful.

## Armor pride and visual quality target — 2026-12-21

- Owner direction: make Auric Tesla and Exo-Tech detailed, polished, and reference-faithful—something the owner can be proud of, with the same level of care expected for the Exo-Tech reference. Do not stop at renderer registration, flat draft textures, or vanilla inventory placeholders.
- Auric Tesla must build on the existing GitHub Blockbench geometry/texture and replace all four temporary golden-armor inventory sprites with individually identifiable item art. Exo-Tech must be checked against its intended detailed reference and corrected where model, texture, slot alignment, icons, emissive treatment, or animation presentation fall short.
- Inspect each piece (helmet, chestplate, leggings, boots) both in inventory and equipped; review front/side/back silhouettes and the full set together. Build success alone is not visual verification.
- The reference JAR declares All Rights Reserved: use it to identify/understand source art, but do not redistribute its protected PNGs without authorization; create original matching item art if permission is not established.
- Detailed acceptance criteria: `docs/change-notes/2026-12-21-armor-pride-quality-target.md`.


## Auric Tesla Geo/texture refinement — 2026-12-20

The existing owner-provided Geo model now has layered helmet, cuirass, shoulder, arm, knee, shin, and boot details. Its flat 128×128 swatch atlas was replaced with original gold/brass and cyan-enamel pixel art. Blockbench source and runtime copies were both updated. Build and in-game rendering remain unverified. See `docs/change-notes/2026-12-20-auric-tesla-geo-texture-refinement.md`.


## User reference and JAR rules — 2026-12-20

The user supplied a Minecraft armor-display screenshot. The red-circled central gold/brass set is the primary visual target for the current armor correction. Follow the detailed rules in `docs/reference-notes/2026-12-20-jar-rule-and-armor-reference-direction.md`. Exo-Tech 3D model is explicitly off-limits; only its four inventory icons (helmet, chestplate, leggings, boots) may be changed. Armor correction is first priority, those four icons second, spells afterward. The prior generic Auric Tesla pass was not accepted; inspect current main before any rollback because no rollback commit was created.


## Auric Tesla fit correction — 2026-12-21

Aligned the leg plate origins with their respective leg pivots and shortened the oversized crest in both source and runtime Geo. This is a partial correction, not a completed reference match. Texture, visor, chest and arm detail work remains; build and in-game rendering are unverified. Exo-Tech 3D assets were not changed. See `docs/change-notes/2026-12-21-auric-tesla-fit-correction.md`.

## Inventory icon repair — 2026-12-21

Completed an icon-only pass for the red-marked non-weapon inventory items: five affinity rings, Alchemical Decanter, Auric Codex, Earthen Paladin Oath, Eldritch Soul Artifact, Ethereal Talisman, Evasion Scarf, Nightmare Tome, Statis Curse, Wings of Rebirth, Auric Tesla armor inventory pieces, Exo Mechs Core, Exo Circuit, and Exo Alloy Ingot. These are original 16x16 redraws informed by the uploaded RoACW JAR; the JAR's protected sprite files are not distributed as project textures. The user-supplied Exo Prism image, Dubious Plating image and Mysterious Circuitry image remain as references/assets. The single `exo_plating` registry item displays as Dubious Plating; the Create pressing recipe still consumes `exo_alloy_ingot` and outputs `exo_plating`. Exo-Tech wearable Geo, texture, renderer and animation were not changed. Build and in-game icon review are pending.

## Follow-up Exo inventory reference fixes — 2026-12-21

Restored all four Auric Tesla inventory icons to the prior known-good sprites from commit `a51daf95cc1b41be5b8d6bb447d9637e3137903e`. Replaced the Exo Circuit icon with the user's supplied Mysterious Circuitry image and Exo Mechs Core icon with the user's Exo Prism image. No recipes, registry IDs, or wearable armor assets changed. Build and client-side rendering verification pending.

## JAR accessory icon reference pass — 2026-12-21

Added original 16x16 inventory icon redraws and generated-item models for the four JAR-verified Curios `elemental_gauntlet`, `elemental_quiver`, `burst_sheath`, and `high_ruler_shield`. The JAR registry, GUI sprites, textures and models were inspected for fidelity; protected JAR sprite files were not copied. These are visual assets only and are not registered as obtainable items or given gameplay behavior. Build and in-game rendering validation pending.

## Original RoACW accessory inventory sprites — 2026-12-21

Corrected the four accessory item models to reference the exact GUI icon textures supplied by the installed RoACW mod (`roacw:item/elemental_gauntlet_gui`, `elemental_quiver_gui`, `burst_sheath_gui`, `high_ruler_shield_gui`). Confirmed all four files exist in `roacw-1.2.4.jar`. Removed the previous local redraw PNGs; no JAR art is copied into this repository. RoACW must be installed at runtime. Build/client validation pending.

## Remaining JAR-matched inventory sprites — 2026-12-21

Extended the original-RoACW-sprite pass to all remaining exact matches: five affinity rings; Alchemical Decanter; Auric Codex; all four Auric Tesla armor inventory icons; Earthen Paladin Oath; Eldritch Soul Artifact; Ethereal Talisman; Evasion Scarf; Nightmare Tome; Statis Curse; Wings of Rebirth; Exo Circuit (Mysterious Circuitry); and Exo Plating (Dubious Plating). Their item models now point to the actual `roacw:` texture assets and superseded local PNGs were removed. Four earlier accessories remain linked. Custom items with no verified one-to-one JAR equivalent were left alone; Exo Mechs Core keeps the supplied Exo Prism sprite. No wearable Exo-Tech model/texture was changed. Build and client rendering validation pending.

## Build validator and runtime caveat — 2026-12-21

Updated `scripts/validate_resources.py` to recognize `roacw:` as an external texture namespace instead of incorrectly treating it as a missing local PNG. This is only a namespace validation allowance, not proof of runtime resolution. The supplied JAR identifies as Forge 1.20.1; this project targets NeoForge 1.21.1, so the direct texture references remain unverified/incompatible until a compatible asset provider is confirmed. See `KNOWN_ISSUES.md` and `docs/RESUME_WHILE_AWAY.md`.


## Plating and circuitry icon repair — 2026-12-21

- Added local 16×16 original pixel-art textures for Dubious Plating and Mysterious Circuitry, using the official Calamity Wiki item pages as naming/theme references.
- Changed exo_plating and exo_circuit item models from unavailable roacw: namespace textures to local ashenremnants: textures.
- Preserved existing item registry IDs, recipe connections, and the one-plating-item rule. Exo-Tech wearable assets were not touched.
- Build and in-game inventory rendering remain unverified; check the next Actions run and inspect the client inventory.


## Inventory icon resource repair — 2026-12-21

- Used the icon set shown in the user's uploaded contact sheet. The corresponding PNGs already existed at the repository root; copied their Git blobs into `assets/ashenremnants/textures/item/` so Gradle packages them as mod resources.
- Updated 20 item models to use local `ashenremnants:item/` textures: five affinity rings, Alchemical Decanter, Auric Codex, Burst Sheath, Dubious Plating, Earthen Paladin Oath, Eldritch Soul Artifact, Elemental Gauntlet, Elemental Quiver, Ethereal Talisman, Evasion Scarf, High Ruler Shield, Mysterious Circuitry, Nightmare Tome, Statis Curse, and Wings of Rebirth.
- Armor icons and all four Auric Tesla armor icons/models were left unchanged. Exo-Tech wearable assets were untouched. Exo Mechs Core remains on the Exo Prism sprite.
- Existing item IDs and recipes were not changed. Build and client rendering still require verification.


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


## Arsenal T1 registration foundation — 2026-12-21

- Registered four Arsenal T1 armor pieces with source-confirmed defense values, durability multiplier, enchantment override, and non-damageable behavior. Added item models and localization; current visuals are temporary vanilla iron placeholders.
- Original 3D geometry, texture/glow art, icons, source passive attributes, recipes/progression, and in-game validation remain outstanding. See `docs/change-notes/2026-12-21-arsenal-t1-registration.md`.


## Direct JAR audit checkpoint — 2026-12-23

- Directly enumerated the supplied RoACW 1.2.4 JAR: 1,341 entries, 443 class files, 379 JSON, 230 PNG, 40 OGG, 36 mcmeta, and 5 other files.
- Parsed all 443 class-file structures successfully; indexed 3,496 methods and 1,902 fields. Archive inventory/class structure indexing is complete; method-by-method behavioral decompilation and whole-mod comparison remain in progress.
- Confirmed JAR metadata: Forge 1.20.1 and All Rights Reserved; Ashen Remnants target remains NeoForge 1.21.1.
- Current source comparison found Auric dash healing still grants fixed 16 health per successful hit instead of reference 10 health + 20% actual damage. Vanilla Arrow darts remain an approximation.
- Plaguebringer still uses vanilla Bee stand-ins; Arsenal T1's precise self-shock effect remains unidentified; Exo-Tech cannon/flight behavior requires in-game verification.
- Updated `docs/REFERENCE_JAR_WORK_LIST.md`, `docs/DEVELOPMENT_MILESTONES.md`, `docs/ACTIVE_WORK_LIST.md`, `docs/ARMOR_COMPLETION_AUDIT.md`, and `docs/RESUME_WHILE_AWAY.md`.
- No code behavior was changed and no in-game, dedicated-server, or multiplayer verification is claimed.


## Auric Tesla Dash healing correction — 2026-12-23

- Corrected `ArmorAbilityHandler.auricDash`: successful hits now heal 10 health plus 20% of measured damage removed from target health and absorption, replacing the fixed 16-health award.
- Knockback now applies only after a successful hit. Existing dash speed, damage request, cooldown, eight-dart count, and server-authoritative activation were preserved.
- Commit: `e8c57b777eb6556c049767b0909cc4115e8b5a0c`.
- Build/CI and in-game validation have not yet been confirmed. Vanilla Arrow darts remain an approximation; custom homing dart is next.
- Change note: `docs/change-notes/2026-12-23-auric-dash-healing-fix.md`.


## Verified development checkpoint — 2026-12-24

- Current source baseline inspected: `148b873d3007c289fc8d80d37a1999f2d1e3c26e` (before this documentation-only checkpoint).
- **Auric Tesla — PARTIAL:** the current `ArmorAbilityHandler.auricDash` source measures health plus absorption removed and awards 10 health + 20% of that amount after a successful hit. The older fixed-16-health mismatch recorded in the 2026-12-23 audit entry is historical and was corrected by commit `e8c57b777eb6556c049767b0909cc4115e8b5a0c`.
- **Auric God Killer Darts — APPROXIMATION:** eight vanilla Arrow entities are still spawned. The custom dart entity, homing/retargeting, proximity-hit behavior, reference lifetime, God Slayer Inferno, and dedicated visual treatment remain incomplete. Do not mark the dart implementation complete.
- **Reference audit — PARTIAL:** the archive inventory and class-structure parse are recorded, but this session did not perform a new method-by-method JAR audit. Existing source findings remain evidence from earlier inspection, not a newly completed audit.
- **Current CI evidence:** workflow run [51458243656](https://github.com/macclark656-create/space/actions/runs/51458243656) completed successfully for source commit `148b873d3007c289fc8d80d37a1999f2d1e3c26e`. Java 21 setup, dependency fetch, resource generation, resource validation, Gradle build, JAR packaging, reference extraction, and JAR audit steps passed. This does not establish in-game, dedicated-server, or multiplayer correctness.
- **Work performed in this checkpoint:** refreshed the README's stale CI reference. No gameplay source code was changed in this checkpoint.


## Auric God Killer Dart development — 2026-12-24

- **Reference status:** existing notes support eight darts, 24-block initial target search, 8 damage, 1.4 launch speed, 6-tick homing delay, 200-tick maximum lifetime, and 600-tick dash cooldown. The 14-degree turn cap is carried forward from the supplied task notes and was not independently re-extracted in this session. God Slayer Inferno and proximity-hit behavior remain UNVERIFIED.
- **Code changes:** added `GodKillerDartEntity`, `ModGodKillerDarts`, and client renderer registration. Registered the entity in the main mod constructor. Replaced the eight vanilla Arrow spawns in `ArmorAbilityHandler` with eight custom darts, including the no-target case.
- **Safety/correctness behavior:** server performs steering and hit damage; stale, dead, non-monster, or unavailable target references are cleared; owner/allied targets are rejected; darts expire after 200 ticks. Vanilla entity tracking synchronizes movement.
- **Visual status:** APPROXIMATION. The renderer still uses the vanilla arrow model; original dart geometry/texture remains unfinished.
- **Effect status:** God Slayer Inferno and proximity-hit behavior are UNVERIFIED and were not invented.
- **Preserved:** Auric dash speed, 600-tick cooldown, forward hit area, 30-damage dash hit, knockback, and corrected 10 + 20% measured-damage healing.
- **Validation:** no local Gradle build or in-game test was possible in this environment. GitHub Actions must validate the pushed source. Dedicated-server and multiplayer runtime behavior remain UNVERIFIED.
- **Reference audit:** remains PARTIAL; no claim of a complete method-by-method JAR audit.


## Auric dart CI compile correction — 2026-12-24

- GitHub Actions run #750 (51622842316) checked source commit c9e93fd6f2163a3903a642ce9e31c0bb78fda410. Resource validation passed; compileJava failed because ArrowRenderer is abstract and cannot be used as a constructor reference.
- The failure was confirmed from the uploaded gradle-diagnostics artifact. Replaced the direct registration with a concrete ArrowRenderer<GodKillerDartEntity> subclass that supplies the vanilla arrow texture. This remains a visual APPROXIMATION, not original dart art.
- Corrected the lifetime boundary from 199 to 200 ticks so the entity receives its full configured maximum lifetime.
- Follow-up build after the renderer correction is pending. Do not treat the custom dart source as build-verified until that run completes successfully.


## Original God Killer Dart visuals — 2026-12-24

- Replaced the interim vanilla arrow renderer with an original client model and renderer. Added shaft, pointed head, and crossed fins, with the model layer registered client-side.
- Added a new independently authored 32×16 gold/brass/cyan texture under src/main/resources/assets/ashenremnants/textures/entity/projectile/god_killer_dart.png. Did not reuse the root-level reference-shaped dart assets.
- CI run #754 passed on 867f36cc74a336dfa7a12b77d152db6207ac6e93 (resource validation, Java compilation, JAR packaging, asset inventory and JAR audit all passed). This run predates the original model and texture.
- CI runs #755, #756 and #757 were started for the model, renderer and texture commits respectively; their final results are pending. No local Gradle or in-game test was performed.
- Auric armor source review: four separate inventory item models/textures exist; GeoArmorRenderer binds runtime geometry, armor texture and an auto-glow layer. The full-set Dash checks all four armor slots. Revive currently checks chestplate only, restores 10 health, grants 300 ticks of Auric Charge, and sets a 6,300-tick (5m 15s) revive lockout. These source facts are not runtime verified.
- Remaining Auric work: verify revive/cooldown against the reference, test actual armor fit/glow and all four inventory icons in-game, verify recipes/progression, and finish the dart effect/proximity/retarget evidence audit. Full JAR method audit remains PARTIAL.


## God Killer Dart model compile correction — 2026-12-24

- CI #755 and #757 failed at compileJava because GodKillerDartModel implemented the older eight-argument renderToBuffer signature. The exact error was Model.renderToBuffer(PoseStack, VertexConsumer, int, int, int).
- Corrected the model override and ModelPart render call to the Minecraft 1.21.1 packed-color signature. Commit: 952baea9da45018b54fc136db7764006f15aa22c.
- Follow-up CI #761 was queued at the time of this record. Do not mark the original renderer build-verified until it passes.


## God Killer Dart renderer invocation correction — 2026-12-24

- CI #761 confirmed the model class signature fix but found the renderer call still used the old eight-argument renderToBuffer overload. Corrected it to the Minecraft 1.21.1 five-argument form and passed packed white color 0xFFFFFFFF. Commit ecbd94eecc6b86d23b7496429d5eea5fedd77ffa.
- CI #765 is queued for the corrected renderer. Build status remains UNVERIFIED until it passes.


## Auric Tesla craftability audit — 2026-12-24

- Confirmed four Auric Tesla armor items are registered and each has a separate inventory model and texture. The armor item class uses the Auric Tesla material and durability multiplier 45; the renderer binds the runtime geometry, armor texture, idle animation, and automatic glow layer.
- Repository resource-tree check found only auric_codex.json under the Auric recipe name search. Dedicated Auric Tesla armor crafting recipes were not found in src/main/resources/data/ashenremnants/recipe; mark armor recipes MISSING pending source recipe evidence and progression mapping. Do not invent recipe ingredients.
- Corrected the revive lockout arithmetic in this log: 20 × (15 + 60 × 5) = 6,300 ticks = 315 seconds = 5 minutes 15 seconds.


## God Killer Dart retargeting and proximity behavior — 2026-12-24

- Existing reference audit records 1.2-block proximity-hit radius, 100-tick no-target lifetime, retarget search growth from 10 to 40 blocks at 6 blocks/second, and reacquisition every 5 ticks. These previously documented values were used; no new constants were invented.
- Implemented server-side proximity hit checks, one-hit discard behavior, bounded reacquisition radius growth, five-tick reacquisition cadence, and 100-tick expiry when no target is acquired. A dart that had a target and loses it can reacquire within the growing 10–40 block radius.
- God Slayer Inferno duration is documented as 100 ticks, but exact effect application/behavior is not described sufficiently in the current audit. It remains UNVERIFIED and is not fabricated.
- The original dart model, renderer, and texture passed CI #765 (commit ecbd94eecc6b86d23b7496429d5eea5fedd77ffa). The retarget/proximity changes are on commit a894edaac2c64d5b229597f1fa220fba6cedaf21; CI #772 is queued.
- No in-game, multiplayer, or dedicated-server runtime test has been performed.


## God Killer Dart target predicate compile fix — 2026-12-24

- CI #772 failed compileJava because the target predicate compared Monster directly with GodKillerDartEntity, which Java correctly rejects as incomparable types.
- Removed that impossible comparison while retaining owner exclusion, liveness, removed-state, same-level, and alliance checks. Fix commit f0b92cd812026696ac29f441c56eabd46a746632. Follow-up CI is pending.


## Auric Tesla continuation — 2026-12-24

- Rechecked live main, Issue #3, the current entity/ability/effect/item/renderer/registration sources, armor geometry, texture/model resource tree, recipe tree, and latest CI.
- CI #783 passed on 841ef70e970e04950cac9a35095580af18b835cf: compileJava, jar, build, and workflow resource validation succeeded. test reported NO-SOURCE. This is build/package verification only.
- Refined God Killer Dart targeting: initial 24-block acquisition and reacquisition now apply squared-distance filters, so the declared radii are not merely AABB extents.
- Added original server-sent electric/End Rod impact particles for successful entity hits and block impacts; existing electric-spark trail remains.
- The two latest code commits are cb6c04f902e06fe93f5c817da266b3f4ac90a960 (reacquisition radius and impact visuals) and 9b7fc5e2086abb40a962027432e457d061a21678 (true 24-block initial acquisition distance). A further proximity-distance refinement is 91c8c5d1f55c0d8de53c6b1baae0e39ebdcde6ac. CI #784, #785, and #786 all passed for these changes; #786 completed resource validation, compileJava, JAR packaging, and build. Gradle test is NO-SOURCE.
- Existing reference audit records God Slayer Inferno duration as 100 ticks, but not its trigger/effect/stacking/visual mechanics. It remains UNVERIFIED and is not guessed.
- Auric runtime armor geometry is 41 bones / 74 cubes at 256×256; the older Blockbench draft is 13 bones / 19 cubes at 128×128. Four separate item models/textures, runtime texture, glow mask, renderer, and idle animation resource exist. In-game fit, emissive output, and animation playback remain UNVERIFIED.
- Armor material currently uses reference stats (13/18/16/13 protection, enchantability 18, durability multiplier 45, toughness 10, zero knockback resistance) and Ingredient.EMPTY for repair. No dedicated Auric armor recipes exist in the current recipe tree; do not invent recipe ingredients/progression.
- Revive and Dash source values remain documented in docs/REFERENCE_ARMOR_AUDIT.md. No in-game, dedicated-server, or multiplayer test has been run.

- Additional visual audit: runtime Auric geo contains 41 bones and 74 cubes at 256×256; the older Blockbench draft is 13 bones / 19 cubes at 128×128. Four separate pixel-art inventory icons are present. The 256×256 armor texture and cyan glow mask are present; renderer adds AutoGlowingGeoLayer. The looping idle animation contains small mask and pauldron detail rotations. The current runtime geo includes a cape bone and no capeless selection is wired. In-game appearance remains UNVERIFIED.


## Auric revive cooldown hardening — 2026-12-24
- Replaced reliance on only an absolute world-time deadline with a persistent 6,300-player-tick remaining counter. It decrements while the player is ticking, so offline time does not consume the cooldown. Kept the old deadline as a compatibility fallback.
- Added PlayerEvent.Clone copying for Auric revive, Auric Dash, Earthen, and Plaguebringer cooldown data; active Plague flight is not copied to the replacement player.
- A temporary no-icon Auric Exhaustion effect stub was removed rather than shipping a speculative status effect. Existing reference notes confirm the 6,000-tick duration after 300 ticks of Auric Charge, but not enough mechanics/icon details to implement it faithfully. The cooldown timing is represented by the persistent counter.
- CI #812 passed for the counter implementation and effect-stub removal. CI #813 passed for PlayerEvent.Clone on 7f2a22d700ea420cb4b68eb4eaea96774fa5769c; resource validation, compileJava, and JAR packaging passed. Gradle test is NO-SOURCE.



## Auric Tesla source review and CI checkpoint — 2026-12-24

- Live `main` HEAD: `54977757a04872f020a1c59458d1e9a9838882d4`. CI #826 (run ID `51626899925`) completed successfully; resource validation, Java 21 build setup, Gradle JAR build, and workflow audit/upload steps passed.
- Reviewed current `GodKillerDartEntity`, `ArmorAbilityHandler`, `GodKillerDartModel`, `GodKillerDartClient`, and `ModGodKillerDarts` source. Eight custom darts spawn per Dash; initial target acquisition uses alive visible non-allied Monsters within 24 blocks; homing begins after six ticks; server-side UUID resolution, retargeting, 1.2-block proximity collision, 8.0 damage, and 200-tick maximum life are present. Client renderer registration is Dist.CLIENT-only; vanilla entity tracking is configured at one-tick updates. No in-game or dedicated-server verification is claimed.
- God Slayer Inferno remains UNVERIFIED. Only its 100-tick duration is supported in the current reference notes. This pass did not perform a fresh authorized method-level JAR inspection; trigger, direct/proximity application, effect payload, damage/attributes, stacking/refresh, and client visuals remain unknown. It is not implemented.
- Revive source: chestplate-only, restores 10 health, grants 300 ticks of Auric Charge, and starts a persistent 6,300-player-tick lockout. The remaining counter pauses offline and is copied by PlayerEvent.Clone. A separate five-minute Exhaustion status effect and icon are not implemented; only total lockout timing is represented.
- Armor presentation source/assets exist: 41-bone/74-cube runtime geometry, 256x256 armor texture, four inventory icons, glow mask, renderer, idle animation. Fit, glow output, animation playback, and cape presentation remain in-game UNVERIFIED. No explicit capeless requirement was found in Issue #3.
- Four Auric armor piece recipes remain MISSING; only `auric_codex.json` is found by the Auric recipe audit. Repair ingredient remains `Ingredient.EMPTY`. No unverified ingredients or progression IDs were added.
- No gameplay source code changed in this checkpoint. Automated test source is absent / prior Gradle test task reported NO-SOURCE.


## Asset-path clarification — 2026-12-24

- A capeless Auric geometry file exists at the repository-root path `geo/item/armor/auric_tesla_armor_capeless.geo.json` and parses as 40 bones / 73 cubes. It is not in the active `src/main/resources/assets/ashenremnants/geo/armor/` runtime resource path. The active renderer selects `auric_tesla_armor_runtime.geo.json` (41 bones / 74 cubes), which includes the `cape` and `nutCape` bones. No runtime capeless switch is wired. Issue #3 does not expressly require capeless presentation; do not copy the root-level geometry into runtime resources or add a switch without confirming the intended use/authorization.
- A root-level `mob_effect/auric_exhaustion.png` file also exists, but it is not under the active Ashen Remnants resource namespace. `ModEffects` has no Auric Exhaustion registration or effect class. This does not establish that the icon is an authorized Ashen Remnants asset or that the missing effect's mechanics are known. Do not wire it in speculatively.
- No `src/test` or test directory exists in the current repository tree; the relevant workflow does not provide focused automated behavior coverage for revive persistence.


## Auric Tesla source verification checkpoint — 2026-12-24

- Confirmed `main` HEAD before this checkpoint: `e9d5253a0f8e53c9568daa9580aa4c80fe635f6d`.
- Re-reviewed dart source, entity registration, client renderer boundary, Auric item/renderer wiring, effect registry, Auric Charge implementation, build workflow, and master Issue #3.
- Dart target-class discrepancy is documented: Monster-only acquisition versus LivingEntity proximity/collision hits. Owner/alliance exclusions are present. No behavior change was made because exact reference parity was not available.
- God Slayer Inferno remains **UNVERIFIED** beyond the 100-tick duration. No authorized method-level reference evidence was available in this pass.
- Auric Exhaustion remains **UNVERIFIED/BLOCKED**: no effect registration/class; root-level icon is not an active mod resource and its authorization is unknown.
- Master Issue #3 does not require a capeless Auric model. Active renderer continues to use the cape geometry; visual fit/glow/animation/cape behavior remain in-game **UNVERIFIED**.
- Four Auric recipes and repair material remain **MISSING** pending verified ingredients and progression.
- No `src/test` directory was found. No gameplay source changes or automated tests were made.
- Documentation-only changes do not constitute gameplay completion. CI run/result is recorded separately after it is observed.


## Auric Tesla investigation update — 2026-12-24

- CI #844: GitHub Actions run 51628051069 on commit d4d47d810d5b2b1ddb07eb9f75b7d8660d701b74 completed with SUCCESS. Resource validation and Gradle JAR build passed, and all later workflow audit/export/upload steps completed. This is build evidence only.
- Registered Auric content: four Auric Tesla armor items and Auric Codex. No Auric ingot, ore, raw Auric material, or Auric boss-drop item was found in ModItems.
- Recipes: only Auric Codex recipe exists. Four armor-piece recipes remain MISSING.
- Repair: ModArmorMaterials.AURIC_TESLA uses Ingredient.EMPTY; repair ingredient remains MISSING.
- Why no recipe was added: exact reference recipe dependencies were not verified through an authorized inspection method. Exo materials/core were not repurposed as guesses.
- Visuals: active renderer wiring is confirmed in source, but fit, glow, animation, and cape behavior remain UNVERIFIED in a running client.
- Next blocker: obtain authorized, inspectable reference recipe evidence or explicit owner-approved Auric material/progression definitions before implementing recipes/repair. Auric remains unfinished; do not begin Earthen Paladin.



## Auric Tesla checkpoint — 2026-12-24 (CI #844)

- CI #844 (Actions run ID `51628051069`) completed **success** on commit `d4d47d810d5b2b1ddb07eb9f75b7d8660d701b74`; resource validation and JAR build passed, with no failed job steps reported.
- Auric crafting remains blocked: four armor-piece recipes are absent; only the Auric Codex recipe exists. No Auric ingot/raw-material registration or loot-table drop was found in the inspected tree. Repair material remains `Ingredient.EMPTY`. No ingredients were guessed.
- Active runtime model remains 41 bones / 74 cubes with cape bone. Renderer source connects active texture, idle animation, and auto-glow layer. In-game fit/glow/animation/cape behavior remain UNVERIFIED.
- God Slayer Inferno (beyond 100-tick duration), dart target predicate parity, and separate Auric Exhaustion remain UNVERIFIED. No unsupported behavior was added.
- No gameplay source changed and no runtime test was performed in this checkpoint. Accessories remain paused; Earthen Paladin work remains paused until Auric Tesla is complete.



## Auric Tesla follow-up — 2026-12-24 (CI #856)

- CI #856 (run ID `51628496196`) completed **success** on `030e6bd842c96289c07a1bd1116d969bf0a831d8`; build job passed and no failed steps were reported.
- Full registry recheck: four Auric armor pieces and Auric Codex are registered. Root-level Auric material/ore PNGs are staging assets, not registered items or blocks. No Auric boss drop/loot table found. Auric Codex recipe is not armor recipe evidence.
- Four armor recipes remain BLOCKED. Repair ingredient remains empty. Exact dependencies and approved project material IDs are missing.
- Active armor geometry remains 41 bones / 74 cubes, 256×256, cape bone present. Renderer points to geometry, texture, idle animation, and glow layer; animation bone references are valid. In-game appearance remains UNVERIFIED.
- Inferno details, dart entity-class parity, and Auric Exhaustion remain UNVERIFIED. No speculative gameplay changes.
- No gameplay source changed and no runtime tests were run. Accessories and Earthen Paladin remain paused.


## Auric Tesla follow-up — 2026-12-24

- Exact four-piece reference armor recipe patterns and ingredients were recovered from the supplied JAR. They depend on Charged Auric Ingots, Cataclysm Ignitium/Cursium armor and Witherite Ingots, and TravelOptics mechanized exoskeleton tag entries.
- Reference Auric repair ingredient is Cataclysm Ignitium Ingot.
- Project integration remains BLOCKED: Auric material/ore/block/essence items are not registered, Cataclysm and TravelOptics are not declared project dependencies, and no owner-approved item mapping exists. No guessed recipes or dependencies added. Auric repair remains empty.
- Auric Exhaustion is now registered and applied for 6,000 ticks when Auric Charge expires or is removed. Its cure set is empty. Existing 6,300-player-tick revive cooldown persistence remains intact.
- CI #864–#870 failed because the old `getCurativeItems()` override does not exist in NeoForge 1.21.1. Replaced with `fillEffectCures` in commit `6942720eab5fea6b6abe93d5f6ccdda732368a23`. Runs #871–#876 were still in progress at the last check.
- Active model source remains 41 bones / 74 cubes / 256×256 with cape; animation target references and renderer wiring are structurally present. In-game fit, glow, animation, and cape remain UNVERIFIED.
- No combat-related changes from this checkpoint remain. No client/server runtime tests were performed.


## CI closeout — 2026-12-24

- Runs #864–#870 failed on the obsolete NeoForge effect-cure override. The compiler reported that the method did not override a method from its supertype.
- Commit `6942720eab5fea6b6abe93d5f6ccdda732368a23` replaced it with the NeoForge 1.21.1 `fillEffectCures` extension.
- Run #871 (ID `51629726573`): **success**.
- Run #872 (ID `51629849107`): **failure** during the intermediate sequential revert state.
- Runs #873 (ID `51629856020`), #874 (ID `51629863229`), #875 (ID `51629868664`), and #876 (ID `51629874651`): **success**.
- Run #876 built commit `379c50730c8c0bf6b892db4409fba3aeeebf95e0`. Java 21 setup, dependency fetch, resource/model validation, Gradle JAR build, JAR upload, and audit/upload steps all passed.
- Runs #877–#882 are documentation-commit workflows and were still in progress at this closeout. The latest known run is #882 (ID `51630050562`) for commit `2b04cb6a5a804039924d78fc76432b14a3cae429`.
- No Minecraft client, dedicated-server, or multiplayer runtime test was performed. The successful CI build is not runtime verification.


## Auric Tesla CI and approval checkpoint — 2026-12-24

### CI runs #877–#888

All twelve requested GitHub Actions runs completed successfully. Each run had one `build` job. Java 21 setup, Gradle 8.10.2 setup, dependency fetch, resource/model validation, Gradle JAR build, JAR upload, reference/content audit and upload steps all completed successfully. Failure-only diagnostic upload was skipped because no build failure occurred. No failure logs exist for these runs.

Run number | Run ID | Built commit | Result
---|---:|---|---
#877 | 51630001137 | 15d82cabf27036cf11d7c37f9abb6ee73cc88b1
#878 | 51630012248 | 9911deecbe3f96af2739b990ed1cc7865e7b72bb
#879 | 51630020934 | 306fd637dfcc22f4ed9a56d6dc0aa8343c05b131
#880 | 51630031797 | 58e298362a1d30881d1b8fab3980f52ed05cdd48
#881 | 51630039527 | 044e695ea5c306f35f8f83aeceebcba586d32cf5
#882 | 51630050562 | 2b04cb6a5a804039924d78fc76432b14a3cae429
#883 | 51630184512 | 10a09cb0d17aa17340b0c623105955976e0c9290
#884 | 51630192623 | b8e643ca11afbc2afb60045c6aca364956d51eb1
#885 | 51630202191 | 5b96330ca33b203d4ec6375aa14fc3eff2d0b339
#886 | 51630211681 | acc57e8d613263b7a9bada41c9cc3366f22dad18
#887 | 51630219143 | a486a6f94c73820879e164ba54526d1795fb929a
#888 | 51630227399 | 5c211e2d92c3237053841a6df2e710040021bf28

These results establish CI compilation, resource validation, packaging, and workflow artifact/audit completion only. They do not establish Minecraft client, dedicated-server, or multiplayer runtime behavior.

### Dependency approval and recipe integration

- Master Issue #3 does not approve adding Cataclysm or TravelOptics as project dependencies. Its current dependency list/compatibility statements cover NeoForge, Minecraft, GeckoLib, Iron's Spells, Accessories, and Create; it does not grant permission for these two additional mods.
- Current `deps.tsv`, `build.gradle`, and `neoforge.mods.toml` do not declare Cataclysm or TravelOptics. No target-version artifact/version for either is pinned by this project. Minecraft 1.21.1 / NeoForge 21.1.266 compatibility is therefore **UNVERIFIED**, not assumed.
- Reference identifiers recorded from the recipe audit include `cataclysm:witherite_ingot`, repair item `cataclysm:ignitium_ingot`, `traveloptics:mechanized_exoskeleton_helmet`, `traveloptics:mechanized_exoskeleton_chestplate`, `traveloptics:mechanized_exoskeleton_leggings`, `traveloptics:mechanized_exoskeleton_boots`, `traveloptics:withered_excrucis`, and the four matching `roacw:craftable_with_tech_*` tags. Matching Cataclysm Ignitium/Cursium armor slot IDs are not repeated here without a fresh item-registry extraction.
- The project also has no owner-approved decision to add Auric Ore, Deepslate Auric Ore, Raw Auric Chunk, Auric Ingot, Charged Auric Ingot, Ascendant Spirit Essence, or Auric storage blocks. The four armor recipes and repair remain **BLOCKED**. Do not substitute materials, add optional dependencies, or guess item IDs.
- Approval needed: explicitly approve or reject (1) Cataclysm and TravelOptics as optional/required dependencies for Minecraft 1.21.1 NeoForge, and (2) the complete Auric ore/raw/ingot/charged-ingot/essence/storage-block progression chain. If approved, then verify exact target-version artifacts and extract every matching slot item ID before implementation.

### Auric Exhaustion and revive preservation

- Current source registers `ashenremnants:auric_exhaustion` in `ModEffects`, and the mod constructor registers both `MobEffectEvent.Expired` and `MobEffectEvent.Remove` listeners through `AuricChargeLifecycle`.
- `AuricChargeLifecycle` applies 6,000 ticks of Auric Exhaustion when the removed/expired instance is Auric Charge and the event is server-side. `AuricExhaustionEffect.fillEffectCures` clears the cure set; no curative items are offered. The effect class defines no separate periodic damage behavior.
- Existing chestplate-only revive, 300-tick Auric Charge, persistent 6,300-player-tick cooldown, and clone persistence are preserved; no cooldown logic was changed in this checkpoint.
- The staged root-level exhaustion icon is not wired into active resources. Its provenance/authorization remains **UNVERIFIED**; do not copy it into the runtime namespace without approval.

### Presentation and runtime testing

- Preserve the active 41-bone / 74-cube / 256×256 Auric geometry with cape bones. Existing renderer/texture/idle-animation/glow-layer wiring is source-verified; animation target bones exist.
- Helmet/body/shoulder/arm/leg/boot alignment, front/side/back appearance, actual glow output, animation playback, and cape behavior remain **UNVERIFIED** because no Minecraft client test was performed. No capeless switch was added.
- No dedicated-server startup or multiplayer test was performed. Source registration and client-only renderer separation are static checks, not runtime proof.

### Scope and current status

No combat or projectile behavior was changed in this checkpoint. Preserve the eight approved encounters and all ten approved armor sets; Accessories remain paused; do not start Earthen Paladin until Auric Tesla is actually complete. The latest `main` HEAD observed before these documentation updates was `5c211e2d92c3237053841a6df2e710040021bf28`. Earlier statements that Auric Exhaustion was unregistered are superseded by the later source-confirmed implementation checkpoint above.


## Auric Tesla continuation checkpoint — 2026-12-24 (CI #889–#894)

### CI verification

All six GitHub Actions runs completed with conclusion SUCCESS. Each run had one `build` job, and every substantive step succeeded: Java 21 setup, Gradle 8.10.2 setup, dependency fetch, resource/model validation, Gradle JAR build, JAR upload, source inventory/reference exports, and built-JAR content audit/upload. The failure-only Gradle diagnostic upload was skipped because no failure occurred. No failed steps or failure logs were reported.

| Run | Run ID | Commit SHA | Result |
|---:|---:|---|---|
| 889 | 51660146978 | `e71472f9ac785e7a679013261c7a02d4e3f999a6` | SUCCESS |
| 890 | 51660153193 | `13dac18b308cf49bf05367856e5696af1e07ca37` | SUCCESS |
| 891 | 51660159514 | `c27bfbf3370c6c6fef1bbaa3806e6091ecda22b1` | SUCCESS |
| 892 | 51660165245 | `f40396742b63e7f998881899f768782cfb2d724b` | SUCCESS |
| 893 | 51660171299 | `43f3991bd8ccd51ec9c5b192aa404bb9e27c9ac2` | SUCCESS |
| 894 | 51660210081 | `c3f0f6d991b31f31e5fcad0af8edb517edfb449e` | SUCCESS |

These are compile/resource-validation/package/workflow results only. They do not establish Minecraft client presentation, dedicated-server startup, or multiplayer runtime behavior.

### Owner approval status

Rechecked Issue #3 and its comments. The recorded approval covers armor implementation order only; it does not approve Cataclysm or TravelOptics dependencies and does not approve the Auric material progression chain. No approval was found for Cataclysm, TravelOptics, Auric Ore, Deepslate Auric Ore, Raw Auric Chunk, Auric Ingot, Charged Auric Ingot, Ascendant Spirit Essence, or Auric storage blocks. Compatibility of Cataclysm/TravelOptics with Minecraft 1.21.1 and NeoForge 21.1.266 remains UNVERIFIED. Four Auric armor recipes and repair ingredient remain BLOCKED. No dependency, recipe, material, or substitute was added.

### Auric Exhaustion and revive source check

Reopened current source at main before this documentation update. Blob SHAs: `AuricExhaustionEffect.java` `aef696b92ab43a38e06950aa290e6e96a0b718c9`; `AuricChargeLifecycle.java` `2c027d33b26c22da11797adf0d17ee1bb49fad5a`; `ModEffects.java` `984525396c22c848d3ffd5e738e5d5b89fc953c9`; `AshenRemnants.java` `4125a51be4decd5d252d3edaf30b6a78bca088fd`. Source confirms registration of `ashenremnants:auric_exhaustion`, 6,000-tick application when Auric Charge expires or is removed on the server, an empty cure set/no curative items, and both lifecycle listeners registered on the NeoForge event bus. The previously recorded chestplate-only revive, 300-tick Auric Charge, persistent 6,300-player-tick cooldown, and clone persistence remain unchanged. The staged effect icon remains unwired; provenance is UNVERIFIED.

### Presentation and server runtime

The active geometry remains 41 bones / 74 cubes / 256×256 with cape bones. No Minecraft client was available for this pass. Helmet/body/shoulder/arm/leg/boot alignment, front/side/back appearance, glow output, idle animation playback, and cape behavior remain UNVERIFIED. No capeless switch was added. No dedicated-server startup or multiplayer test was run. Static source separation is not runtime proof.

### Scope and writes

No gameplay, combat, or projectile behavior changed. Preserve all eight approved encounters and ten armor sets; Accessories remain paused; Earthen Paladin remains blocked until Auric Tesla is finished. No client/server runtime claims are made from CI.


## Auric Tesla continuation checkpoint — 2026-12-24 (CI #895–#900)

### CI verification

All six GitHub Actions runs completed with conclusion SUCCESS. Each run had one `build` job. Java 21 setup, Gradle 8.10.2 setup, dependency fetch, source inventory/resource generation, JSON/model-texture validation, Gradle JAR build, JAR upload, source/reference exports, built-JAR content audit, and audit upload all succeeded. The failure-only Gradle diagnostic upload was skipped because no failure occurred. Failed steps: none.

| Run | Run ID | Commit SHA | Result |
|---:|---:|---|---|
| 895 | 51671432620 | `dec45f469b26e5b0bbb626ddc1be47d3ce0cf620` | SUCCESS |
| 896 | 51671438890 | `430c891463e9192675532a5af86ac6931daf075c` | SUCCESS |
| 897 | 51671443887 | `178a2a41bb980ea1543eac07cb8869cd4e4638bb` | SUCCESS |
| 898 | 51671450268 | `1e2ce9bcef854af8d70b1d7668651cb6d377d0ca` | SUCCESS |
| 899 | 51671458270 | `0e90defa318920f2a1fef0ddab660f13e265602e` | SUCCESS |
| 900 | 51671463170 | `cf3c87cbf1f10282e1b3266f36156fcdcc8c4ed6` | SUCCESS |

These results verify CI compilation, resource validation, packaging, and workflow audits only. They do not verify Minecraft client behavior, dedicated-server startup, or multiplayer runtime behavior.

### Owner approval and recipe gate

Rechecked all 20 comments on master Issue #3. The owner-confirmed armor implementation order is documented, but no explicit approval exists for Cataclysm or TravelOptics dependencies, nor for Auric Ore → Deepslate Auric Ore → Raw Auric Chunk → Auric Ingot → Charged Auric Ingot → Ascendant Spirit Essence → storage blocks. Both decisions remain NOT APPROVED. Four Auric armor recipes and repair ingredient remain BLOCKED. No dependency, recipe, material registration, substitute, or guessed registry ID was added. Minecraft 1.21.1 / NeoForge 21.1.266 compatibility for Cataclysm and TravelOptics remains UNVERIFIED; if approved, exact target artifacts and registry IDs must be confirmed from authoritative sources before implementation.

### Auric effect and revive preservation

The preceding source checkpoint remains the basis: Auric Exhaustion is registered and applied for 6,000 ticks after server-side Auric Charge expiry/removal; chestplate-only revive restores 10 health and grants 300 ticks of Auric Charge; persistent 6,300-player-tick cooldown and clone persistence are preserved. No gameplay or combat source was changed in this documentation checkpoint. These are source-inspection findings, not runtime verification.

### Runtime and scope

No Minecraft client or dedicated-server environment was available/performed in this pass. Armor fit, front/side/back presentation, glow output, idle animation, cape behavior, dedicated-server startup, and multiplayer behavior remain UNVERIFIED. Preserve all eight approved encounters and ten armor sets; Accessories remain paused; do not start Earthen Paladin until Auric Tesla is finished. No combat or projectile behavior was changed.


## Auric Tesla animation-resource validation — 2026-12-24

- Added a CI resource check that verifies every bone channel in the active `auric_tesla_armor.animation.json` exists in the runtime geometry selected for Auric Tesla.
- This closes a validation gap: valid JSON and valid geometry hierarchy alone do not detect animation channels aimed at nonexistent model bones.
- Static audit found the active idle animation's three targets (`maskDecor`, `pauldronDecorTilt`, `pauldronDecorTilt2`) are present in the 41-bone runtime geometry. A separate detail animation file targets `visor`, which is not present in the runtime geometry; it is not selected by the active renderer and is not part of the active idle binding. Keep that file unbound unless its model mapping is intentionally corrected.
- Commit: `e1b29b81a07f52ffcab4ac9be68e44e0f11519c8` (`build: validate Auric Tesla animation bone targets`).
- CI for this new commit has not yet appeared at the time of this entry. No Minecraft client, dedicated-server, or multiplayer test was performed.
