# Auric Tesla animation bone validation — 2026-12-24

## Change

Extended `scripts/validate_resources.py` so CI checks the bone-channel names in the active Auric Tesla idle animation against the bone names in `auric_tesla_armor_runtime.geo.json`. This catches animation/model mismatches that JSON syntax and geometry hierarchy validation cannot detect.

## Source audit

- Runtime renderer selects `geo/armor/auric_tesla_armor_runtime.geo.json`, `textures/armor/auric_tesla_armor.png`, and `animations/auric_tesla_armor.animation.json`.
- Runtime geometry contains 41 uniquely named bones.
- The active idle animation targets `maskDecor`, `pauldronDecorTilt`, and `pauldronDecorTilt2`; all three names exist in the runtime geometry.
- The separate `animations/armor/auric_tesla_detail.animation.json` targets `visor`, which does not exist in the selected runtime geometry. No active renderer reference to that detail animation was found. It remains unbound; do not treat it as the active animation or silently remap it.

## Verification

- Source inspection and JSON parsing: performed for the active renderer, runtime geometry, and both Auric animation resources.
- Local execution of the repository validation script: not performed in this environment.
- CI for validation change commit `e1b29b81a07f52ffcab4ac9be68e44e0f11519c8`: no run had appeared at the time of this note.
- Minecraft client, dedicated-server, and multiplayer tests: not performed.

## Scope

No gameplay, combat, weapon, projectile, recipe, dependency, or material progression changes. Auric Tesla remains incomplete pending visual/runtime checks and owner decisions on blocked crafting/repair requirements. Earthen Paladin remains gated until Auric Tesla is complete.
