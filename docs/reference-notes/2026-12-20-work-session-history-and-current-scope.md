# Work Session History and Current Scope
Date: 2026-12-20
Repository: macclark656-create/space
Branch: main

## Purpose of this note
Record what happened in the recent armor/icon discussion, the user's non-negotiable reference rules, what is currently being worked on, and what has or has not actually been changed. This is a handoff note, not a completion claim.

## User's JAR rule (must follow every time)
The uploaded `roacw-1.2.4.jar` is the primary source of truth for RoACW item and armor identities and designs.

Before implementation:
1. Inspect the actual JAR contents first.
2. Verify registrations and exact identifiers/names. A class or resource existing in the archive does not prove it is registered.
3. Inspect the real model/Geo, texture, sprite, language entry, and relevant metadata. Verify exact paths, dimensions, UVs, and intended use.
4. Preserve names, design identity, palette, silhouettes, and known details. Do not invent substitutes or make unsupported assumptions.
5. Compare with the current GitHub files before editing. Reuse correct existing work and avoid duplicates.
6. Distinguish JAR-verified facts from Wiki visual references, user screenshot observations, project state, and assumptions.
7. Do not claim a feature or asset exists or works unless it was actually verified.
8. Do not bulk-copy or redistribute protected JAR/Wiki assets without permission. If direct reuse is not permitted, use them as references and make a faithful original recreation; label it clearly as a recreation.
9. Validate the resulting resources and report exactly what was checked. Resource presence is not proof of in-game success.

## Conversation history and decisions

### 1. Priority order
The user explicitly set the order:
1. Fix the armor first.
2. Fix the four Exo-Tech inventory icons second.
3. Return to spells after those are addressed.

### 2. Exo-Tech is protected from model changes
The user said the Exo-Tech model is good and must not be messed with.
- Do not edit Exo-Tech Geo/model geometry.
- Do not edit Exo-Tech 3D armor texture, renderer, animation, or model presentation.
- Only the four Exo-Tech inventory icons are in scope: helmet, chestplate, leggings, boots.
- Do not change any other Exo-Tech assets or unrelated inventory icons.

### 3. Four Exo-Tech icon references
The JAR/repository archive inspection identified these Mars-related sprite names:
- `mars_visor.png`
- `mars_engine.png`
- `mars_leg_guards.png`
- `mars_boosters.png`

These were visually inspected from the GitHub project tree in the recent session and appear as small item sprites. Their exact mapping to helmet, chestplate, leggings, and boots must be verified from the JAR item registry/models rather than guessed from filenames. Use Calamity Wiki images as a secondary visual reference. User asked to pull/use the JAR sprites; before distributing the original binary assets, verify reuse rights. If rights are not established, recreate the icons faithfully and say they are recreations rather than claiming the original sprites were copied.

### 4. User-provided armor screenshot
The user supplied a Minecraft-style display-room screenshot with five armor mannequins. The central gold/brass armor is circled in red and is the target visual reference for the armor correction.

Visible details of the circled armor:
- Compact, broad, heavily layered gold/brass silhouette.
- Tall central helmet crest/plume.
- Stepped helmet brow and cheek/side plates.
- Dark recessed face area with bright cyan/blue eye slits.
- Bright pale cyan/white chest focal detail.
- Chunky segmented shoulders, arms, waist, thighs and boots.
- Dark under-armor/joint gaps between plate sections.
- Warm gold, brass, ochre and pale-gold highlights with restrained cyan accents.
- Detailed Minecraft voxel construction; not smooth realistic armor or generic flat gold armor.

This is an observation from the screenshot. The set's exact identity must still be confirmed from the JAR before implementing. Do not silently assume the screenshot's set name.

### 5. JAR and Wiki reference requirements
- Use the actual JAR to confirm the correct armor registry entry, model/Geo, texture, glowmask/emissive map if present, and item sprites.
- Use Calamity Wiki pages/images to cross-check visual appearance, silhouette and armor details.
- Wiki imagery is a visual reference; verify licence before redistributing an image.
- Do not use a generic atlas or arbitrary trim as a substitute for properly mapped texture work.

## What happened in the repository

### Earlier Auric Tesla pass
A prior commit `8371eaa07a063d9d0dcf5f209b5e70db47bfa05b` was reported as adding generic Auric Tesla geometry details and a generated 128x128 texture atlas. The user said the armor was wrong. That pass must not be described as accepted or complete.

