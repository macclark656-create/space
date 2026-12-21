# Accessory usability and project freshness

Date: 2026-12-20

## Implemented
- Added an accessory tooltip explaining that the item must be equipped in a compatible Accessories slot.
- Added a localized summary showing how many attribute effects the accessory provides.
- Copied the modifier list defensively when an accessory is constructed.
- Kept attribute application inside the Accessories dynamic-modifier hook; the tooltip does not grant or alter stats.

## Freshness rule for ongoing work
Keep project information current whenever implementation changes:
1. Update `PROGRESS.md` when a feature changes state, a commit lands, or CI/in-game verification changes.
2. Update `KNOWN_ISSUES.md` when an issue is fixed, discovered, or its verification status changes.
3. Add one dated file under `docs/change-notes/` for each meaningful code, asset, recipe, configuration, or gameplay change.
4. Record exact commit SHA and CI run/result where available. Separate resource validation, successful compilation/package, client startup, dedicated-server startup, and in-game verification; never collapse them into a generic "tested" claim.
5. Re-check repository files and current GitHub Actions state before continuing after a pause. Do not rely on stale notes when current source or CI disagrees.
6. Keep the notes concise and update old statements that are now false rather than appending contradictory status.

## Scope and next work
- Continue with remaining armor model/animation work only where the approved mapping and distributable asset rights are clear.
- The supplied RoACW JAR is marked All Rights Reserved; use it as a local reference, not as a source for redistributable copied assets.
- Continue spell visuals/animation and accessory functionality without expanding prohibited weapon features.
- Auric Tesla's supplied source animation file was inspected and contains only an empty looping idle entry; do not claim it animates any bones. Any additional motion must be authored independently against verified geometry bone names.
- Build and client rendering still need CI/runtime verification after these changes.
