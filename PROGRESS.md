# PROGRESS

Status labels: Planned / Written (source only) / Compiled / Tested / Verified in-game.

The latest checked CI build for commit 158e57b5d1ddac3586239ca88c73d3535105ca28 succeeded. This confirms compilation and packaging for that commit only; it does not verify in-game behavior. See SOURCE_REFERENCE_MAP.md for the supplied visual/video references and the source-fidelity rules.

| Area | Status |
|---|---|
| Existing materials, armor, weapons, accessories and CI build | Previously compiled successfully |
| Boss registry (BossType), stages and prerequisites | Written; validation pending |
| World-wide boss defeat tracking (BossProgressData) and death hook | Written; validation pending |
| Generic summon item (BossSummonItem) | Written; no boss entities or summon items are registered yet |
| /ashenremnants bosses debug command | Written; validation pending |
| Boss entities, models, animations and AI | Planned |
| Remaining boss encounters | Planned |
| Exo-Tech armor set (4 pieces, stats, set bonus, original item icons + armor-layer textures) | Written (source only); not compiled or tested |
| Create Exo-Tech manufacturing chain (superheated mixing -> pressing -> sequenced-assembly circuit -> mechanical crafting) | Written (recipe JSON checked against Create source); not loaded in-game |
| Exo Discharge spell (Iron's Spells lightning school, scroll in creative tab) | Written against Iron's Spells v1.21.1-3.16.5 source; not compiled or tested |
| Remnants-inspired armor, Auric Tesla-style and Demonshade-style armor | Planned; source-reference audit recorded in SOURCE_REFERENCE_MAP.md; visual details still need transcription before implementation |
| Boss-material gating of Exo-Tech (needs the Exo boss) | Planned |
| Sounds, particles and boss bars | Planned |

## Source fidelity audit (2026-12-20)
- Added SOURCE_REFERENCE_MAP.md to record the four supplied image files and both video URLs, and to define a source-to-asset traceability rule.
- The two video URLs could not be retrieved by the available source viewer; no details from those clips are claimed or guessed.
- The uploaded images are conversation attachments and are not yet tracked in the repository. Their exact visual details must be transcribed before any source-matched model or texture is authored.
- No boss entity, boss model, animation, or armor feature is being marked complete by this documentation pass.

## Exo-Tech test checklist (first in-game pass)
1. Build passes in CI (fix any API errors first).
2. Creative tab: Exo items + 5 Exo Discharge scrolls exist; armor renders with the exo_tech layer textures.
3. Survival chain: Create superheated mix (2 brass + ash ingot + iron) -> 2 Exo Alloy; press -> Exo Plating; brass plate + 2 loops (electron tube, redstone, press) -> Exo Circuit; mechanical crafter -> armor pieces.
4. Full set: +10% spell power, +10% cooldown reduction, +10% move speed, 50% fall damage; Exo Discharge does +25%.
5. Cast Exo Discharge from a scroll; check mana, cooldown, damage, slow effect.

## Next
1. Run the GitHub Actions build and fix any API or compile errors introduced by this foundation.
2. Register boss summon items only after their entity types exist.
3. Implement the first encounter end-to-end, including entity, model, animation, AI, drops and summoning.
4. Reuse the verified implementation pattern for the remaining encounters.
