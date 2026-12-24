# Auric Tesla recipe investigation and CI #844

Date: 2026-12-24

## Build result

- Workflow run: #844
- Actions run ID: 51628051069
- Commit tested: d4d47d810d5b2b1ddb07eb9f75b7d8660d701b74
- Result: SUCCESS.
- Resource validation: passed.
- Gradle JAR build/package: passed.
- Remaining workflow audit/export/upload steps: completed successfully.
- No failure logs were generated. Build success is not Minecraft client, multiplayer, or dedicated-server verification.

## Auric inventory and recipes

- ModItems registers Auric Tesla helmet, chestplate, leggings, boots, and Auric Codex.
- No Auric ingot, ore, raw Auric material, or Auric boss-drop item is registered in ModItems.
- Only auric_codex.json exists among Auric-named recipes. Four armor-piece recipes are missing.
- ModArmorMaterials.AURIC_TESLA uses Ingredient.EMPTY; the repair ingredient is missing.
- Exact reference recipe ingredients and repair dependency were not verified through an authorized reference-inspection method. No Exo material/core or other substitute was guessed.

## Presentation

- Active renderer uses runtime geometry with 41 bones / 74 cubes, the Auric armor texture, the idle animation, and AutoGlowingGeoLayer.
- Source wiring is confirmed. Alignment, front/side/back appearance, glow output, animation playback, and cape behavior remain unverified in a running Minecraft client.
- The capeless root-level geometry is not an approved runtime option established by Issue #3; no toggle was added.

## Remaining unknowns

- God Slayer Inferno: only 100-tick duration is known.
- Dart target parity: Monster acquisition versus LivingEntity proximity/collision remains unresolved without reference evidence.
- Auric Exhaustion: mechanics and root icon authorization remain unresolved; no effect was registered.
- Auric Tesla remains unfinished; do not start Earthen Paladin.
