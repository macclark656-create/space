# Ashen Remnants — Reference JAR Work List

Last audited: 2026-12-23  
Reference: owner-supplied `roacw-1.2.4.jar`  
Repository: `macclark656-create/space`, branch `main`

## Owner-approved order

Do not change this order. Finish the first five sets before starting the final five. The final five must be completed in this exact sequence:

1. Auric Tesla
2. Earthen Paladin
3. Plaguebringer
4. Arsenal T1
5. Mars / Exo-Tech
6. Fearmonger
7. Distorted Envoy
8. Catastrophe
9. Cataclysm
10. Demonshade

**Catastrophe, Cataclysm, and Demonshade are the final three armor sets.** Do not start their implementation before Fearmonger and Distorted Envoy are finished. The final-five schedule is an owner instruction; it does not mean those sets are unimportant or removed.

Accessories remain paused. Do not expand accessory work.

## Reference and implementation rules

- Use the JAR as a behavioral and visual reference, not as distributable source code or asset material. The JAR declares All Rights Reserved.
- Author original Ashen Remnants code, models, textures, icons, animations, and effects. Use reference inspection to establish behavior and visual direction only.
- Treat compiled constants as the implementation baseline when a tooltip conflicts with the compiled class. Document the mismatch.
- Never invent an armor ability when no source behavior is found. Record it as unconfirmed or blocked pending another owner-approved reference.
- Validate server behavior, client rendering, dedicated-server startup, and multiplayer separately. A successful Gradle/CI build is not an in-game test.

## 1. Auric Tesla — current priority

### Reference behavior

- Revive is triggered by the Auric Tesla chestplate alone; it restores 10 health (5 hearts), applies Auric Charge for 15 seconds, then applies 5 minutes of exhaustion. Effective time until the next revive is about 5 minutes 15 seconds.
- Auric Charge at amplifier 0: +50% armor, +50% armor toughness, +25% movement speed, +20% spell resistance, +5 attack damage, +10% spell power, and 2 health regeneration every 40 ticks.
- Dash requires all four armor pieces. Compiled cooldown is 600 ticks (30 seconds), despite the tooltip saying 1 minute.
- Dash creates a forward burst with a 4.0 velocity magnitude, a forward hit area, 30 damage, 1.2 knockback, and healing based on 10 health plus 20% of damage dealt.
- Eight God Killer Darts launch from a ring behind the wearer. Reference dart constants: 8 damage, 1.4 launch speed, 24-block initial target search, 6-tick homing delay, up to 14 degrees of steering per tick, 200-tick maximum life, 1.2-block proximity-hit radius, and a 100-tick no-target maximum. Retargeting begins at 10 blocks, grows by 6 blocks per second, caps at 40 blocks, and checks every 5 ticks. The reference dart also applies God Slayer Inferno for 100 ticks.

### Current project state

- Four armor items, material, renderer, runtime geometry, and Auric Charge/revive/dash code exist.
- The current dart implementation is a vanilla Arrow approximation, not the reference custom entity.
- The independent 13-bone/19-cube model and 128×128 texture are still draft art; inventory icons and final presentation need work.

### Work to do

- [ ] Correct dash healing to use the actual damage dealt per successful hit: 10 health plus 20% of that damage. Do not use a fixed 16-health amount for every hit.
- [ ] Implement an original custom God Killer Dart entity with server-authoritative target selection, homing, proximity-hit behavior, lifetime, damage, and the reference status effect. Do not copy the JAR class or assets.
- [ ] Create original dart geometry, texture, trail, impact visuals, and renderer.
- [ ] Verify the 8-dart ring spawn position, target selection, no-target behavior, and all cooldowns.
- [ ] Finish the armor model and texture beyond the current blockout/swatches; create four distinct inventory icons and final glow treatment.
- [ ] Confirm the caped/capeless presentation and connect any approved animation.
- [ ] Add survival recipes and repair progression only after confirming valid project dependencies. The reference recipes depend on Cataclysm content, so do not introduce unresolved recipe IDs or start the Cataclysm armor early.
- [ ] Test revive, exhaustion, charge attributes, dash, dart targeting, death/relog behavior, client rendering, and multiplayer.

## 2. Earthen Paladin

### Reference behavior

- Full four-piece set required.
- Compiled cooldown: 1,200 ticks (60 seconds); active duration: 300 ticks (15 seconds); radius: 10 blocks.
- Wearer receives +50% armor and toughness and -30% movement speed.
- Nearby non-spectator players other than the wearer receive +25% armor and toughness. The reference filter does not require Minecraft team membership.

### Current project state

- Full-set B activation, self/nearby-player effects, and ability tooltip exist in source.

### Work to do