A rollback to the earlier commit `fe621232ad4b672b8acda1d1039861e4a2da9f07` was attempted but did not complete; no rollback commit was created in that attempt. Therefore, inspect current `main` before assuming the pass was reverted.

### Later inspection
During a subsequent session, the repository was inspected at commit `2f039beefad0a1ae987df0d53160f2c114afdfd3`. The inspected tree included:
- `assets/blockbench/auric_tesla/auric_tesla_armor.geo.json`
- `assets/blockbench/auric_tesla/auric_tesla_armor.png`
- `src/main/resources/assets/ashenremnants/geo/armor/auric_tesla_armor.geo.json`
- `src/main/resources/assets/ashenremnants/textures/armor/auric_tesla_armor.png`
- JAR/reference-path item sprite names `auric_tesla_royal_helm.png`, `auric_tesla_cuirass.png`, `auric_tesla_cuisses.png`, `auric_tesla_boots.png`
- JAR/reference-path Mars sprites `mars_visor.png`, `mars_engine.png`, `mars_leg_guards.png`, `mars_boosters.png`

The item sprites were visually inspected. The Auric Tesla reference Geo at `geo/item/armor/auric_tesla_armor.geo.json` was fetched and inspected. It contains named bones/components for:
- biped/head and armor head
- royal helm and plume
- mask, left/right mask parts, mask decoration and tilt
- body armor, cape, belt and belt segments
- chestplate and upper chestplate details
- right/left arm armor, pauldrons, pauldron decorations and segments
- gauntlets
- left/right leg armor and boots

This reference structure is much more detailed than a simple generic gold armor shape. Exact full JAR archive paths and any companion textures still need to be re-verified against the uploaded local JAR before implementation.

A Wiki lookup during the session indicated that Auric Tesla armor has multiple helmet variants. Treat that as a secondary reference and verify exact variants and names against the JAR.

## Current work status

### Armor correction — pending
- Target: the circled gold/brass armor in the user's screenshot.
- Required source: exact registered JAR armor identity, JAR Geo/model, texture atlas, glow/emissive data if any, and Wiki imagery as secondary reference.
- Required result: correct detailed Minecraft-style armor with matching silhouette, helmet, chest, shoulder, arm, waist, leg and boot parts and mapped texture.
- The previous generic detail/texture pass was rejected.
- No corrected armor implementation has been completed or validated in-game.

### Exo-Tech inventory icons — pending
- Target only: helmet, chestplate, leggings, boots inventory icons.
- Reference candidates: four Mars sprite assets listed above, with exact mapping to be confirmed from JAR registry/models.
- No icon replacement has been completed or validated in-game in the recent session.
- Exo-Tech 3D model must remain untouched.

### Spells — later
- Spells are deliberately after armor and the four Exo-Tech icons.
- When resumed, inspect JAR registry and exact spell metadata first. Remember the distinction previously found between registered spell entries and unregistered classes. Do not implement damaging combat behavior under the current teen safety restrictions; safe catalogues/metadata/visual presentation may be considered.

## Required next steps
1. Fetch the current GitHub `main` head and tree. Do not rely on old SHAs or assume rollback state.
2. Re-open the uploaded JAR and inspect the exact armor registry and item registry, the matching Geo/model, textures/glowmask, and four Mars sprite references. Capture exact archive paths and dimensions.
3. Identify which JAR armor set matches the user's circled screenshot. If it is not Auric Tesla, correct the target identity before editing.
4. Inspect current source/runtime geometry and texture files; compare them against the JAR reference and screenshot.
5. Correct armor geometry and texture together with valid UV mapping. Preserve source/runtime synchronization. Do not edit Exo-Tech model files.
6. Inspect the four Exo-Tech item registrations and verify the correct sprite-to-slot mapping. Change only those four inventory icons.
7. Use Calamity Wiki images as a visual cross-check, not as unlicensed distributable source art.
8. Validate JSON, texture dimensions, model UVs, resource paths, Gradle build, and in-game rendering when available.
9. Update progress, known issues, resume instructions, and a dated change note for each meaningful implementation commit.
10. Report exact files changed and clearly distinguish committed work, build validation, client testing, and in-game visual verification.

## Scope guard
Allowed: JAR/Wiki reference inspection, correction of the circled armor, exactly four Exo-Tech inventory icons, project notes and validation.

Forbidden without a new explicit user instruction: changing Exo-Tech 3D model/Geo/armor texture/renderer/animation; changing unrelated inventory icons; implementing unrelated accessories; inventing JAR content; claiming unverified work; redistributing protected JAR/Wiki assets without permission.
