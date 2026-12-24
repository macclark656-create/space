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

### Current project state — 2026-12-24

- Four Auric Tesla armor items, material, 41-bone/74-cube runtime geometry, 256×256 armor texture, cyan glow mask, GeoArmorRenderer, looping decorative idle animation, and four separate pixel-art inventory item models/textures exist. Runtime fit, glow, animation, and inventory presentation still need in-game verification. The older 13-bone/19-cube Blockbench draft is not the runtime geometry. The active runtime geometry includes a cape bone; no capeless runtime switch is wired.
- Auric revive is chestplate-only, restores 10 health, grants 300 ticks of Auric Charge, and uses a 6,300-tick total lockout (15 seconds charge plus 5 minutes exhaustion). Full-set Dash retains 600-tick cooldown, speed 4, forward 30-damage hit, 1.2 knockback, and corrected 10 + 20% measured-damage healing.
- A registered custom GodKillerDartEntity replaces the vanilla Arrow volley. Eight darts spawn; server-side steering starts after 6 ticks, uses a 14-degree-per-tick cap, deals 8 damage, and expires at 200 ticks. No-target darts expire after 100 ticks.
- Proximity checks use a 1.2-block distance; reacquisition checks every 5 ticks, starts at 10 blocks, and expands by 6 blocks/second to 40 blocks. Initial acquisition now enforces a true 24-block distance; both search paths filter by squared distance rather than only AABB bounds.
- Original dart model, client renderer, and gold/brass/cyan texture are present. The renderer aligns the dart with projectile yaw/pitch. Server-sent electric sparks provide a trail; original electric/End Rod bursts appear on entity/block impact.
- CI #784, #785, and #786 passed on the distance/impact refinement commits. #786 on 91c8c5d1f55c0d8de53c6b1baae0e39ebdcde6ac validated 396 JSON resources and 23 Bedrock geometry files, then passed compileJava, JAR packaging, and build. Gradle test is NO-SOURCE.
- God Slayer Inferno is recorded as 100 ticks, but its exact trigger/effect/stacking/visual mechanics remain UNVERIFIED and are not guessed.
- No dedicated Auric Tesla armor crafting recipes were found in the current data recipe tree; only auric_codex.json was found by the Auric recipe search. Repair ingredient is Ingredient.EMPTY. Recipe ingredients/progression remain MISSING pending verified dependencies.

### Work to do

- [x] Correct dash healing to use 10 health plus 20% of measured health/absorption damage for each successful hit.
- [x] Implement an original custom God Killer Dart entity with server-authoritative targeting, homing, proximity-hit behavior, bounded lifetime, and 8 damage.
- [x] Create original dart geometry, texture, and client renderer. CI #765 passed for this visual implementation.
- [ ] Implement God Slayer Inferno only after its exact trigger and effect mechanics are verified.
- [ ] Verify the eight-dart ring spawn position, actual collision behavior, target acquisition and retargeting, and all cooldowns in game; the latest distance/impact source refinements still need CI.
- [ ] Inspect and verify the current 41-bone/74-cube armor model, texture, four inventory icons, and glow treatment in game; refine only where an observed issue exists.
- [ ] Verify the current cape geometry and looping decorative idle animation in-game; implement a capeless runtime switch only if the approved presentation requires it.
- [ ] Add survival recipes and repair progression only after confirming valid project dependencies. The reference recipes depend on Cataclysm content; do not introduce unresolved recipe IDs or start the Cataclysm armor early.
- [ ] Test revive, exhaustion, charge attributes, dash, dart targeting, death/relog behavior, client rendering, dedicated-server startup, and multiplayer.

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


## Direct archive inventory checkpoint — 2026-12-23

This checkpoint was produced by directly opening the supplied `/mnt/data/roacw-1.2.4.jar`, enumerating every ZIP entry, and parsing the class-file structure of every compiled class. It is an archive inventory and class-signature index, **not** a claim that every method's bytecode behavior has been decompiled and understood.

### Archive-wide counts

| Entry type | Count |
|---|---:|
| Total ZIP entries, including directories | 1,341 |
| Compiled `.class` files | 443 |
| JSON resources | 379 |
| PNG textures/sprites | 230 |
| OGG audio files | 40 |
| `.mcmeta` files | 36 |
| Other files (manifest, config, shaders, metadata) | 5 |

The class-file structure pass parsed all 443 classes without a class-file parsing error. It indexed **3,496 methods** and **1,902 fields**, including nested/inner classes. The classes are in the `net.kamaarion.roacw` namespace. This establishes complete class-file inventory coverage, not complete behavioral inspection.

### Resource groups confirmed in the archive

