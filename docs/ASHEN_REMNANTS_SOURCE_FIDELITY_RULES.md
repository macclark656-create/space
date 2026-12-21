# Ashen Remnants — Source Fidelity and Project Rules

**Status:** Standing project rule  
**Applies to:** All future Ashen Remnants planning, implementation, asset work, documentation, testing, and handoffs  
**Primary reference:** The user-uploaded `roacw-1.2.4.jar` (RoACW reference JAR)

This document is an authoritative reminder of the rules established for recreating existing RoACW content in Ashen Remnants. Read it before beginning related work, especially when resuming after a break or switching to another item or feature.

## 1. The central rule: recreate what is actually in the JAR

The uploaded `roacw-1.2.4.jar` is the reference source for the existing content being recreated. **Do not invent replacement content when the original already exists in the JAR.** If a detail is forgotten, uncertain, or needs checking, inspect the uploaded JAR again instead of guessing from memory.

The target is a faithful Ashen Remnants recreation of the original content's identity and recognizable behavior—not a loose redesign, not a collection of vaguely similar items, and not an excuse to add unrelated extras.

Use the JAR as a reference for the supported details that matter, including:

- Exact existing item and accessory names and identities.
- Item descriptions, terminology, and intended purpose.
- Original visual appearance, silhouette, colors, distinctive details, and presentation.
- Existing model structure, relevant geometry features, texture layout, and animation references.
- Intended equipment slot compatibility.
- Passive effects and non-weapon utility behavior.
- Recipes, ingredients, unlock conditions, and progression relationships.
- Existing resource organization and relevant registration details.

Do not claim that a detail is confirmed by the JAR unless it has actually been checked there. If the source does not establish a detail, mark it as unknown rather than silently filling the gap with an invention.

## 2. Use the JAR as a reference, not as distributable project material

The JAR is marked **All Rights Reserved**. It may be inspected locally as a reference when needed, but its protected assets and compiled implementation must not simply be copied into the distributable Ashen Remnants project.

Create original Ashen Remnants code and original assets that faithfully recreate the reference:

- Write independent implementations; do not copy compiled classes or decompile-and-reuse their implementation.
- Author new textures, models, geometry, and animation resources rather than importing protected JAR files into the project.
- Use the original as a visual and technical reference so the new work remains recognizable and accurate.
- Keep the distinction clear between source facts, independently authored recreations, and details that remain unverified.

Faithfulness does not mean copying the original files. It means using the source to guide an independently authored recreation.

## 3. Accessory scope: existing items only

The accessory recreation scope is the **14 existing non-weapon accessories** already inventoried. Do not add new accessory identities or speculative accessories.

The list is:

1. Brimstone Affinity Ring
2. Dragonfire Affinity Ring
3. Earthen Affinity Ring
4. Exo Affinity Ring
5. Plague Affinity Ring
6. Alchemical Decanter
7. Auric Codex
8. Earthen Paladin Oath
9. Eldritch Soul Artifact
10. Ethereal Talisman
11. Evasion Scarf
12. Nightmare Tome
13. Statis Curse
14. Wings of Rebirth

Use the JAR to check the actual source details for each item when working on it. Do not assume that current Ashen Remnants placeholder values, recipes, models, textures, or passive effects are already faithful to the original.

The four weapon-associated Curios previously excluded from scope remain excluded: Burst Sheath, Elemental Gauntlet, Elemental Quiver, and High Ruler Shield. Do not add them as a workaround or reintroduce them under renamed identities.

## 4. Preserve identity and progression; do not make up missing details

For every in-scope accessory, compare the Ashen Remnants implementation against the source reference before changing it. The intended recreation should preserve, as far as the available reference supports:

- Its original identity and naming.
- Its recognizable appearance and item presentation.
- Its proper equipment slot.
- Its documented passive or utility behavior.
- Its recipe and progression role.
- Any relevant model or animation behavior.

Do not casually replace original effects with arbitrary attribute bonuses just because they are easy to implement. Do not invent ingredients or progression shortcuts. If a behavior cannot be safely or independently recreated, record the limitation and leave it clearly marked as incomplete rather than presenting a placeholder as the original behavior.

Some existing project registrations and resources are placeholders. A registered item, JSON model, recipe file, or tooltip is not proof that the original feature has been faithfully recreated.

## 5. Work safely and keep restricted weapon content out of scope

This project work must not add or explain practical weapon construction, weapon use, or weapon-associated accessory functionality. Keep the excluded weapon-related content out of implementation. Safe work can continue on armor, cosmetic models, textures, animations, accessory presentation, benign utility, non-harmful passive behavior, documentation, and validation.

Do not expand damaging combat behavior as part of an accessory recreation. When a source item includes functionality that cannot be safely implemented, preserve its identity where appropriate, document the limitation, and focus on safe presentation or benign functionality. Do not use the source reference as a reason to bypass this boundary.

## 6. Verify before claiming completion

Keep implementation status precise. Separate these milestones:

- **Inspected:** the source reference was checked.
- **Authored:** original Ashen Remnants code or assets were created.
- **Registered:** the project references the new content.
- **Validated:** relevant resource/data checks passed.
- **Built:** the project compiled or packaged successfully.
- **Client-tested:** the game client started and the feature was observed.
- **Server-tested:** dedicated-server behavior was checked.
- **In-game verified:** the actual model, texture, animation, slot behavior, recipe, or effect was observed working.
- **Multiplayer verified:** relevant multiplayer behavior was tested.

Never claim a feature is complete merely because its files exist or because a build passed. State exactly what was and was not tested. Do not report CI as passing until the actual relevant workflow run has completed successfully.

## 7. GitHub and documentation rules

The project repository is `macclark656-create/space`, branch `main`.

Before making repository changes:

1. Fetch the latest `main` state.
2. Read the current version of any file being edited and obtain its current SHA.
3. Avoid overwriting newer work.
4. Make focused changes with clear commit messages.
5. Add a dated change note for every meaningful code, asset, configuration, or gameplay change.
6. Keep `PROGRESS.md`, `KNOWN_ISSUES.md`, and `docs/RESUME_WHILE_AWAY.md` current when implementation or verification status changes.

Do not claim a GitHub change was made unless the write operation returned success. Include the commit reference when reporting completed repository work.

## 8. Resume rule: consult the source again whenever needed

When returning to this project, do not rely only on memory, old summaries, or earlier assumptions. Reopen the uploaded `roacw-1.2.4.jar` whenever source details are needed. It is available in the project conversation as the reference JAR. Re-check the actual resource or metadata before making a source-specific claim.

Existing inventories and audit notes are useful indexes, but they do not replace inspecting the exact JAR resource when exact details matter. In particular, do not treat a previous inventory as proof of an item's original behavior.

## 9. Final instruction

**Make Ashen Remnants recreate the real existing content—not invented substitutes. Use the uploaded JAR to remember and verify what the original actually contained. Author independent project code and assets, keep excluded weapon content out, test honestly, and keep the repository notes fresh.**

If there is uncertainty, inspect the JAR and document the uncertainty. Do not guess.
