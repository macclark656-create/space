# Auric Tesla verification checkpoint — 2026-12-24

## Repository and CI
- Branch: `main`.
- Starting checkpoint: `54977757a04872f020a1c59458d1e9a9838882d4`.
- CI #826, run ID `51626899925`, completed successfully for that checkpoint. Resource validation and Gradle JAR build passed. This does not prove runtime behavior.

## Dart source review
- Reviewed `GodKillerDartEntity.java`, `ArmorAbilityHandler.java`, `GodKillerDartModel.java`, `GodKillerDartClient.java`, and `ModGodKillerDarts.java`.
- Eight darts are spawned per Dash. Initial target search is for alive, visible, non-allied Monsters within a true 24-block radius.
- Server-side homing starts after six ticks; UUID target lookup, target validity/alliance checks, five-tick reacquisition, growing 10-to-40-block radius, speed-preserving steering, and the 14-degree steering cap are present.
- A 1.2-block proximity check and Arrow collision path perform server-side 8.0 damage and discard the dart after impact. Electric trail and impact particles are server-sent. Vanilla entity tracking is configured with one-tick updates.
- Proximity query uses LivingEntity whereas acquisition uses Monster. This difference is recorded for evidence comparison, not changed without source proof.
- Client model/renderer registration is behind a Dist.CLIENT mod-bus subscriber. Build success does not replace a dedicated-server runtime test.

## God Slayer Inferno
- Status: UNVERIFIED / NOT IMPLEMENTED.
- Current audit evidence supports only a 100-tick duration. This checkpoint did not perform a fresh authorized method-level inspection of the reference JAR. Trigger, direct-hit/proximity-hit coverage, effect payload, damage/attribute behavior, stacking/refresh, and client visuals remain unknown. No speculative effect was added.

## Revive
- Source confirms chestplate-only trigger, 10 health restored, 300-tick Auric Charge, and 6,300-player-tick total lockout.
- Remaining ticks are stored in player persistent data, decremented on PlayerTickEvent.Post, and copied by PlayerEvent.Clone. Offline time does not consume the counter.
- A separate five-minute Exhaustion status effect/icon is not implemented. The timer represents total lockout only; its existence does not establish the missing effect's mechanics.
- The Gradle test source set was previously reported as NO-SOURCE; focused automated persistence tests were not available in this project checkpoint.

## Armor presentation and progression
- Runtime geometry is 41 bones / 74 cubes at 256x256; four individual inventory icons, 256x256 armor texture, cyan glow mask, renderer, and looping idle animation are present.
- Fit, front/side/back alignment, glow output, animation playback, and cape presentation remain in-game UNVERIFIED. The active geometry includes a cape. Issue #3 does not explicitly require capeless selection, so no switch was invented.
- Four Auric armor-piece recipes remain MISSING. Only `auric_codex.json` was found by the Auric recipe audit. Repair ingredient remains `Ingredient.EMPTY`; no Cataclysm dependencies or progression IDs were guessed.

## Scope
- No gameplay source code changed in this checkpoint.
- Preserve all existing content. Accessories remain paused. Do not begin Earthen Paladin before Auric Tesla is actually closed.
- Issue #3's armor order and the session's instruction that Catastrophe/Cataclysm/Demonshade be the final three conflict; do not reorder until the owner clarifies.


## Asset-path clarification — 2026-12-24

- A capeless Auric geometry file exists at the repository-root path `geo/item/armor/auric_tesla_armor_capeless.geo.json` and parses as 40 bones / 73 cubes. It is not in the active `src/main/resources/assets/ashenremnants/geo/armor/` runtime resource path. The active renderer selects `auric_tesla_armor_runtime.geo.json` (41 bones / 74 cubes), which includes the `cape` and `nutCape` bones. No runtime capeless switch is wired. Issue #3 does not expressly require capeless presentation; do not copy the root-level geometry into runtime resources or add a switch without confirming the intended use/authorization.
- A root-level `mob_effect/auric_exhaustion.png` file also exists, but it is not under the active Ashen Remnants resource namespace. `ModEffects` has no Auric Exhaustion registration or effect class. This does not establish that the icon is an authorized Ashen Remnants asset or that the missing effect's mechanics are known. Do not wire it in speculatively.
- No `src/test` or test directory exists in the current repository tree; the relevant workflow does not provide focused automated behavior coverage for revive persistence.
