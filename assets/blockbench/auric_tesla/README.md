# Auric Tesla armor — first model port

This is the first one-at-a-time armor model task for Ashen Remnants.

- `auric_tesla_armor.geo.json`: independently authored Bedrock/Blockbench-compatible articulated geometry draft.
- `auric_tesla_armor.png`: independently authored 128×128 pixel texture atlas.
- Visual reference checked against the Auric Tesla armor entries in the user-provided RoACW 1.2.4 archive.

**Status:** model/texture staging draft only. It is not wired into the Minecraft runtime renderer yet, and it has not been verified in-game. The geometry and UV layout need a Blockbench visual pass before runtime integration.

## Runtime integration preflight — 2026-12-21

The geometry currently has 13 bones, with six top-level body-part bones named `head`, `body`, `rightArm`, `leftArm`, `rightLeg`, and `leftLeg`. The existing Exo-Tech GeckoLib armor renderer's Mars geometry uses `bipedHead`, `bipedBody`, `bipedRightArm`, `bipedLeftArm`, `bipedRightLeg`, and `bipedLeftLeg` roots and corresponding armor bones. Do not wire this draft directly into that renderer pattern without a compatibility pass. Preserve the visible armor design and 128×128 texture while checking bone names, pivots, and per-slot geometry in Blockbench. The source JAR's Auric Tesla idle animation has no bone channels and is not a visible animation.

See `docs/change-notes/2026-12-21-auric-tesla-integration-preflight.md` for the source/project checks and decision.


## Runtime integration — 2026-12-21

The independent geometry is now connected through a separate runtime-adapted geometry file, `src/main/resources/assets/ashenremnants/geo/armor/auric_tesla_armor_runtime.geo.json`. The adapter uses GeckoLib's `biped*` root bones and `armor*` child bones while preserving the original cube transforms and UVs. The original Blockbench source file remains unchanged.

Four armor items, a material, renderer, creative-tab registration, item models, and localized names have been added. The armor is registered and can be selected from the creative tab in code, but survival progression/recipes, repair ingredient, dedicated inventory art, glow layer, and in-game validation remain outstanding. See `docs/change-notes/2026-12-21-auric-tesla-runtime-integration.md`.
