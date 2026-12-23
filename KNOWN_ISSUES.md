# KNOWN ISSUES

Status refreshed 2026-12-20 against current source, the uploaded JAR, and `PROGRESS.md`. Re-check after each implementation or CI milestone.

## Exo-Tech — first priority

- Four Exo-Tech armor items and four Create mechanical-crafting recipes are registered. A first-pass GeckoLib renderer references the Mars geometry/base texture, but equipped rendering is not in-game verified. The renderer factory is now marked `@OnlyIn(Dist.CLIENT)` (commit `feea121bfde5d8574c910ec9b85991a987e31e52`) as a classloading-safety measure; dedicated-server startup and client rendering still need testing. Armor-slot alignment also needs testing. Inventory art remains basic.
- The item controller now plays an original looping idle animation, the renderer supplies its animation resource, and an `AutoGlowingGeoLayer` is attached. The new build and equipped in-game appearance remain unverified.
- Distinct passive effects are present server-side: visor night vision, cuirass resistance, greaves jump boost, and treads slow falling. These are an initial implementation, not verified final player-facing abilities; test and refine their balance, feedback, and behavior in-game.
- The Exo Mechs Core item is registered and required by the four mechanical-crafting recipes, but no Exo Mechs encounter exists to provide it as a survival progression drop.
- Exo Discharge is registered with Iron's Spells and currently exposed through creative-tab test scrolls. A balanced survival acquisition path is missing.
- Verify all Create recipes and automation chains in a running game.

## Remaining armor

- Auric Tesla now has four registered items, a material, and a GeckoLib renderer, but still lacks survival recipes/repair progression, final custom model/texture detail, and in-game validation. Catastrophe, Cataclysm, and Demonshade do not yet have complete playable set implementations.
- Ashen Plate and Voidweave are not present in the uploaded RoACW 1.2.4 JAR and are excluded from the active armor lineup. Their previously existing project registrations and assets have now been deleted.
- Demonshade must be recreated from the owner's supplied sprite/reference. Previous generic drafts were rejected and are not approved.

## Boss encounters

- Boss progression types, persistent progression tracking, generic summon-item framework, and a debug command exist as foundations.
- The eight actual boss entity types, custom models, animations, AI, attack phases, boss bars, sounds, particles, loot, and complete encounter behavior remain unfinished.
- Unique registered summoning items must be linked to each implemented entity. Leviathan and Anahita must remain one combined encounter with two entities.
- Multiplayer scaling and 2–4 player encounter testing remain outstanding.

## Weapons, spells, and progression

- Spell and accessory foundations are not equivalent to complete reference-matched behavior. Existing accessories now display a localized tooltip describing their compatible-slot requirement and number of attribute effects; actual slot availability and modifier behavior still require in-game testing.
- Implement signature attacks, animations, projectile behavior, sounds, effects, drops, recipes, and progression links; test in-game.
- Survival acquisition and Create progression paths need end-to-end validation.

## Integration and validation

- `deps.tsv` and `scripts/fetch-deps.sh` provide pinned compile-time jars, and `build.gradle` currently declares them with `compileOnly`. Confirm the correct development/runtime arrangement before relying on local game launches.
- Create and Accessories are declared as required mod dependencies in `META-INF/neoforge.mods.toml`; optional-compatibility behavior still needs review against the requirement to preserve compatibility without making optional integrations mandatory.
- Build run #109 passed the resource validator, Java 21 setup, Gradle JAR build, and artifact upload for its recorded commit. Later code changes still need their own CI run. No successful in-game or multiplayer test is recorded.
- Automated gameplay tests are absent.
- The repository contains `Create-Cosmonautics-main.zip` at its root; review whether it is still needed before removing it.

## Reference extraction findings — 2026-12-21