| Resource group | Count |
|---|---:|
| `assets/roacw/textures` | 264 |
| `assets/roacw/models` | 143 |
| `assets/roacw/geo` | 59 |
| `assets/roacw/animations` | 22 |
| `assets/roacw/attack_animations` | 7 |
| `assets/roacw/particles` | 6 |
| `assets/roacw/shaders` | 3 |
| `data/roacw/recipes` | 56 |
| `data/roacw/loot_modifiers` | 17 |
| `data/roacw/tags` | 13 |
| `data/roacw/loot_tables` | 8 |
| `data/roacw/worldgen` | 4 |
| `data/roacw/forge` | 4 |
| `data/roacw/curios` | 3 |
| `data/roacw/irons_spellbooks` | 2 |
| `data/roacw/spawn_gates` | 2 |

Additional data namespaces include Curios, Forge, Minecraft, and Cataclysm. The archive also contains blockstates, sounds metadata, model files, shader programs, language data, tags, recipes, loot, and world-generation definitions.

### Compiled system families found

The 443-class index includes, among other groups:

- Main mod/configuration and client setup.
- Client input/key mappings, custom fire rendering/synchronization, rarity tooltips, affinity-ring rendering, scroll models, shaders, and glow layers.
- Armor items/models/renderers/layers for Auric Tesla, Arsenal T1, Earthen Paladin, Fearmonger, Distorted Envoy, Mars, and Plaguebringer.
- Armor ability packets for Auric Tesla, Earthen Paladin, Plaguebringer, and Mars cannons.
- Mars railgun and unstable-energy cannon entities, models, renderers, glow and outline layers.
- God Killer Dart and Plague Bee entities, models, and renderers.
- Earthen Paladin mob, Plague Charger, summons, projectiles, and spell entities.
- Effects including Auric Charge/Exhaustion/Rebuke, Plague, Dread, Horrified, Dragonfire, Shadowflame, Voidfrost, and others.
- Spell classes for Exo, fire, geo, holy, ice, lightning, and nature schools.
- Item/weapon classes, Curios, registry classes, recipes, progression gates, loot injection, particles, sounds, and world generation.

### Metadata and compatibility

The archive's `META-INF/mods.toml` declares mod ID `roacw`, version `1.2.4`, license `All Rights Reserved`, Forge loader version `[47,)`, and dependencies including Iron's Spells & Spellbooks 1.20.1-era APIs. The manifest identifies the build as `roacw-1.20.1`. Ashen Remnants targets NeoForge 1.21.1, so direct API/resource compatibility must not be assumed.

### Behavioral inspection coverage and remaining audit work

- [x] Enumerated all 1,341 ZIP entries.
- [x] Counted and classified all file extensions and major resource groups.
- [x] Parsed all 443 class-file structures; indexed all fields and methods.
- [x] Confirmed the armor, cannon, God Killer Dart, Plague Bee, effect, spell, and network class families exist.
- [x] Rechecked current Ashen Remnants armor ability source and registration files for the first five scheduled sets.
- [ ] Complete method-by-method bytecode inspection for all relevant non-armor systems.
- [ ] Complete cross-reference tracing from every registry entry through packet/event/entity/effect/render/resource.
- [ ] Complete per-resource semantic inspection of every model, texture, sound, recipe, tag, loot, and worldgen definition.
- [ ] Complete current-project feature comparison outside the armor/spell areas, including all weapons, bosses, progression, and world generation.
- [ ] Record any class or resource that remains uninspected, ambiguous, or unmapped.

**Audit status: archive inventory COMPLETE; full behavioral/decompilation audit IN PROGRESS.** Do not mark Milestone 1 complete until the remaining unchecked behavioral tasks are evidenced.


## Targeted bytecode verification — 2026-12-23

In addition to the archive-wide class-structure pass, targeted `javap -p -c -constants` inspection was performed for the following reference classes:

- `events.ServerEvents`
- `network.armorset_abilities.PacketAuricTeslaDashC2S`
- `network.armorset_abilities.PacketEarthenPaladinPulseC2S`
- `network.armorset_abilities.PacketPlaguebringerJetBoostC2S`
- `items.armor.marsarmorset.MarsArmorFlightHandler`
- `items.armor.plaguebringerarmorset.PlaguebringerJetpackController`
- `entity.projectile.plague_bee.PlagueBeeEntity`
- `entity.projectile.god_killer_dart.GodKillerDartEntity`
- `entity.armorset_summon.railgun_cannon.RailgunCannonEntity`
- `items.armor.arsenalt1armorset.ArsenalT1ArmorItem`
- `items.armor.fearmongerarmorset.FearmongerArmorItem`
- `items.armor.distortedenvoyarmorset.DistortedEnvoyArmorItem`