- [ ] Verify exact attribute modifiers and that all temporary modifiers are removed at expiry, armor removal, death, logout, and dimension change.
- [ ] Make tooltip wording accurate: nearby eligible players, not only formal team allies.
- [ ] Finish/verify pulse particles, activation feedback, and effect visibility.
- [ ] Validate the four-piece model, texture, glow mask, inventory icons, and armor alignment in-game.
- [ ] Verify recipes, repair material, and progression.
- [ ] Test single-player, dedicated server, and multiplayer recipient filtering.

## 3. Plaguebringer

### Reference behavior

- Full four-piece set required.
- Compiled jet-boost duration: 400 ticks (20 seconds); cooldown: 1,800 ticks (90 seconds). Tooltip text says 5 minutes, so the compiled 90-second value is the baseline.
- Spawns 1–3 custom Plague Bee entities every 100 ticks (5 seconds), from around the wearer, selecting targets within 24 blocks.
- The reference has a client-side jetpack controller with directional ascent/descent/forward/strafe control and a dedicated visual-effects system, including canister-position sampling and flight presentation.

### Current project state

- N activation, bounded flight, cooldown, timed support-wave scheduling, and a temporary vanilla Bee approximation exist.
- The current bee approximation is not the reference custom Plague Bee entity.
- Dedicated jet booster and canister visuals are still outstanding.

### Work to do

- [ ] Replace vanilla Bee stand-ins with an original custom Plague Bee projectile/entity and server-authoritative targeting.
- [ ] Recreate the reference wave cadence, 1–3 count, spawn radius, and 24-block target-search behavior.
- [ ] Add original Plague Bee model, texture, renderer, trail/impact visuals, and animation.
- [ ] Implement/validate directional jetpack movement rather than relying only on generic creative-flight permission.
- [ ] Add original booster/canister flame, particle, glow, HUD/status, and flight feedback.
- [ ] Preserve other flight sources; clean up only permission granted by this ability.
- [ ] Validate timer/cooldown persistence and cleanup on armor removal, death, respawn, logout, and dimension changes.
- [ ] Validate the full Plaguebringer armor model, texture, glow mask, icons, and alignment.
- [ ] Test single-player, dedicated server, and multiplayer.

## 4. Arsenal T1

### Reference findings

- Four-piece armor item/model/renderer resources exist, including primary and alternate geometry.
- The armor description says it lets the wearer use Arsenal weapons without shocking themselves.
- The inspected JAR did not reveal a clearly identifiable shock status effect or dedicated Arsenal shock handler. Do not replace this missing behavior with broad damage or status immunity.

### Current project state

- Armor registration and visual resources exist in the project; the exact current presentation and source mapping still need a focused audit.

### Work to do

- [ ] Compare primary and alternate geometry and determine which is the approved intended version.
- [ ] Finish original geometry/texture adaptation, glow mask, four inventory icons, renderer, and equipped alignment.
- [ ] Inspect relevant Arsenal weapon classes and damage/effect registrations for a concrete self-shock source.
- [ ] If a precise shock effect is found, implement only protection against that effect while the intended armor condition is met.
- [ ] If no precise source is found, leave shock protection explicitly blocked and document the limitation. Do not add generic immunity.
- [ ] Verify armor stats, repair/progression, tooltips, client rendering, and multiplayer.

## 5. Mars / Exo-Tech

### Reference findings

- Mars tooltip advertises creative flight; Ashen Remnants intentionally uses the owner-approved bounded adaptation: 60 seconds flight followed by 60 seconds recharge.
- Mars Arsenal activation summons two separate cannons. The reference missile interval constant is 140 ticks. It has owner tracking and cleanup/resynchronization paths for dimension changes, respawn, and logout.
- The reference cannon renderers use separate models, animations, glow, and outline layers.

### Current project state

- Four-piece Exo-Tech passive effects, bounded flight timer, cannon entities, activation/session code, input, target selection, and client renderers exist in the project.
- The user has previously reported cannon visibility/orientation and lock-on usability problems. These are not considered resolved until tested in-game.

### Work to do

- [ ] Verify the 60-second flight window and 60-second recharge, including reconnect, death, dimension changes, and preserving unrelated flight permission.
- [ ] Verify both cannons rotate with the complete player look direction, including pitch and 360-degree yaw.
- [ ] Fix cannon placement/scale/offset so neither cannon blocks the player's view while looking left, right, up, or down.
- [ ] Verify manual target selection, lock/unlock feedback, target validation, range, line of sight, and target synchronization.
- [ ] Verify each cannon's distinct behavior, animations, cooldowns, and the reference 140-tick missile cadence where applicable.
- [ ] Verify owner/session cleanup on armor removal, death, logout, dimension changes, respawn, and server shutdown.
- [ ] Finish equipped armor model/texture/glow/animation and four inventory icons.
- [ ] Validate all four passive piece effects and the full-set cannon/flight requirements.
- [ ] Test client rendering, dedicated server, and multiplayer. Do not mark the previous camera/lock-on reports resolved without user-visible testing.

## 6. Fearmonger — final-five phase, first

### Reference findings