- The RoACW 1.2.4 reference extraction audit is recorded in `docs/roacw-reference-extraction-audit.md`.
- The JAR has 12 weapon geometry references, two spell geometry references, multiple animated spell texture groups, and 22 exact animation JSON files under its animations directory.
- Mars armor's source animation file has an `idle` identifier but no bone channels. The current Exo-Tech idle is newly authored against existing geometry bones; do not describe it as copied source animation.
- Exo-Tech's separate glow-mask texture is in the mod resource tree and an emissive layer is attached; visual output remains unverified in-game.
- `ExoDischargeSpell` is the only inspected Ashen Remnants spell implementation in this slice. Its survival acquisition path remains incomplete, and no source spell geometry is connected to a project projectile renderer.
- Weapon and spell references have not yet been mapped to approved in-mod items/entities. Do not invent source-to-project mappings.


## Freshness checkpoint — 2026-12-20

- Exo-Tech idle animation commits: `230f7819ca3ce368d8a37fe37bc29a9f2461cdf8`, `d5fce44cf0f4f7a7e275b1dcb515f88bbdf929f5`, `bc2002945c6d33866406476be295c40b294d64bc`.
- Accessory tooltip and localization commits: `4c7b9637230a56ad5d5f669f9a80d6eb8df48649`, `c99abe6b5ff071e7e53a5a41c5cfbceb31d7eb9a`.
- Auric Tesla's source animation JSON is an empty looping idle with no bone channels. It is not connected to a project renderer, and Auric Tesla is still not implemented as a playable set.
- Recent CI runs are queued/in progress at the time of this checkpoint. Wait for a successful run before calling the new Java/resource changes build-verified.
- Continue to refresh this file whenever a fix or new limitation is found. See `docs/change-notes/2026-12-20-accessory-tooltip-and-freshness.md` for the standing documentation/verification rule.


## RoACW-inspired accessories — 2026-12-20

- Fourteen accessory items are now registered and have recipes, names, and item model JSONs. Their attribute values are initial placeholders and require in-game balance review.
- Accessories item tags now assign the items to built-in ring, belt, charm, necklace, and back slots. Confirm these tags load in the target runtime and modifiers activate/deactivate correctly on equip/unequip. Dedicated wearable renderers are not implemented.
- The 14 item models currently point to vanilla Minecraft textures. Custom item art and wearable 3D visuals are still missing.
- The five Affinity Rings use available passive spell/utility attributes as original implementations; they do not reproduce the source JAR's internal behavior.
- Auric Codex and Wings of Rebirth require Exo Mechs Core in their recipes, but a survival source for that core is not yet implemented.
- Burst Sheath, Elemental Gauntlet, Elemental Quiver, and High Ruler Shield were intentionally excluded from this slice because they are weapon/shield-associated accessories.
- See `docs/change-notes/2026-12-20-roacw-accessories.md`. Await the current GitHub Actions run and test crafting/equipping in-game before marking this work verified.


## Armor scope correction — 2026-12-20

- Direct archive inspection of the uploaded RoACW 1.2.4 JAR found zero path matches for Ashen Plate or Voidweave naming variants and no corresponding armor geometry or texture resources.
- The active armor lineup is Catastrophe, Cataclysm, Auric Tesla, Demonshade, and Exo-Tech. Ashen Plate and Voidweave may return only if explicitly approved as original non-JAR concepts.
- No matching AshenPlate/Voidweave implementation identifiers were found in the repository search; do not claim registrations or foundations exist.
- This scope correction does not delete any files or implement armor. Continue to distinguish implementation, build, client rendering, and in-game verification.


## Auric Tesla asset staging — 2026-12-21

- Existing independently authored Auric Tesla Blockbench geometry and 128×128 texture were copied into the runtime resource tree without geometry/UV edits.
- The runtime renderer and four item registrations are still missing. Do not describe Auric Tesla as playable until these are implemented and tested.
- Demonshade remains deferred and untouched. Its geometry is staged in the Blockbench area; confirm the matching texture source before runtime integration.

## Ashen Plate/Voidweave cleanup — 2026-12-21

