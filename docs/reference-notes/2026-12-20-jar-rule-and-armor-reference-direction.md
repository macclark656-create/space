# JAR Rule and Armor Reference Direction
Date: 2026-12-20
Repository: macclark656-create/space
Branch: main
Target: Minecraft 1.21.1 / NeoForge 21.1.266 / Java 21

## 1. Non-negotiable JAR rule

The uploaded `roacw-1.2.4.jar` is the reference source of truth for the RoACW content being integrated. Before adding, changing, recreating, or documenting an item, armor piece, spell, or asset:

1. Inspect the actual JAR first. Do not rely on memory, guesses, filenames from unrelated versions, or assumed wiki descriptions.
2. Verify the exact registered item/spell identifier and display name from registry code/resources. A class or asset existing in the archive does not prove it is registered or available in-game.
3. Inspect the actual model JSON/Geo, texture, sprite, language entry, and other relevant metadata that exist in the JAR. Record which parts were verified.
4. Preserve exact names, design identity, visual motifs, palette, and known details. Do not invent substitute names, replacement concepts, or unsupported content.
5. Compare against the current GitHub project before changing anything. Reuse correct existing work; do not duplicate registrations, models, textures, or icons.
6. Never claim that an asset or feature exists unless it was checked. Clearly distinguish verified JAR content, current project content, proposed work, and tested in-game behavior.
7. Treat the JAR as reference material, not permission to redistribute its protected assets. Do not bulk-copy its textures/models into the distributable mod unless the rights holder has granted permission. Where direct reuse is not permitted, create an original implementation faithful to the verified reference, and disclose that it is a recreation rather than the original sprite.
8. For every binary asset, confirm dimensions, file format, UV/atlas mapping, and actual in-game purpose before replacing it. Do not replace an armor texture with generic swatches or add decorative cubes without checking how they map to the reference geometry.
9. Keep an audit trail: list the exact JAR paths/classes inspected, exact project files compared, and validation performed. If not verified, say so.

## 2. User-provided armor screenshot: visual target

The screenshot supplied on 2026-12-20 shows five Minecraft-style armor mannequins on display stands in a bright tiled room. The central gold/brass armor is circled in red and is the primary visual target for the current armor correction. The other displayed sets provide context for the intended level of detail, silhouette variety, and cohesive Minecraft voxel presentation.

The circled set's visible characteristics:
- Compact, broad-shouldered, heavily layered gold/brass plate silhouette.
- Tall central helmet crest/plume-like fin with a strong vertical profile.
- Broad stepped helmet brow and cheek/side plates.
- Dark recessed face opening with bright cyan/blue eye slits.
- Strong chest focal feature with a pale cyan/white central highlight.
- Segmented shoulder, upper-arm, forearm, waist, thigh, and boot plates.
- Dark under-armor/joint gaps to separate overlapping armor plates.
- Warm gold, brass, ochre and pale-gold highlights; restrained cool cyan accents.
- Chunky Minecraft-style 3D geometry, readable at player scale; not smooth realistic metal and not generic flat gold armor.

This is a visual reference description, not a claim that every detail or exact item name has been confirmed from the JAR. Confirm the set identity and exact component design against the JAR before authoring. If this screenshot is intended as the Auric Tesla set, match the circled set as the target for that set; do not silently reinterpret it as a different armor family.

## 3. Corrections from the conversation

- User explicitly said the Exo-Tech 3D model is good. Do not modify its Geo/model, geometry, armor texture, renderer, animation, or other 3D presentation. Exo-Tech is off-limits except for its four inventory/item icons.
- The only permitted Exo-Tech icon targets are helmet, chestplate, leggings, and boots. No other Exo-Tech assets should be changed.
- For those four Exo-Tech inventory icons, inspect the JAR sprites and models first. The following JAR sprite names were identified in the prior archive inspection and must be re-verified against the actual archive paths before use: `mars_visor.png`, `mars_engine.png`, `mars_leg_guards.png`, and `mars_boosters.png`. Establish the correct mapping from each sprite to the four item icons; do not guess based only on similar names.
- User asked that Calamity Wiki images be used as visual references for armor and icons. Use relevant Wiki pages/images to understand appearance and details, but verify whether an image is licensed for redistribution before copying it. If reuse rights are not clear, use it as a visual reference and create a faithful original asset. Never claim an image was pulled from the Wiki/JAR if it was actually redrawn.
- User wants the armor corrected because the prior Auric Tesla pass added generic trim and a generated atlas that did not match the supplied reference. The prior pass must not be described as complete or correct.
- The current repository was previously reported at commit `8371eaa07a063d9d0dcf5f209b5e70db47bfa05b`. The failed rollback attempt did not create a commit. Therefore, inspect current `main` and explicitly compare the Auric Tesla files with the pre-pass versions before deciding whether to revert. Do not assume a rollback has happened.
- Priority order stated by user: armor correction first; then the four Exo-Tech inventory icons; spells after that. Do not expand the icon scope to unrelated inventory items.
- User expects real implementation and commits, not only planning. Keep project notes updated with each meaningful change, and do not claim completion before the files are actually changed and validated.

## 4. Required implementation workflow

### Armor correction
1. Inspect the exact JAR armor registry and determine which set the circled screenshot represents.
2. Inspect its JAR model/Geo, texture atlas, glow/emissive map if present, and armor item registrations. Record exact paths and dimensions.
3. Inspect the Calamity Wiki armor reference images for the same set and compare silhouette, helmet crest, layered plate layout, palette, and distinctive accents.
4. Inspect current GitHub source Geo, runtime Geo, texture, renderer, and item model/texture. Compare with the JAR and screenshot before changing anything.
5. Correct the actual model and UV-mapped texture together. Preserve the Minecraft-style chunky silhouette and exact set identity. Do not add generic decorative cubes or paint arbitrary swatches as a substitute for a mapped armor texture.
6. Keep source/Blockbench and runtime copies synchronized where the project requires both.
7. Preview the model/texture and validate JSON, texture dimensions, UV ranges, and resource paths. Build and test in-game where possible.

### Four Exo-Tech inventory icons only
1. Leave all Exo-Tech 3D model files untouched.
2. Inspect the four item registrations and current item model/texture files.
3. Verify the four relevant JAR sprite assets and map each one to helmet, chestplate, leggings, and boots using the JAR item registry/models rather than assumptions.
4. Inspect the relevant Calamity Wiki images as a secondary visual cross-check.
5. Replace only the four icon texture/model references necessary for the inventory icons. Preserve item IDs and behavior. Do not change armor Geo, armor texture, renderer, or animation.
6. Confirm all four icons render in inventory at the expected scale and remain distinct.

## 5. Validation and reporting

For each change, report:
- Exact files changed.
- Exact JAR registry/classes/assets inspected.
- Whether the icon is the original JAR/Wiki asset or an original recreation.
- Whether the source and runtime files agree.
- JSON/resource validation results.
- Gradle build status.
- Client startup/in-game visual status.
- Any remaining issue.

Do not equate "file added" or "resource registered" with "feature works in game." Do not report a successful build or rendering check unless it actually ran and passed.

## 6. Scope guard

Allowed: reference inspection, armor geometry/texture correction, four Exo-Tech inventory icons, documentation, safe non-weapon inventory assets when separately authorized, validation.

Out of scope unless the user explicitly changes scope: Exo-Tech 3D model changes; all other Exo-Tech assets; unrelated inventory icons; accessories that are paused; weapon implementation; unverified or invented JAR content; wholesale copying of protected JAR/Wiki assets without permission.