### Additional confirmed bytecode details

- Auric revive is chestplate-only, excludes damage tagged as bypassing invulnerability, restores 10 health, and applies Auric Charge for 300 ticks. The source handler also checks the Auric Exhaustion effect before allowing another revive.
- Auric Dash bytecode confirms eight registered God Killer Dart entities, initial target search of 24 blocks, dart launch speed 1.4, 600-tick cooldown, dash velocity magnitude 4.0, forward hit damage 30, knockback 1.2, and successful-hit healing formula of 10 health plus 20% of damage dealt.
- God Killer Dart class constants confirm 200-tick maximum life, 8 damage, 6-tick homing delay, 1.2-block hit radius, 100-tick no-target maximum, retarget search beginning at 10 blocks and growing by 6 blocks per second to 40 blocks, 5-tick retarget interval, and 100-tick God Slayer Inferno duration.
- Earthen pulse constants confirm 1,200-tick cooldown, 300-tick duration, 10-block radius, wearer +50% armor/toughness and -30% speed, and nearby player +25% armor/toughness.
- Plaguebringer packet constants confirm 1,800-tick cooldown, 400-tick active duration, 100-tick bee interval, 1–3 bees per wave, 2-block spawn radius, and 24-block target search. The packet's compiled debug/status string says "30s Flight" while the actual duration constant is 400 ticks (20 seconds); the constant is the behavioral baseline and the text is a discrepancy to record.
- The source uses a dedicated `PlagueBeeEntity`, not vanilla Bee, and a client-side `PlaguebringerJetpackController` for directional movement. The entity class has a 3.0 base damage constant and 200-tick plague duration.
- Arsenal T1 class inspection confirms an armor item implementation, but no exact self-shock effect mapping was established by this targeted pass.
- Fearmonger and Distorted Envoy armor item classes are present. This targeted inspection did not establish a dedicated special ability for either.

These targeted classes add useful behavior evidence but do not complete the audit of all 443 class implementations. Continue inspecting the remaining event, registry, entity, effect, spell, weapon, Curios, progression, client-rendering, and world-generation bytecode families.


### Auric revive cooldown persistence update — 2026-12-24
- Current source uses a 6,300-player-tick persistent cooldown counter; offline time does not decrement it. The previous absolute game-time timestamp is retained only as a migration fallback.
- PlayerEvent.Clone copies revive/Dash/Earthen/Plague cooldown keys across player replacement; temporary Plague flight is not copied.
- The source reference records Auric Exhaustion for 6,000 ticks after Auric Charge ends, but exact effect mechanics and icon are not yet established. The cooldown timing is implemented without guessing a status effect.
- CI #812 passed for the cooldown-counter changes. CI #813 passed for respawn clone handling on 7f2a22d700ea420cb4b68eb4eaea96774fa5769c; resource validation, compileJava, and JAR packaging succeeded.


## Auric Tesla checkpoint — 2026-12-24

- Main checkpoint: `54977757a04872f020a1c59458d1e9a9838882d4`. CI #826 / run ID `51626899925` completed successfully (resource validation and Gradle JAR build passed).
- God Killer Dart source review is current: custom registered entity, eight-per-Dash spawn, original client model/texture, server-side steering and damage, UUID target resolution, retargeting, proximity collision, and vanilla tracked movement. Dedicated-server and in-game collision/visual behavior remain UNVERIFIED.
- God Slayer Inferno remains UNVERIFIED. Only the 100-tick duration is supported by the present audit record. Do not implement until trigger, hit coverage, payload, stacking/refresh, and client visuals are supported by authorized reference evidence.
- Revive: chestplate-only, 10 health, 300-tick Auric Charge, and persistent 6,300-player-tick lockout with Clone copying. The distinct five-minute Exhaustion effect is not implemented; timer duration is not proof of the missing effect's mechanics or icon.
- Armor presentation: runtime model and assets are present, but fit, emissive output, animation, and cape presentation need in-game verification. Issue #3 does not explicitly require a capeless mode; do not add one without approval.
- Recipes/repair: four armor recipes are MISSING; repair ingredient is empty. Cataclysm dependencies remain unresolved and must not be guessed.
- No code behavior was changed in this checkpoint. Continue with authorized evidence gathering and in-game verification before declaring Auric Tesla COMPLETE.

## Armor lineup order conflict to preserve explicitly

Issue #3 currently lists the ten approved sets in this order: Catastrophe, Cataclysm, Auric Tesla, Demonshade, Exo-Tech / Mars, Earthen Paladin, Plaguebringer, Arsenal T1, Fearmonger, Distorted Envoy. The current session instruction also says Catastrophe, Cataclysm, and Demonshade must remain the final three. These statements conflict. Do not reorder or reprioritize armor implementation based on an inferred resolution; preserve existing project content and request owner clarification before changing the approved order.


