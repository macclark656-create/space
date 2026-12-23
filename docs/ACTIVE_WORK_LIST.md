# Ashen Remnants — Active Work List (Accessories Paused)

Last updated: 2026-12-21  
Repository: https://github.com/macclark656-create/space  
Branch: `main`

## Current direction

**Pause accessory implementation for now.** Do not delete or undo the accessories already registered in the project. Leave their current state intact, and do not spend the active work period adding accessory models, textures, effects, recipes, or slot features. Resume accessory work only when the user asks.

The active focus is armor, then safe spell presentation and animation work. Keep all work aligned with `docs/ASHEN_REMNANTS_SOURCE_FIDELITY_RULES.md`.

## Work order

### 1. Armor — highest priority

- [x] Inspect the current repository armor code, assets, renderers, geometry, textures, and animation resources.
- [x] Inspect the uploaded `roacw-1.2.4.jar` armor resource inventory and record source names without inventing mappings to Ashen Remnants set names.
- [ ] Finish and validate Exo-Tech's equipped model, texture, animation, glow, and four-piece presentation. The renderer and authored idle animation are connected, but in-game rendering is not verified.
- [x] Stage the existing independently authored Auric Tesla Blockbench geometry and 128×128 texture under the runtime resource tree without changing geometry, pivots, or UVs.
- [x] Adapt Auric Tesla's independent 13-bone geometry to the GeckoLib `biped*` root and `armor*` child convention while preserving all cube geometry and UVs. Added runtime renderer, material, four registered armor items, creative-tab entries, item models, and localization.
- [ ] Complete Auric Tesla's visual detail pass: current 13-bone/19-cube geometry is a compact draft and its 128×128 texture is a flat swatch/motif atlas, not finished armor texturing. Use an approved reference; confirm caped versus capeless presentation; do not call visuals complete yet.
- [ ] Add approved survival progression/recipes and a repair ingredient only after confirming project dependencies; source recipes rely on Cataclysm items and a source-specific tag. Original inventory icons, glow treatment, animation, and client rendering remain to be validated; vanilla golden-armor icons are temporary placeholders. The source JAR's empty idle animation must not be presented as visible motion.
- [ ] Implement Demonshade armor from the owner's supplied reference. Preserve its recognizable flame-like headpiece; avoid generic replacement shapes. Author original geometry, textures, renderer, registrations, and progression.
- [ ] Implement Catastrophe and Cataclysm after confirming their approved requirements and source mappings.
- [x] Check Ashen Plate and Voidweave against the uploaded JAR; neither exists in the source archive, so both are removed from the active armor lineup. Do not add them unless the owner separately requests original non-JAR armor concepts.
- [x] Remove Ashen Plate and Voidweave from active scope: direct JAR inspection found no matching source resources. They can return only with explicit approval as original non-JAR concepts.
- [ ] Keep detailed Minecraft-style 3D modeling, distinct silhouettes, and the established in-game visual direction.
- [ ] Validate resource loading, build, client rendering, armor alignment, animation, and emissive/glow appearance separately. Do not claim in-game completion without in-game verification.

See `docs/ARMOR_COMPLETION_AUDIT.md` for the current repository/source inventory and exact gaps.

### 2. Spell visuals and animations — second priority

- [ ] Audit existing spell-related project resources and identify which visuals/animations are implemented versus placeholders.
- [ ] Use the reference JAR to confirm names, visual identity, animation intent, and resource mappings when needed.
- [ ] Improve safe, non-weapon spell presentation: particles, colors, trails, cast/idle/loop timing, model motion, and visual clarity where appropriate.
- [ ] Author original project assets and animations; do not copy protected JAR assets or compiled code.
- [ ] Do not expand damaging combat behavior or add weapon functionality. Keep changes to safe presentation and non-harmful functionality.
- [ ] Validate resource paths, animation controllers, model bone names, and client rendering. Record any unverified behavior.

### 3. General quality and project validation — ongoing

- [ ] Review the current build and CI status before making completion claims.
- [ ] Fix relevant build/resource errors introduced by active work.
- [ ] Check client startup and dedicated-server startup separately when possible.
- [ ] Check multiplayer behavior only where the feature requires it and testing is available.
- [ ] Keep code changes focused and avoid broad unrelated rewrites.

### 4. Accessories — explicitly paused

- [ ] No accessory implementation work for now.
- [ ] Do not delete existing accessory registrations or resources.
- [ ] Do not add new accessories or expand the current accessory scope.
- [ ] Preserve existing accessory state and notes so work can resume later.
- [ ] Resume only when the user explicitly asks to return to accessories.

## Required workflow for every active task

1. Fetch the latest `main` and current versions/SHAs of files to be changed.
2. Inspect the relevant existing project code and assets.
3. Consult the uploaded JAR for source facts when needed; do not rely on memory if exact details matter.
4. Confirm source-to-project mappings instead of inventing them.
5. Author original, independently created project code/assets.
6. Keep restricted weapon-related content out of scope.
7. Run the appropriate validation/build/test steps.
8. State exactly what was verified and what remains untested.
9. Add a dated change note for each meaningful code, asset, configuration, or gameplay change.
10. Refresh `PROGRESS.md`, `KNOWN_ISSUES.md`, and `docs/RESUME_WHILE_AWAY.md` whenever implementation or verification status changes.

## Standing references

- `docs/ASHEN_REMNANTS_SOURCE_FIDELITY_RULES.md` — authoritative source-fidelity and scope rules.
- `docs/ARMOR_COMPLETION_AUDIT.md` — armor implementation audit and remaining gaps.
- `docs/RESUME_WHILE_AWAY.md` — current handoff and project status.
- `PROGRESS.md` — completed and in-progress work.
- `KNOWN_ISSUES.md` — known gaps and verification needs.
- Uploaded `roacw-1.2.4.jar` — reference source to inspect when needed; not distributable project material.

## Next implementation task

Follow the owner's updated 2026-12-23 armor work order: finish Auric Tesla, Earthen Paladin, Plaguebringer, Arsenal T1, and Mars / Exo-Tech first. Then work on the final five sets in this exact order: Fearmonger, Distorted Envoy, Catastrophe, Cataclysm, Demonshade. Catastrophe, Cataclysm, and Demonshade are the final three; do not start them early. Keep the approved ten-set lineup intact. Keep the work incremental, original, and verifiable.


## Auric Tesla preflight result — 2026-12-21

The existing independent model is not ready for direct renderer hookup. The bone hierarchy must be adapted deliberately to the GeckoLib armor convention, with the silhouette and texture preserved. See `docs/change-notes/2026-12-21-auric-tesla-integration-preflight.md`. No code or asset changes were made in the preflight.


## Auric Tesla runtime integration — 2026-12-21

Runtime item/material/renderer integration is now committed. The current set is registered and equip-capable in code, but survival acquisition, repair, final inventory art, glow/animation, and in-game validation remain incomplete. See `docs/change-notes/2026-12-21-auric-tesla-runtime-integration.md`.


## Owner-confirmed armor order — 2026-12-23

The owner clarified that the other armor sets are acceptable and that these five must be saved until the very end. Complete the current active group first: Auric Tesla, Earthen Paladin, Plaguebringer, Arsenal T1, and Mars / Exo-Tech. Then finish Fearmonger, Distorted Envoy, Catastrophe, Cataclysm, and Demonshade in that exact order. Catastrophe, Cataclysm, and Demonshade are the final three. This changes implementation scheduling only; it does not remove or rename any of the ten approved armor sets.
