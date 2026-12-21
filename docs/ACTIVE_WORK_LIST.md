# Ashen Remnants — Active Work List (Accessories Paused)

Last updated: 2026-12-21  
Repository: https://github.com/macclark656-create/space  
Branch: `main`

## Current direction

**Pause accessory implementation for now.** Do not delete or undo the accessories already registered in the project. Leave their current state intact, and do not spend the active work period adding accessory models, textures, effects, recipes, or slot features. Resume accessory work only when the user asks.

The next active focus is armor, then safe spell presentation and animation work. Keep all work aligned with `docs/ASHEN_REMNANTS_SOURCE_FIDELITY_RULES.md`.

## Work order

### 1. Armor — highest priority

- [ ] Inspect the current repository armor code, assets, renderers, geometry, textures, and animation resources before editing.
- [ ] Check the uploaded `roacw-1.2.4.jar` when source appearance or technical details need confirming. Do not guess source mappings.
- [ ] Continue Exo-Tech armor: verify the existing idle animation and glow-mask setup, identify missing armor pieces or renderer issues, and test what can be tested.
- [ ] Work on Auric Tesla armor: establish which original references correspond to current project files, author original project assets and renderer integration, and create visible animation only if supported by a real project model/bone structure. The source's empty idle animation must not be presented as visible motion.
- [ ] Work on Demonshade armor: preserve the recognizable flame-like headpiece direction from the user's supplied reference; avoid generic replacement shapes. Check geometry, pivots, UVs, textures, and glow treatment.
- [ ] Continue the remaining planned armor sets: Catastrophe, Cataclysm, Exo-Tech, Auric Tesla, Demonshade, Ashen Plate, and Voidweave. Verify exact source-to-project mappings before implementation.
- [ ] Keep Minecraft-style detailed 3D modeling, appropriate differences in silhouette and scale, and the established in-game visual direction.
- [ ] Validate resource loading, build, client rendering, armor alignment, and emissive/glow appearance separately. Do not claim in-game completion without in-game verification.

### 2. Spell visuals and animations — second priority

- [ ] Audit existing spell-related project resources and identify which visuals/animations are already implemented versus placeholders.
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
- `docs/RESUME_WHILE_AWAY.md` — current handoff and project status.
- `PROGRESS.md` — completed and in-progress work.
- `KNOWN_ISSUES.md` — known gaps and verification needs.
- Uploaded `roacw-1.2.4.jar` — reference source to inspect when needed; not distributable project material.

## First task when work resumes

Start with a repository audit of the armor systems and identify the next small, verifiable armor task. Prefer a task that advances Exo-Tech, Auric Tesla, or Demonshade without disturbing unrelated systems. Then implement it, validate it, and record the result.