## Asset-path clarification — 2026-12-24

- A capeless Auric geometry file exists at the repository-root path `geo/item/armor/auric_tesla_armor_capeless.geo.json` and parses as 40 bones / 73 cubes. It is not in the active `src/main/resources/assets/ashenremnants/geo/armor/` runtime resource path. The active renderer selects `auric_tesla_armor_runtime.geo.json` (41 bones / 74 cubes), which includes the `cape` and `nutCape` bones. No runtime capeless switch is wired. Issue #3 does not expressly require capeless presentation; do not copy the root-level geometry into runtime resources or add a switch without confirming the intended use/authorization.
- A root-level `mob_effect/auric_exhaustion.png` file also exists, but it is not under the active Ashen Remnants resource namespace. `ModEffects` has no Auric Exhaustion registration or effect class. This does not establish that the icon is an authorized Ashen Remnants asset or that the missing effect's mechanics are known. Do not wire it in speculatively.
- No `src/test` or test directory exists in the current repository tree; the relevant workflow does not provide focused automated behavior coverage for revive persistence.


## Auric Tesla follow-up checkpoint — 2026-12-24

1. **God Slayer Inferno — UNVERIFIED:** only duration 100 ticks is supported. Reopen only through an authorized reference-inspection path; do not infer trigger, mechanics, damage, stacking, or visuals.
2. **Dart target parity — UNVERIFIED:** acquisition is `Monster`; proximity and collision hits accept eligible `LivingEntity`. Owner/alliance exclusions are present. No target-class change without reference evidence.
3. **Revive exhaustion — BLOCKED/UNVERIFIED:** no active Auric Exhaustion registration/class. Root icon is outside active Ashen Remnants resources; mechanics and authorization are unknown.
4. **Armor presentation — UNVERIFIED:** renderer points to the 41-bone/74-cube cape model and has an auto-glow layer plus idle animation. Issue #3 does not require a capeless option. In-game fit, angles, glow, animation, and cape need client testing.
5. **Recipes/repair — MISSING:** four armor-piece recipes and repair material remain unresolved; add only with verified registered inputs and progression dependencies.
6. **Automated tests — NOT APPLICABLE/BLOCKED:** no `src/test` tree or established focused test framework was found. Avoid introducing a test stack solely for this checkpoint.

No gameplay source was changed in this checkpoint. CI must be allowed to run on the documentation commits; its result is pending until a run is observed.


## Auric Tesla investigation update — 2026-12-24 (CI #844)

1. Build/resource validation — COMPLETE (workflow only): Actions run #844, ID 51628051069, commit d4d47d810d5b2b1ddb07eb9f75b7d8660d701b74, concluded success. JSON/model-texture validation, Gradle build/JAR packaging, artifact exports, and JAR-content audit steps all completed. This does not verify game behavior.
2. Auric item/progression inventory — PARTIAL: four armor pieces and Auric Codex are registered. No Auric ingot, ore, raw material, or Auric boss-drop item appears in ModItems. No Auric-specific armor material ingredient exists in the current item registry.
3. Armor recipes — MISSING: only auric_codex.json is present among Auric recipes. Four armor-piece recipes are absent. Do not infer inputs from Exo-Tech recipes.
4. Repair — MISSING: Auric armor material uses Ingredient.EMPTY. No supported repair ingredient or progression link has been verified.
5. Reference dependency proof — BLOCKED/UNVERIFIED: CI artifacts include exported source item/spell reference files, but no authorized inspection of the supplied reference JAR's recipe definitions was established in this pass. Do not fill recipe gaps speculatively.
6. Presentation — UNVERIFIED in-game: source selects the active cape model (41 bones / 74 cubes), armor texture, idle animation, and automatic glow layer. Alignment, angles, glow, animation playback, and cape appearance need Minecraft client testing.
7. Ability uncertainties remain: God Slayer Inferno duration 100 ticks only; dart target parity unresolved; Auric Exhaustion mechanics/icon authorization unresolved. No unsupported behavior was added.



## Auric Tesla continuation results — 2026-12-24 (after CI #844)

