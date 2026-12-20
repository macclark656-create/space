# PROGRESS

Status labels: Planned / Written (source only) / Compiled / Tested / Verified in-game.

The existing repository previously produced a successful CI build. The foundation files in this commit are newly added and have not yet been compiled or tested in-game.

| Area | Status |
|---|---|
| Existing materials, armor, weapons, accessories and CI build | Previously compiled successfully |
| Boss registry (BossType), stages and prerequisites | Written; validation pending |
| World-wide boss defeat tracking (BossProgressData) and death hook | Written; validation pending |
| Generic summon item (BossSummonItem) | Written; no boss entities or summon items are registered yet |
| /ashenremnants bosses debug command | Written; validation pending |
| Boss entities, models, animations and AI | Planned |
| Remaining boss encounters | Planned |
| Remnants-inspired armor, Auric Tesla, Demonshade and Exo-Tech | Planned |
| Create Exo-Tech manufacturing | Planned |
| Iron's Spells materials/spells integration | Planned |
| Sounds, particles and boss bars | Planned |

## Next
1. Run the GitHub Actions build and fix any API or compile errors introduced by this foundation.
2. Register boss summon items only after their entity types exist.
3. Implement the first encounter end-to-end, including entity, model, animation, AI, drops and summoning.
4. Reuse the verified implementation pattern for the remaining encounters.