- Removed both sets' item and material registrations, eight item models, eight item textures, four armor-layer textures, and eight recipes.
- Verify the next resource validator/build after the cleanup. No in-game testing has been performed.


## Auric Tesla renderer preflight — 2026-12-21

- The staged independent 13-bone geometry uses top-level roots `head`, `body`, `rightArm`, `leftArm`, `rightLeg`, and `leftLeg`, while the current Exo-Tech GeckoLib armor geometry follows the `biped*` root convention. Do not wire the current draft directly to the Exo-Tech renderer without adapting and validating the bone/slot structure.
- The source JAR's Auric Tesla idle animation contains no bone channels; a separate original animation is needed if visible movement is desired.
- Source Auric Tesla crafting recipes depend on Cataclysm armor/items and a source-specific tag. Confirm compatible project dependencies before authoring recipes.
- No Auric Tesla code/assets were changed during this preflight. The integration blockers and next steps are recorded in `docs/change-notes/2026-12-21-auric-tesla-integration-preflight.md`.


## Auric Tesla runtime integration — 2026-12-21

- Four armor items and a GeckoLib renderer are now registered, but the integration has not yet passed Gradle/CI or client testing. Confirm correct bone binding, slot visibility, texture UV alignment, and dedicated-server safety.
- Repair ingredient is `Ingredient.EMPTY`; no survival recipe/progression path exists. Source recipe dependencies are not confirmed in the project.
- Item icons currently use vanilla golden armor sprites as temporary placeholders. Dedicated Auric Tesla icons, emissive layer, and visible animation are not implemented.
- The runtime geometry adapter preserves all 19 cubes and their transforms/UVs while renaming six root bones and inserting six standard armor child bones. Validate visual alignment in-game before considering the model finished.


## Auric Tesla visual asset quality — 2026-12-21

- Visual inspection of the actual independent 128×128 texture shows flat color swatches and geometric motifs rather than a finished detailed armor texture. The 13-bone/19-cube geometry is a compact draft, not the intended detailed final model.
- The runtime renderer/item registration is now wired, but the visual design still needs a dedicated detail pass against an approved Auric Tesla reference. Do not mark the set visually complete based only on renderer registration.


- Source comparison confirms the Auric Tesla reference geometry has 41 bones/74 cubes at 256×256, while the independent Ashen Remnants draft has 13 bones/19 cubes at 128×128. Keep the original assets and author an independent detail pass; do not import protected source geometry or textures.


## CI failure checkpoint — 2026-12-21

- Run #272 failed at Java compilation after resource validation passed. The 16 errors were stale Ashen Plate/Voidweave item references and missing `ASH_INGOT` references.
- The stale armor attribute logic was removed; the Ashen tier repair ingredient now uses vanilla iron ingots; the creative-tab icon now uses the registered Exo Alloy Ingot.
- Runs #273 and #274 were queued after the first two corrective commits at the last check. Recheck the newest run before reporting a build pass. No successful build or JAR artifact is verified for these changes yet.
- Details: `docs/change-notes/2026-12-21-ci-compile-reference-cleanup.md`.

- **2026-12-21 follow-up:** Run #279 failed with one Java syntax error (`else` without `if`) in `GearAttributeHandler.java:39`. Corrected the first remaining Exo-Tech condition to `if` in commit `776f3e841c4ca061934b915c99cabb51219f9d83`. Await the workflow for this commit; no successful build claimed.

## Owner visual quality direction — 2026-12-21

- Auric Tesla and Exo-Tech must receive a deliberate visual-quality pass, not just a compile fix or renderer hookup. The target is detailed, polished armor the owner can be proud of, faithful to the supplied reference silhouette and design.
- Auric Tesla's existing GitHub geometry and texture must be used as the starting point; its four temporary golden-armor inventory icons need individual replacements. Exo-Tech needs an actual comparison against its detailed reference, with model/texture/alignment/icon/glow/animation issues corrected.
- Inspect all four pieces in inventory and equipped, from front/side/back and as a complete set. Do not claim visual completion without in-game evidence.
- JAR PNGs are not to be redistributed without rights-holder permission; make original equivalent item art if permission is not established. See `docs/change-notes/2026-12-21-armor-pride-quality-target.md`.