1. **Build checkpoint:** GitHub Actions #844 (run ID `51628051069`) completed success on `d4d47d810d5b2b1ddb07eb9f75b7d8660d701b74`. Resource validation and JAR packaging passed; no failed steps were reported.
2. **Armor recipes/repair:** Four Auric armor items are registered, but the Auric recipe tree contains only `auric_codex.json`. No Auric ingot/raw material registration or loot-table drop was found in the inspected source/resource tree. The codex recipe's echo shard/book/Exo Mechs Core ingredients cannot be generalized to armor. Repair remains `Ingredient.EMPTY`. Blocked until exact reference recipes and approved project materials/progression IDs are established.
3. **Presentation:** Active runtime geo parses as 41 bones / 74 cubes with a 256×256 atlas and cape bone. Renderer references that geo, the active texture, idle animation, and automatic glow layer. Visual fit, glow, animation, and cape behavior still require a Minecraft client test.
4. **Ability evidence:** God Slayer Inferno remains UNVERIFIED beyond 100 ticks. Dart acquisition/collision entity-class parity remains UNVERIFIED. Auric Exhaustion remains unsupported by verified mechanics and an authorized active asset. Do not guess or wire any of these.
5. **Testing:** No existing focused test source/framework was found; prior Gradle test task reports NO-SOURCE. CI build success is not runtime verification.

**Next work:** obtain authorized exact reference recipe evidence and owner-approved Auric material/progression mapping; then implement only verified recipes/repair. In parallel, obtain actual client screenshots/video and dedicated-server/multiplayer logs for armor and dart verification.



## Follow-up results — 2026-12-24 (CI #856)

- **CI:** Run #856 (ID `51628496196`) completed success on `030e6bd842c96289c07a1bd1116d969bf0a831d8`; build job passed with no failed steps reported.
- **Registry audit:** only four Auric armor pieces and Auric Codex are registered in `ModItems`. Root-level Auric ingot/raw chunk/charged ingot/ore images are staging art only; they are not active registered items/blocks. No Auric loot table or drop source was found. Boss defeat handler only records progression and broadcasts.
- **Recipes/repair:** only `auric_codex.json` exists. Its ingredients cannot be repurposed as armor ingredients. Auric repair remains `Ingredient.EMPTY`. Four armor recipes and repair item remain BLOCKED pending exact reference mapping and owner-approved project materials.
- **Presentation:** runtime geometry 41 bones / 74 cubes / 256×256 with cape bone. Renderer selects geometry, texture, idle animation, and glow layer. Idle animation target bones all exist in geometry. All appearance/output claims require client testing.
- **Remaining abilities:** Inferno details beyond 100 ticks, dart target-class parity, and Auric Exhaustion mechanics/asset authorization remain UNVERIFIED. No changes made.
- **Runtime:** no client, dedicated-server, or multiplayer test performed. Build success must not be treated as runtime proof.

**Next:** obtain authorized exact reference crafting/repair evidence and owner-approved project item/progression mapping; then implement only supported recipes and repair. Separately run a Minecraft client and dedicated-server smoke test for renderer classloading, armor appearance, glow, animation, cape, and darts.


## Auric Tesla follow-up — 2026-12-24

### Recipes and repair: exact source data found; project integration blocked

- Four reference shaped recipes are confirmed. Each combines charged Auric Ingots, the matching Cataclysm Ignitium armor piece, matching Cataclysm Cursium armor piece, Cataclysm Witherite Ingot, and the corresponding TravelOptics mechanized exoskeleton armor tag.
- The four tags each contain the matching TravelOptics mechanized exoskeleton piece.
- Charged Auric Ingot recipe: four Auric Ingots + TravelOptics Withered Excrucis + Iron's Spells Lightning Bottle + RoACW Ascendant Spirit Essence -> four Charged Auric Ingots.
- Ascendant Spirit Essence recipe: RoACW Abyssal Energy + Bitterfrost Soul + Ignited Fragment.
- Auric Ingot processing recipes use Auric Ore, Deepslate Auric Ore, and Raw Auric Chunk; reference block conversion recipes are also present.
- Compiled armor-material code confirms Cataclysm Ignitium Ingot as the repair ingredient.
- Ashen Remnants does not yet register the Auric material chain or declare Cataclysm/TravelOptics dependencies. No owner-approved replacement mapping exists. Therefore all four armor recipes and repair remain BLOCKED; no speculative recipe or dependency was added. `Ingredient.EMPTY` is retained.

### Auric Exhaustion

- Reference lifecycle applies 6,000 ticks of Auric Exhaustion on Auric Charge expiry/removal; the effect has no curative items and no separate periodic damage.
- Ashen Remnants now registers the effect and applies it from NeoForge effect lifecycle events. The 6,300-player-tick persistent revive cooldown remains unchanged.
- NeoForge 1.21.1 requires `fillEffectCures`, not the older `getCurativeItems` override. The incompatible override caused CI failures #864–#870 and was replaced in commit `6942720eab5fea6b6abe93d5f6ccdda732368a23`.