- The JAR contains four armor item classes plus model, layer, renderer, geometry, and texture resources.
- The chestplate description uses flavor text about bringing strength in numbers; no confirmed separate full-set armor ability or activation handler was found.

### Work to do — only after sets 1–5 are complete

- [ ] Audit existing project item registrations, material/stats, geometry, texture, glow, icons, and renderer.
- [ ] Compare the reference silhouette and piece layout, then create/finish original Ashen Remnants assets.
- [ ] Verify whether any actual passive/set behavior exists; do not infer an ability from flavor text.
- [ ] Finish recipes/repair progression, tooltips, and all four inventory icons.
- [ ] Validate equipped fit, animation, glow, client startup, and multiplayer.

## 7. Distorted Envoy — final-five phase, second

### Reference findings

- The JAR contains armor item, model, renderer, geometry, texture, and an armor animation resource.
- No confirmed separate full-set ability or activation handler was identified.

### Work to do — only after Fearmonger is complete

- [ ] Audit current project registration, material/stats, geometry, texture, animation, icons, and renderer.
- [ ] Create/finish original assets based on the approved visual reference; do not copy JAR assets.
- [ ] Inspect the source animation for intended motion and recreate it independently if useful.
- [ ] Verify whether any passive/set behavior exists; do not invent one.
- [ ] Finish recipes/repair progression, tooltips, and all four inventory icons.
- [ ] Validate equipped fit, animation, glow, client startup, and multiplayer.

## 8. Catastrophe — final-three phase, first

- [ ] Wait until Fearmonger and Distorted Envoy are complete.
- [ ] Obtain/confirm the owner's approved Catastrophe reference and exact four-piece design.
- [ ] Establish item names, material/stats, progression, recipes, repair material, and intended ability from approved references.
- [ ] Author original geometry, textures, glow treatment, animations, renderer, inventory icons, registration, and tooltips.
- [ ] Implement only verified/owner-approved behavior; do not attribute Catastrophe abilities to the RoACW JAR.
- [ ] Validate all four pieces, survival progression, rendering, and multiplayer.

## 9. Cataclysm — final-three phase, second

- [ ] Wait until Catastrophe is complete.
- [ ] Obtain/confirm the owner's approved Cataclysm armor reference and exact four-piece design.
- [ ] Establish item names, material/stats, progression, recipes, repair material, and intended ability from approved references.
- [ ] Author original geometry, textures, glow treatment, animations, renderer, inventory icons, registration, and tooltips.
- [ ] Resolve Auric Tesla recipe dependencies only when valid Cataclysm items/IDs are available; keep recipe references from breaking the build.
- [ ] Validate all four pieces, survival progression, rendering, and multiplayer.

## 10. Demonshade — final armor set

- [ ] Do not start before all nine preceding sets are complete.
- [ ] Use the owner's approved Demonshade reference. Preserve its recognizable flame-like headpiece and overall silhouette.
- [ ] Confirm exact four-piece design, stats, material, progression, recipes, repair material, and intended ability.
- [ ] Author original geometry, texture, glow, animation, renderer, icons, registration, and tooltips.
- [ ] Implement only confirmed/approved abilities; do not invent missing behavior.
- [ ] Validate all four pieces, survival progression, rendering, and multiplayer.

## Final acceptance checklist

- [ ] All ten armor sets have their approved four-piece lineup and registrations.
- [ ] Each armor has original, complete, visually distinct geometry and textures.
- [ ] Each armor has correct item icons, renderer, animation, glow treatment, and in-game alignment where intended.
- [ ] All source-confirmed abilities are implemented or explicitly documented as blocked with evidence.
- [ ] No unsupported ability or broad immunity has been invented.
- [ ] Recipes and repair progression work in survival and reference only registered/available items.
- [ ] Client and dedicated-server startup both succeed.
- [ ] Multiplayer behavior and cleanup are tested where applicable.
- [ ] CI/build status is recorded separately from in-game verification.
- [ ] `PROGRESS.md`, `KNOWN_ISSUES.md`, `docs/ARMOR_COMPLETION_AUDIT.md`, and `docs/RESUME_WHILE_AWAY.md` match the actual repository state.

## Important reference discrepancies

- Auric Dash: compiled cooldown is 30 seconds; tooltip says 1 minute.
- Earthen Protection: compiled cooldown is 60 seconds; tooltip says 5 minutes.
- Plaguebringer Jet Boost: compiled cooldown is 90 seconds; tooltip says 5 minutes.
- Mars flight: source says infinite creative flight; Ashen Remnants intentionally uses the owner-approved 60/60-second bounded adaptation.
- Arsenal T1: tooltip describes self-shock protection, but the inspected JAR does not expose a clearly identifiable shock handler.
- Fearmonger and Distorted Envoy: armor models/items are present, but no confirmed special armor ability was identified.
- Catastrophe, Cataclysm, Demonshade: no matching armor implementation was found in this reference JAR; separate owner-approved references are required.
