# Inventory icon resource repair — 2026-12-21

## Changes
- Added the 20 PNG assets shown in the user's uploaded contact sheet to `src/main/resources/assets/ashenremnants/textures/item/` by reusing their existing repository Git blobs.
- Updated the matching item models to reference local `ashenremnants:item/...` textures instead of `roacw:` paths.
- This fixes the packaging/path issue without changing registry IDs or recipes.

## Protected from changes
- Armor inventory icons and all four Auric Tesla armor inventory icons/models were not modified.
- Exo-Tech wearable geometry, textures, and renderer were not modified.
- Exo Mechs Core remains linked to the Exo Prism sprite.

## Verification
- Source/resource paths committed; CI build and in-game rendering still need verification.