### Presentation

- Runtime geo: 41 bones, 74 cubes, 256×256; cape bone retained.
- Renderer wiring: runtime geo, armor texture, idle animation, automatic glow layer.
- Animation targets exist in geometry.
- All visible fit/glow/animation/cape claims remain UNVERIFIED until an actual Minecraft client test.


## CI closeout — 2026-12-24

- Runs #864–#870 failed on the obsolete NeoForge effect-cure override. The compiler reported that the method did not override a method from its supertype.
- Commit `6942720eab5fea6b6abe93d5f6ccdda732368a23` replaced it with the NeoForge 1.21.1 `fillEffectCures` extension.
- Run #871 (ID `51629726573`): **success**.
- Run #872 (ID `51629849107`): **failure** during the intermediate sequential revert state.
- Runs #873 (ID `51629856020`), #874 (ID `51629863229`), #875 (ID `51629868664`), and #876 (ID `51629874651`): **success**.
- Run #876 built commit `379c50730c8c0bf6b892db4409fba3aeeebf95e0`. Java 21 setup, dependency fetch, resource/model validation, Gradle JAR build, JAR upload, and audit/upload steps all passed.
- Runs #877–#882 are documentation-commit workflows and were still in progress at this closeout. The latest known run is #882 (ID `51630050562`) for commit `2b04cb6a5a804039924d78fc76432b14a3cae429`.
- No Minecraft client, dedicated-server, or multiplayer runtime test was performed. The successful CI build is not runtime verification.


## Auric Tesla CI and approval checkpoint — 2026-12-24

### CI runs #877–#888

All twelve requested GitHub Actions runs completed successfully. Each run had one `build` job. Java 21 setup, Gradle 8.10.2 setup, dependency fetch, resource/model validation, Gradle JAR build, JAR upload, reference/content audit and upload steps all completed successfully. Failure-only diagnostic upload was skipped because no build failure occurred. No failure logs exist for these runs.

Run number | Run ID | Built commit | Result
---|---:|---|---
#877 | 51630001137 | 15d82cabf27036cf11d7c37f9abb6ee73cc88b1
#878 | 51630012248 | 9911deecbe3f96af2739b990ed1cc7865e7b72bb
#879 | 51630020934 | 306fd637dfcc22f4ed9a56d6dc0aa8343c05b131
#880 | 51630031797 | 58e298362a1d30881d1b8fab3980f52ed05cdd48
#881 | 51630039527 | 044e695ea5c306f35f8f83aeceebcba586d32cf5
#882 | 51630050562 | 2b04cb6a5a804039924d78fc76432b14a3cae429
#883 | 51630184512 | 10a09cb0d17aa17340b0c623105955976e0c9290
#884 | 51630192623 | b8e643ca11afbc2afb60045c6aca364956d51eb1
#885 | 51630202191 | 5b96330ca33b203d4ec6375aa14fc3eff2d0b339
#886 | 51630211681 | acc57e8d613263b7a9bada41c9cc3366f22dad18
#887 | 51630219143 | a486a6f94c73820879e164ba54526d1795fb929a
#888 | 51630227399 | 5c211e2d92c3237053841a6df2e710040021bf28

These results establish CI compilation, resource validation, packaging, and workflow artifact/audit completion only. They do not establish Minecraft client, dedicated-server, or multiplayer runtime behavior.

### Dependency approval and recipe integration

- Master Issue #3 does not approve adding Cataclysm or TravelOptics as project dependencies. Its current dependency list/compatibility statements cover NeoForge, Minecraft, GeckoLib, Iron's Spells, Accessories, and Create; it does not grant permission for these two additional mods.
- Current `deps.tsv`, `build.gradle`, and `neoforge.mods.toml` do not declare Cataclysm or TravelOptics. No target-version artifact/version for either is pinned by this project. Minecraft 1.21.1 / NeoForge 21.1.266 compatibility is therefore **UNVERIFIED**, not assumed.
- Reference identifiers recorded from the recipe audit include `cataclysm:witherite_ingot`, repair item `cataclysm:ignitium_ingot`, `traveloptics:mechanized_exoskeleton_helmet`, `traveloptics:mechanized_exoskeleton_chestplate`, `traveloptics:mechanized_exoskeleton_leggings`, `traveloptics:mechanized_exoskeleton_boots`, `traveloptics:withered_excrucis`, and the four matching `roacw:craftable_with_tech_*` tags. Matching Cataclysm Ignitium/Cursium armor slot IDs are not repeated here without a fresh item-registry extraction.
- The project also has no owner-approved decision to add Auric Ore, Deepslate Auric Ore, Raw Auric Chunk, Auric Ingot, Charged Auric Ingot, Ascendant Spirit Essence, or Auric storage blocks. The four armor recipes and repair remain **BLOCKED**. Do not substitute materials, add optional dependencies, or guess item IDs.
- Approval needed: explicitly approve or reject (1) Cataclysm and TravelOptics as optional/required dependencies for Minecraft 1.21.1 NeoForge, and (2) the complete Auric ore/raw/ingot/charged-ingot/essence/storage-block progression chain. If approved, then verify exact target-version artifacts and extract every matching slot item ID before implementation.