## Auric Tesla Geo/texture refinement — 2026-12-20

The existing owner-provided Geo model now has layered helmet, cuirass, shoulder, arm, knee, shin, and boot details. Its flat 128×128 swatch atlas was replaced with original gold/brass and cyan-enamel pixel art. Blockbench source and runtime copies were both updated. Build and in-game rendering remain unverified. See `docs/change-notes/2026-12-20-auric-tesla-geo-texture-refinement.md`.


## Reference fidelity and scope guard — 2026-12-20

The prior Auric Tesla visual pass did not match the user-provided circled armor reference and must not be treated as complete. Inspect current repository state before rollback/rework. Do not touch Exo-Tech 3D model, Geo, armor texture, renderer, or animation. Only four Exo-Tech inventory icons are in scope. Follow the JAR-first verification and rights rules in `docs/reference-notes/2026-12-20-jar-rule-and-armor-reference-direction.md`.

## Inventory icon repair — 2026-12-21

A broad non-weapon inventory icon redraw is committed. The 16x16 sprites are original interpretations of the JAR reference designs; confirm their appearance in a running client at normal GUI scale and at enlarged inventory scale. Exo Prism texture is based on the user-supplied image; it is not in the creative tab. Only one plating item is registered: `exo_plating`, displayed as Dubious Plating. Verify the Create pressing recipe in-game. Exo-Tech 3D armor assets remain untouched. Current icon asset presence does not prove the icons render correctly in-game.

## Follow-up inventory sprite verification — 2026-12-21

The Auric Tesla item icons were restored from the prior commit after the latest redraw changed their appearance. Exo Circuit now uses the supplied circuitry sprite and Exo Mechs Core uses the supplied Exo Prism sprite. Verify these two supplied images render correctly at inventory scale; Exo Prism retains its source aspect ratio when converted to PNG. Build and in-game checks pending.

## JAR accessory icon assets — 2026-12-21

Four JAR-referenced accessory icon/model pairs are now present: Elemental Gauntlet, Elemental Quiver, Burst Sheath, and High Ruler Shield. They are resource-only, not registered items, so they will not appear in-game yet. Verify model/texture loading with a build before considering future registration.

## Cross-mod accessory icon references — 2026-12-21

The four accessory models now reference the original RoACW GUI textures by namespace. This avoids distributing copied JAR artwork, but requires the matching RoACW mod/assets to be present at runtime. Confirm the dependency/load order and check the icons in a client build.

## JAR texture dependency coverage — 2026-12-21

A larger set of Ashen Remnants item models now references original RoACW texture resources directly. The RoACW mod must be installed for these icons to resolve. Build and client validation are pending; check resource resolution for all `roacw:` model texture references. Custom items without exact JAR matches were intentionally not remapped.

## Runtime compatibility warning — 2026-12-21

The supplied `roacw-1.2.4.jar` metadata identifies a Forge 1.20.1 build, while this Ashen Remnants project targets NeoForge 1.21.1. The current `roacw:` item-model texture references are therefore source-accurate references but are **not proven resolvable in the project's target modpack**. The resource validator now permits this explicitly external namespace so it can proceed with the build; it does not claim those textures are bundled or runtime-loadable. Do not mark inventory rendering complete until a compatible RoACW asset provider/version is confirmed. Do not copy the All Rights Reserved JAR sprites into the project without redistribution permission.


## Plating and circuitry inventory icons — 2026-12-21

