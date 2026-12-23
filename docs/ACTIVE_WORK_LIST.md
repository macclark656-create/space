# Ashen Remnants — Active Work List (Accessories Paused)

Last updated: 2026-12-23  
Repository: https://github.com/macclark656-create/space  
Branch: `main`

## Current direction

**Pause accessory implementation for now.** Do not delete or undo the accessories already registered in the project. Leave their current state intact, and do not spend the active work period adding accessory models, textures, effects, recipes, or slot features. Resume accessory work only when the user asks.

The active focus is armor, then safe spell presentation and animation work. Keep all work aligned with `docs/ASHEN_REMNANTS_SOURCE_FIDELITY_RULES.md`.

## Work order

### 1. Armor — highest priority

Follow the owner-approved ten-set sequence exactly. The detailed JAR findings, current gaps, and per-set checklists are now in `docs/REFERENCE_JAR_WORK_LIST.md`.

1. Auric Tesla
2. Earthen Paladin
3. Plaguebringer
4. Arsenal T1
5. Mars / Exo-Tech
6. Fearmonger
7. Distorted Envoy
8. Catastrophe
9. Cataclysm
10. Demonshade

Finish sets 1–5 before starting set 6. The final five must be done in the order shown. Catastrophe, Cataclysm, and Demonshade are the final three; do not start them early.

Immediate priorities from the reference audit:
- Auric Tesla: replace the vanilla Arrow stand-in with an independently authored custom homing dart; correct per-hit healing; finish model/texture/icons and survival progression.
- Earthen Paladin: verify exact temporary modifiers, nearby-player recipient behavior, cleanup, pulse visuals, and progression.
- Plaguebringer: replace vanilla Bee stand-ins with an original custom Plague Bee entity; finish directional jet control and booster/canister visuals; validate cleanup and flight state.
- Arsenal T1: inspect for an exact self-shock source. Do not add broad immunity; if the source remains unidentified, document the protection as blocked.
- Mars / Exo-Tech: validate 60/60-second flight, cannon 360-degree look tracking, non-obstructive placement, manual lock-on, both cannon behaviors, and lifecycle cleanup.

Reference JAR is All Rights Reserved. Inspect behavior and visual direction, but author original project assets/code. Do not invent abilities for sets without evidence. CI success is not in-game verification.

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

## Development milestone roadmap

The working milestone plan is maintained in [`docs/DEVELOPMENT_MILESTONES.md`](DEVELOPMENT_MILESTONES.md). It contains 17 milestones, per-set checklists, acceptance criteria, and explicit verification boundaries. The full class-by-class reference JAR audit remains incomplete until every relevant compiled class and archive entry has been inspected; do not treat the existing resource inventory as proof that the full JAR audit is finished.


## Direct JAR audit checkpoint — 2026-12-23

The archive has now been directly enumerated: 1,341 entries, including 443 class files, 379 JSON, 230 PNG, 40 OGG, and 36 mcmeta files. All 443 class-file structures were parsed and indexed. The full behavioral audit is still in progress; see `docs/REFERENCE_JAR_WORK_LIST.md` and `docs/DEVELOPMENT_MILESTONES.md`.

**Most concrete immediate code defect found in the current armor source:** `ArmorAbilityHandler.auricDash` grants a fixed 16 health for each successful hit. The confirmed reference rule is 10 health plus 20% of the actual damage dealt. Fix and test this calculation before starting the custom God Killer Dart implementation. Preserve the eight-dart count and current server-authoritative activation. Do not claim the dart feature complete while it remains a vanilla Arrow approximation.

After that, continue the existing owner-approved order: Earthen Paladin, Plaguebringer, Arsenal T1, Mars / Exo-Tech, then Fearmonger, Distorted Envoy, Catastrophe, Cataclysm, and Demonshade. Catastrophe, Cataclysm, and Demonshade remain the final three. Accessories remain paused.


## Bytecode cross-check update — 2026-12-23

Targeted reference bytecode now independently confirms the Auric dash heal formula (10 health + 20% of actual damage), God Killer Dart homing/lifetime constants, Earthen pulse modifiers/timing, and Plaguebringer bee wave constants. It also confirms the source uses custom Plague Bee and a dedicated directional jetpack controller. The reference Plaguebringer packet contains a "30s Flight" text string, but its active duration constant is 400 ticks (20 seconds); use the compiled value and keep the discrepancy documented.

This strengthens the existing next-task priority: correct the current fixed 16-health Auric heal, then replace vanilla Arrow darts with the independently authored custom entity. Do not treat the bytecode review as a complete JAR audit; the remaining class families are still open.


## Auric Tesla correction — 2026-12-23

- [x] Correct the fixed 16-health-per-hit Auric Dash healing mismatch. Each successful hit now awards 10 health plus 20% of measured damage removed from the target's health and absorption.
- [ ] Build and test the correction; specifically verify armor/absorption and multiple-target behavior in game.
- [ ] Replace the vanilla Arrow stand-ins with an independently authored custom homing dart, following the documented reference constants and behavior.

Implementation commit: `e8c57b777eb6556c049767b0909cc4115e8b5a0c`. Change note: `docs/change-notes/2026-12-23-auric-dash-healing-fix.md`. The next task remains the custom Auric dart; do not start another armor set before completing the first five in order.