### Auric Exhaustion and revive preservation

- Current source registers `ashenremnants:auric_exhaustion` in `ModEffects`, and the mod constructor registers both `MobEffectEvent.Expired` and `MobEffectEvent.Remove` listeners through `AuricChargeLifecycle`.
- `AuricChargeLifecycle` applies 6,000 ticks of Auric Exhaustion when the removed/expired instance is Auric Charge and the event is server-side. `AuricExhaustionEffect.fillEffectCures` clears the cure set; no curative items are offered. The effect class defines no separate periodic damage behavior.
- Existing chestplate-only revive, 300-tick Auric Charge, persistent 6,300-player-tick cooldown, and clone persistence are preserved; no cooldown logic was changed in this checkpoint.
- The staged root-level exhaustion icon is not wired into active resources. Its provenance/authorization remains **UNVERIFIED**; do not copy it into the runtime namespace without approval.

### Presentation and runtime testing

- Preserve the active 41-bone / 74-cube / 256×256 Auric geometry with cape bones. Existing renderer/texture/idle-animation/glow-layer wiring is source-verified; animation target bones exist.
- Helmet/body/shoulder/arm/leg/boot alignment, front/side/back appearance, actual glow output, animation playback, and cape behavior remain **UNVERIFIED** because no Minecraft client test was performed. No capeless switch was added.
- No dedicated-server startup or multiplayer test was performed. Source registration and client-only renderer separation are static checks, not runtime proof.

### Scope and current status

No combat or projectile behavior was changed in this checkpoint. Preserve the eight approved encounters and all ten approved armor sets; Accessories remain paused; do not start Earthen Paladin until Auric Tesla is actually complete. The latest `main` HEAD observed before these documentation updates was `5c211e2d92c3237053841a6df2e710040021bf28`. Earlier statements that Auric Exhaustion was unregistered are superseded by the later source-confirmed implementation checkpoint above.


## Auric Tesla continuation checkpoint — 2026-12-24 (CI #889–#894)

### CI verification

All six GitHub Actions runs completed with conclusion SUCCESS. Each run had one `build` job, and every substantive step succeeded: Java 21 setup, Gradle 8.10.2 setup, dependency fetch, resource/model validation, Gradle JAR build, JAR upload, source inventory/reference exports, and built-JAR content audit/upload. The failure-only Gradle diagnostic upload was skipped because no failure occurred. No failed steps or failure logs were reported.

| Run | Run ID | Commit SHA | Result |
|---:|---:|---|---|
| 889 | 51660146978 | `e71472f9ac785e7a679013261c7a02d4e3f999a6` | SUCCESS |
| 890 | 51660153193 | `13dac18b308cf49bf05367856e5696af1e07ca37` | SUCCESS |
| 891 | 51660159514 | `c27bfbf3370c6c6fef1bbaa3806e6091ecda22b1` | SUCCESS |
| 892 | 51660165245 | `f40396742b63e7f998881899f768782cfb2d724b` | SUCCESS |
| 893 | 51660171299 | `43f3991bd8ccd51ec9c5b192aa404bb9e27c9ac2` | SUCCESS |
| 894 | 51660210081 | `c3f0f6d991b31f31e5fcad0af8edb517edfb449e` | SUCCESS |

These are compile/resource-validation/package/workflow results only. They do not establish Minecraft client presentation, dedicated-server startup, or multiplayer runtime behavior.

### Owner approval status

Rechecked Issue #3 and its comments. The recorded approval covers armor implementation order only; it does not approve Cataclysm or TravelOptics dependencies and does not approve the Auric material progression chain. No approval was found for Cataclysm, TravelOptics, Auric Ore, Deepslate Auric Ore, Raw Auric Chunk, Auric Ingot, Charged Auric Ingot, Ascendant Spirit Essence, or Auric storage blocks. Compatibility of Cataclysm/TravelOptics with Minecraft 1.21.1 and NeoForge 21.1.266 remains UNVERIFIED. Four Auric armor recipes and repair ingredient remain BLOCKED. No dependency, recipe, material, or substitute was added.

### Auric Exhaustion and revive source check