- Replaced the two unavailable roacw: item-model texture references with project-local texture locations for Dubious Plating and Mysterious Circuitry.
- Added original 16×16 pixel-art icons inspired by the official Calamity Wiki item identities; the exact wiki/JAR sprites were not copied.
- Kept the existing exo_plating and exo_circuit registry IDs and recipe links unchanged. The single plating item remains displayed as Dubious Plating.
- Resource/model presence is confirmed by the commit; build and in-game inventory rendering still require verification.


## Inventory icon resource packaging — 2026-12-21

The 20 item icons shown in the user's supplied contact sheet have now been added to the mod's packaged texture directory using the corresponding PNGs already present at the repository root. The affected item models now use local `ashenremnants:` references instead of unresolved `roacw:` paths. Armor/Auric Tesla icons and Exo-Tech wearable assets were not changed. Build and in-game verification are pending.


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


## Arsenal T1 foundation — 2026-12-21

- Four armor items are registered, but inventory and equipped visuals are temporary vanilla iron placeholders. The original independent 3D model, textures, glow layer, and piece-specific icons are not done.
- Source +125 mana and +5% spell power attributes are confirmed but not yet implemented. Repair/progression mapping is unknown. Build workflow for the latest progress commit is still running; no client/in-game test has been performed.


## Armor ability follow-up — 2026-12-23

- Auric Tesla's experimental projectile homing changes were reverted in commit `2ac5307e6607e7d426a6066ba9e7a3d7b4bd4d40` and are not in current `main`. The custom God Killer Dart entity/model and reference homing/proximity/effect behavior remain incomplete; do not count the reverted experiment as complete.
- Plaguebringer support waves now spawn 1–3 vanilla Bee approximations every 5 seconds during the 20-second boost when hostile targets are within 24 blocks. The reference custom Plague Bee projectile/model/animation and dedicated jet booster visuals are not implemented. Bee damage/effect refinement is in commit `1c7508a1738bc1191c1a075771e51b59fedd95c6`; build #696 is pending.
- Arsenal T1 shock protection remains blocked on identifying the exact Arsenal weapon shock effect; do not substitute broad immunity.
- No in-game or multiplayer verification has been performed for these updates. Successful CI runs establish compile/resource packaging only.
- Owner work order: finish Auric Tesla, Earthen Paladin, Plaguebringer, Arsenal T1, and Mars / Exo-Tech first; then Fearmonger, Distorted Envoy, Catastrophe, Cataclysm, Demonshade. The last three must remain the final three armor sets.


## 2026-12-23 reference audit findings

- **Audit coverage:** archive inventory is complete (1,341 entries; 443 class files parsed), but method-by-method bytecode inspection and full feature comparison remain incomplete.
- **Auric Tesla dash healing:** current `ArmorAbilityHandler.auricDash` awards fixed 16 health per successful target hit. The reference rule is 10 health plus 20% of actual damage dealt. This is a confirmed implementation mismatch.
- **Auric Tesla darts:** current implementation uses vanilla Arrow entities; custom homing, retargeting, proximity-hit behavior, lifetime, and dedicated visuals remain incomplete.
- **Plaguebringer support waves:** current implementation uses vanilla Bee entities instead of an original custom Plague Bee entity; dedicated booster/canister visuals and directional jet control remain incomplete.
- **Arsenal T1 self-shock protection:** exact source shock effect/handler remains unidentified. Do not add broad immunity.
- **Mars / Exo-Tech:** bounded flight and cannon code exist, but look tracking, placement, lock-on, lifecycle behavior, and equipped visual quality need in-game validation.
- No in-game or multiplayer test is claimed by the archive/source audit.


## Auric Tesla healing update — 2026-12-23

- The previously documented fixed-16-health Auric Dash defect is corrected in commit `e8c57b777eb6556c049767b0909cc4115e8b5a0c`. The handler measures health plus absorption removed and grants 10 + 20% of that amount on successful hits. This is source-level implementation only; build and in-game behavior remain unverified.
- Vanilla Arrow darts remain an approximation. Custom homing, retargeting, proximity-hit behavior, lifetime, and dedicated visuals remain outstanding.