Reopened current source at main before this documentation update. Blob SHAs: `AuricExhaustionEffect.java` `aef696b92ab43a38e06950aa290e6e96a0b718c9`; `AuricChargeLifecycle.java` `2c027d33b26c22da11797adf0d17ee1bb49fad5a`; `ModEffects.java` `984525396c22c848d3ffd5e738e5d5b89fc953c9`; `AshenRemnants.java` `4125a51be4decd5d252d3edaf30b6a78bca088fd`. Source confirms registration of `ashenremnants:auric_exhaustion`, 6,000-tick application when Auric Charge expires or is removed on the server, an empty cure set/no curative items, and both lifecycle listeners registered on the NeoForge event bus. The previously recorded chestplate-only revive, 300-tick Auric Charge, persistent 6,300-player-tick cooldown, and clone persistence remain unchanged. The staged effect icon remains unwired; provenance is UNVERIFIED.

### Presentation and server runtime

The active geometry remains 41 bones / 74 cubes / 256×256 with cape bones. No Minecraft client was available for this pass. Helmet/body/shoulder/arm/leg/boot alignment, front/side/back appearance, glow output, idle animation playback, and cape behavior remain UNVERIFIED. No capeless switch was added. No dedicated-server startup or multiplayer test was run. Static source separation is not runtime proof.

### Scope and writes

No gameplay, combat, or projectile behavior changed. Preserve all eight approved encounters and ten armor sets; Accessories remain paused; Earthen Paladin remains blocked until Auric Tesla is finished. No client/server runtime claims are made from CI.


## Auric Tesla continuation checkpoint — 2026-12-24 (CI #895–#900)

### CI verification

All six GitHub Actions runs completed with conclusion SUCCESS. Each run had one `build` job. Java 21 setup, Gradle 8.10.2 setup, dependency fetch, source inventory/resource generation, JSON/model-texture validation, Gradle JAR build, JAR upload, source/reference exports, built-JAR content audit, and audit upload all succeeded. The failure-only Gradle diagnostic upload was skipped because no failure occurred. Failed steps: none.

| Run | Run ID | Commit SHA | Result |
|---:|---:|---|---|
| 895 | 51671432620 | `dec45f469b26e5b0bbb626ddc1be47d3ce0cf620` | SUCCESS |
| 896 | 51671438890 | `430c891463e9192675532a5af86ac6931daf075c` | SUCCESS |
| 897 | 51671443887 | `178a2a41bb980ea1543eac07cb8869cd4e4638bb` | SUCCESS |
| 898 | 51671450268 | `1e2ce9bcef854af8d70b1d7668651cb6d377d0ca` | SUCCESS |
| 899 | 51671458270 | `0e90defa318920f2a1fef0ddab660f13e265602e` | SUCCESS |
| 900 | 51671463170 | `cf3c87cbf1f10282e1b3266f36156fcdcc8c4ed6` | SUCCESS |

These results verify CI compilation, resource validation, packaging, and workflow audits only. They do not verify Minecraft client behavior, dedicated-server startup, or multiplayer runtime behavior.

### Owner approval and recipe gate

Rechecked all 20 comments on master Issue #3. The owner-confirmed armor implementation order is documented, but no explicit approval exists for Cataclysm or TravelOptics dependencies, nor for Auric Ore → Deepslate Auric Ore → Raw Auric Chunk → Auric Ingot → Charged Auric Ingot → Ascendant Spirit Essence → storage blocks. Both decisions remain NOT APPROVED. Four Auric armor recipes and repair ingredient remain BLOCKED. No dependency, recipe, material registration, substitute, or guessed registry ID was added. Minecraft 1.21.1 / NeoForge 21.1.266 compatibility for Cataclysm and TravelOptics remains UNVERIFIED; if approved, exact target artifacts and registry IDs must be confirmed from authoritative sources before implementation.

### Auric effect and revive preservation

The preceding source checkpoint remains the basis: Auric Exhaustion is registered and applied for 6,000 ticks after server-side Auric Charge expiry/removal; chestplate-only revive restores 10 health and grants 300 ticks of Auric Charge; persistent 6,300-player-tick cooldown and clone persistence are preserved. No gameplay or combat source was changed in this documentation checkpoint. These are source-inspection findings, not runtime verification.

### Runtime and scope

No Minecraft client or dedicated-server environment was available/performed in this pass. Armor fit, front/side/back presentation, glow output, idle animation, cape behavior, dedicated-server startup, and multiplayer behavior remain UNVERIFIED. Preserve all eight approved encounters and ten armor sets; Accessories remain paused; do not start Earthen Paladin until Auric Tesla is finished. No combat or projectile behavior was changed.
