# Ashen Remnants — Development Milestones

Last updated: 2026-12-23  
Repository: `macclark656-create/space`  
Branch: `main`  
Reference: owner-supplied `roacw-1.2.4.jar`

## Status and evidence boundary

This is the working milestone roadmap based on the current repository documentation and previously recorded inspection findings. It is **not** a claim that a new class-by-class deep audit of every JAR entry has been completed in this session.

Existing recorded archive findings include 1,341 total entries, 245 JSON resources, 230 PNG files, 35 texture metadata files, 40 OGG files, and 550 extracted inspection files. Existing documentation also lists nine armor geometry files, twelve weapon geometry files, two spell geometry files, and 22 animation JSON files. These counts and inventories are carried forward from `docs/roacw-reference-extraction-audit.md`; they do not establish that every compiled class, method, packet, event, or gameplay subsystem has been analyzed.

The complete class-by-class JAR audit remains an explicit prerequisite in Milestone 1. Do not mark it complete until the archive is accessible and every entry has been inventoried, relevant classes have been decompiled/inspected, and evidence is recorded.

## Owner-approved armor order

Preserve this exact sequence:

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

Finish sets 1–5 before beginning set 6. Catastrophe, Cataclysm, and Demonshade must be the final three sets developed. This is scheduling, not removal from scope.

Accessories remain paused. Do not expand or delete existing accessory work.

---

## Milestone 1 — Complete reference JAR inventory and class audit

**Status:** NOT COMPLETE — prior resource inventory exists; complete class audit still required.

### Tasks
- [ ] Confirm the exact reference JAR file and version.
- [ ] Enumerate every archive entry and save the complete path inventory.
- [ ] Group entries by package, source class, resource namespace, and file type.
- [ ] Enumerate all compiled classes, including inner/nested classes.
- [ ] Decompile and inspect every relevant class, not only armor classes.
- [ ] Record class inheritance, interfaces, constructors, fields, methods, registrations, and cross-class calls where relevant.
- [ ] Inspect event subscribers, network packet handlers, entity/projectile classes, effects, attributes, item/armor classes, renderers, model providers, and client controllers.
- [ ] Inspect JSON, PNG, mcmeta, OGG, recipes, tags, loot, and configuration resources.
- [ ] Identify client-only versus server-authoritative behavior.
- [ ] Record inaccessible, obfuscated, unsupported, or inconclusive files rather than silently skipping them.

### Deliverables
- Full archive-entry index.
- Full class/package index.
- Relevant resource index.
- Decompilation/inspection coverage log.
- List of unresolved or inaccessible entries.

### Acceptance criteria
- [ ] Every JAR entry is counted and classified.
- [ ] Every compiled class is listed.
- [ ] Every relevant class has an inspection status and evidence note.
- [ ] Skipped or inconclusive entries have a documented reason.
- [ ] No claim of full audit is made while any relevant class or subsystem remains unreviewed.

## Milestone 2 — Reference behavior and ability specification

**Status:** PARTIAL — several armor abilities and resource mappings are documented; broad subsystem coverage remains.

### Tasks
- [ ] Extract exact numerical constants, durations, cooldowns, ranges, radii, damage, modifiers, and target filters.
- [ ] Trace activation from keybind/input through packet, server handler, effect/entity, and cleanup.
- [ ] Record full-set and individual-piece requirements.
- [ ] Record tooltip claims separately from actual compiled behavior.
- [ ] Identify discrepancies between tooltip, code, and resources.
- [ ] Map model, texture, glow-mask, animation, and sound resources to confirmed classes.
- [ ] Identify source dependencies and external mod requirements.
- [ ] Distinguish confirmed behavior, tooltip-only claims, inference, and unknowns.

### Deliverables
- Reference ability specification.
- Source-to-resource mapping tables.
- Discrepancy and uncertainty register.

### Acceptance criteria
- [ ] Every documented ability has class/method/resource evidence.
- [ ] Numerical values have a source location.
- [ ] Tooltip/code conflicts are explicitly recorded.
- [ ] No inferred behavior is presented as confirmed.

## Milestone 3 — Ashen Remnants implementation comparison

**Status:** PARTIAL — current docs contain armor findings; a complete feature-by-feature comparison remains.

### Tasks
- [ ] Fetch and inspect the latest `main` source before each comparison.
- [ ] Map reference classes and resources to Ashen Remnants implementations only where evidence supports the mapping.
- [ ] Search registrations, event handlers, packets, entities, effects, renderers, recipes, tags, and assets.
- [ ] Assign one status to each feature: COMPLETE, PARTIAL, APPROXIMATION, MISSING, BROKEN, UNVERIFIED, or NOT APPLICABLE.
- [ ] Record file paths and relevant symbols for both source and project.
- [ ] Identify duplicated systems, dead code, stale registrations, and incomplete cleanup.
- [ ] Separate compile/resource validation from client, server, and multiplayer testing.

### Deliverables
- Feature-by-feature implementation matrix.
- Missing-feature list.
- Bug and risk register.
- Test coverage matrix.

### Acceptance criteria
- [ ] Every relevant reference feature has a project comparison entry.
- [ ] Every status is supported by repository evidence.
- [ ] No feature is marked COMPLETE solely because a class or registry entry exists.

## Milestone 4 — Shared infrastructure and critical correctness

**Status:** PLANNED.

### Tasks
- [ ] Review shared armor registration and material conventions.
- [ ] Review full-set detection and piece-removal behavior.
- [ ] Review server-authoritative activation and packet validation.
- [ ] Review cooldown storage, persistence, and synchronization.
- [ ] Review temporary effect/modifier cleanup on expiry, armor removal, death, respawn, logout, and dimension change.
- [ ] Review entity ownership, targeting, despawn, and tracking.
- [ ] Review renderer/model resource paths and client-only class boundaries.
- [ ] Fix only confirmed shared defects; avoid unrelated rewrites.

### Acceptance criteria
- [ ] Shared systems behave consistently across all implemented armor sets.
- [ ] No temporary modifier, flight permission, entity, or ability session is left behind after lifecycle transitions.
- [ ] Dedicated-server startup has no client-class loading failures.
- [ ] Regression tests or reproducible manual checks are recorded.

---

## Milestone 5 — Auric Tesla

**Status:** PARTIAL.

### Known baseline
Existing notes record four registered armor pieces, material, renderer, runtime geometry, and revive/charge/dash behavior. The current dart is a vanilla Arrow approximation rather than the reference custom dart. Prior experimental homing work was reverted. The independent armor model and texture still need a visual-quality and in-game verification pass.

### Tasks
- [ ] Verify revive trigger, health restoration, charge duration, exhaustion, and reactivation timing.
- [ ] Verify charge attribute modifiers and regeneration against the confirmed reference values.
- [ ] Correct dash healing to use actual damage dealt per successful hit, rather than a fixed amount.
- [ ] Replace the Arrow approximation with an original custom server-authoritative dart entity.
- [ ] Implement and test target acquisition, homing, retargeting, proximity hit, lifetime, damage, and status effect based on confirmed source behavior.
- [ ] Finish original dart model, texture, renderer, trail, and impact presentation.
- [ ] Finish armor geometry, texture, glow, and four inventory icons.
- [ ] Confirm approved survival recipe and repair progression without unresolved dependencies.
- [ ] Test armor removal, death, relog, dimension change, client rendering, dedicated server, and multiplayer.

### Definition of done
All confirmed safe armor behaviors are implemented with correct requirements and cleanup; original visuals are complete; progression is valid; and runtime tests are recorded. Do not mark the set complete based on compilation alone.

## Milestone 6 — Earthen Paladin

**Status:** PARTIAL.

### Known baseline
Existing notes record full-set activation, self and nearby-player effects, and tooltip support. The reference pulse is documented as a 60-second cooldown, 15-second duration, and 10-block radius; wearer and nearby-player modifiers differ.

### Tasks
- [ ] Verify exact full-set activation and cooldown.
- [ ] Verify wearer armor/toughness increase and movement-speed reduction.
- [ ] Verify nearby non-spectator player filtering and recipient modifiers.
- [ ] Correct tooltip wording if it incorrectly implies formal team membership.
- [ ] Verify modifier cleanup on expiry, armor removal, death, logout, and dimension change.
- [ ] Finish pulse particles, sound/activation feedback, armor visuals, glow, and icons.
- [ ] Verify recipe and repair progression.
- [ ] Test single-player, dedicated server, and multiplayer.

### Definition of done
Reference-backed pulse behavior and cleanup are verified, visual presentation is complete, and recipient behavior is tested.

## Milestone 7 — Plaguebringer

**Status:** PARTIAL / APPROXIMATION.

### Known baseline
Existing notes record a 20-second boost and 90-second cooldown, with support waves every five seconds. Current waves use vanilla Bee approximations; the reference uses custom Plague Bee entities. Dedicated booster/canister visuals and complete directional movement validation remain.

### Tasks
- [ ] Verify full-set requirement, boost duration, cooldown, and flight-state handling.
- [ ] Replace vanilla Bee approximations with an original custom Plague Bee entity.
- [ ] Implement the confirmed wave cadence, count, target range, and target selection.
- [ ] Implement server-authoritative entity ownership, hit behavior, and effect application.
- [ ] Create original model, texture, renderer, animation, trail, and impact visuals.
- [ ] Finish directional jet movement and dedicated booster/canister visuals.
- [ ] Preserve unrelated flight permissions and clean up only ability-owned state.
- [ ] Test death, respawn, logout, armor removal, dimension change, dedicated server, and multiplayer.

### Definition of done
No temporary Bee approximation remains; confirmed behavior, visuals, flight cleanup, and multiplayer behavior are verified.

## Milestone 8 — Arsenal T1

**Status:** PARTIAL / UNVERIFIED PROTECTION.

### Known baseline
Armor registration/resources and +125 mana / +5% spell-power reference attributes are recorded in existing notes. The description mentions protection from self-shock while using Arsenal weapons, but the exact source shock effect/handler has not been identified.

### Tasks
- [ ] Verify armor stats and passive attributes against the JAR.
- [ ] Inspect relevant Arsenal weapon classes and effect/damage registration for a precise self-shock source.
- [ ] Implement only narrowly scoped protection if the exact effect is confirmed.
- [ ] If no source is found, keep the protection explicitly blocked; do not add broad immunity.
- [ ] Select the intended geometry variant based on evidence.
- [ ] Finish original model, texture, glow, renderer, and four inventory icons.
- [ ] Verify recipe, repair material, tooltips, and full-set behavior.
- [ ] Test client rendering and multiplayer.

### Definition of done
All confirmed armor behavior and visuals are complete. Shock protection is either narrowly verified or explicitly documented as blocked.

## Milestone 9 — Mars / Exo-Tech

**Status:** PARTIAL / UNVERIFIED RUNTIME BEHAVIOR.

### Known baseline
Existing notes record four armor items, passive effects, bounded flight, cannon entities, activation/session code, input, target selection, and renderers. The owner-approved flight adaptation is 60 seconds active followed by 60 seconds recharge. User-reported cannon visibility, orientation, and lock-on problems must not be treated as resolved without runtime evidence.

### Tasks
- [ ] Verify 60-second flight and 60-second recharge.
- [ ] Verify permission preservation and cleanup through armor removal, death, respawn, logout, and dimension change.
- [ ] Verify both cannons track full player look direction, including pitch and 360-degree yaw.
- [ ] Fix cannon scale/offset so neither blocks the player's view.
- [ ] Verify manual target selection, lock/unlock feedback, target validation, range, and synchronization.
- [ ] Verify distinct cannon behavior, animation, and timing against confirmed source behavior.
- [ ] Verify owner/session cleanup and entity tracking.
- [ ] Finish armor model, texture, glow, animation, and inventory icons.
- [ ] Test client, dedicated server, and multiplayer.

### Definition of done
Both cannons, lock-on, camera clearance, bounded flight, lifecycle cleanup, and equipped visuals are verified in-game.

## Milestone 10 — Fearmonger

**Status:** NOT STARTED / AUDIT REQUIRED.

### Tasks
- [ ] Confirm reference item classes, stats, registrations, and actual passive/set behavior.
- [ ] Do not invent an ability from flavor text.
- [ ] Audit current project registration and existing resources.
- [ ] Create original armor geometry, texture, glow, renderer, animation, and four icons as required.
- [ ] Implement only confirmed behavior.
- [ ] Verify progression, repair, equipped fit, client startup, and multiplayer.

### Definition of done
All confirmed reference-backed armor behavior and required original visuals are implemented and tested.

## Milestone 11 — Distorted Envoy

**Status:** NOT STARTED / AUDIT REQUIRED.

### Tasks
- [ ] Confirm reference item classes, stats, geometry, texture, animation, and any actual ability handler.
- [ ] Inspect animation channels and pair them with the correct geometry.
- [ ] Audit current project registration and resources.
- [ ] Create original armor visuals and animation.
- [ ] Implement only confirmed behavior.
- [ ] Verify progression, repair, equipped fit, client startup, and multiplayer.

### Definition of done
All confirmed reference-backed behavior, visuals, animation, and progression are implemented and tested.

## Milestone 12 — Catastrophe

**Status:** DEFERRED — final-three phase.

### Tasks
- [ ] Do not begin implementation before Fearmonger and Distorted Envoy are complete.
- [ ] Establish the approved source mapping and requirements.
- [ ] Audit the reference classes, resources, dependencies, and actual behavior.
- [ ] Create original geometry, texture, icons, renderer, and animations as required.
- [ ] Implement only confirmed and owner-approved behavior.
- [ ] Verify recipes, progression, client/server behavior, and multiplayer.

### Definition of done
The complete approved Catastrophe set is implemented and verified.

## Milestone 13 — Cataclysm

**Status:** DEFERRED — final-two phase.

### Tasks
- [ ] Do not begin before Catastrophe is complete.
- [ ] Establish the approved source mapping and requirements.
- [ ] Audit the reference classes, resources, dependencies, and actual behavior.
- [ ] Create original geometry, texture, icons, renderer, and animations as required.
- [ ] Implement only confirmed and owner-approved behavior.
- [ ] Verify recipes, progression, client/server behavior, and multiplayer.

### Definition of done
The complete approved Cataclysm set is implemented and verified.

## Milestone 14 — Demonshade

**Status:** DEFERRED — final armor set.

### Tasks
- [ ] Do not begin before Cataclysm is complete.
- [ ] Confirm the owner's intended design and source mapping.
- [ ] Audit available reference material and existing project assets.
- [ ] Preserve the owner's recognizable flame-like headpiece direction.
- [ ] Create original geometry, texture, icons, renderer, and animations as required.
- [ ] Implement only confirmed and owner-approved behavior.
- [ ] Verify recipes, progression, client/server behavior, and multiplayer.

### Definition of done
Demonshade is the final armor set completed, with all approved content and verification recorded.

## Milestone 15 — Visual and audio completion

**Status:** PLANNED; perform alongside armor milestones, with final sweep here.

### Tasks
- [ ] Audit every armor model, texture, glow mask, icon, and animation.
- [ ] Audit relevant entity/projectile models and animations.
- [ ] Audit particles, trails, impacts, sounds, and activation feedback.
- [ ] Confirm resource paths and metadata.
- [ ] Ensure original Ashen Remnants assets are used; do not redistribute protected JAR assets.
- [ ] Check front, side, back, and equipped/inventory appearance in a running client.
- [ ] Record screenshots or reproducible visual test evidence where available.

### Definition of done
All approved visuals and sounds are present, resolve correctly, and have been checked in-game.

## Milestone 16 — Multiplayer and dedicated-server validation

**Status:** PLANNED.

### Tasks
- [ ] Launch a dedicated server and verify startup.
- [ ] Join with a client and verify registration/synchronization.
- [ ] Test each ability with one wearer and at least one other player.
- [ ] Verify target filtering and effect recipients.
- [ ] Verify cooldown and duration synchronization.
- [ ] Verify entity ownership, tracking, despawn, and cleanup.
- [ ] Test death, respawn, logout, reconnect, armor removal, and dimension changes.
- [ ] Check for client-only class references on the server.
- [ ] Record environment, version, steps, and results.

### Definition of done
Every implemented armor ability passes its applicable dedicated-server and multiplayer checks, or remaining limitations are clearly documented.

## Milestone 17 — Full regression and release verification

**Status:** PLANNED.

### Tasks
- [ ] Run resource validation.
- [ ] Run the Gradle build.
- [ ] Verify the packaged mod JAR and expected resources.
- [ ] Check current GitHub Actions results for the exact final commit.
- [ ] Launch client and dedicated server.
- [ ] Run the armor regression checklist.
- [ ] Confirm accessories remain intact and paused.
- [ ] Confirm the approved ten-set lineup and development order are preserved.
- [ ] Update `PROGRESS.md`, `KNOWN_ISSUES.md`, `docs/ACTIVE_WORK_LIST.md`, and `docs/RESUME_WHILE_AWAY.md`.
- [ ] Record final commit, CI run, artifact, and test evidence.

### Definition of done
All approved scope is implemented, documented, packaged, and tested to the level claimed. Remaining known issues are listed without being hidden.

---

## Global completion rules

- A class or registry entry is not proof of a working feature.
- A successful build proves compilation/packaging only.
- Client rendering, dedicated-server startup, in-game behavior, and multiplayer are separate verification levels.
- Reference behavior must be supported by inspected class/resource evidence.
- If a tooltip conflicts with compiled behavior, document both and explain the discrepancy.
- Do not invent source mappings or armor abilities.
- Author original code and assets; the reference JAR declares All Rights Reserved.
- Keep accessories paused unless the owner explicitly resumes them.
- Preserve the exact ten-set order above.
- Update this document whenever milestone status changes, with a dated note and evidence.


## 2026-12-23 direct archive inventory checkpoint

The supplied JAR was opened and inventoried directly in this session. Confirmed counts: 1,341 ZIP entries; 443 class files; 379 JSON files; 230 PNG files; 40 OGG files; 36 `.mcmeta` files; and 5 other files. All 443 class-file structures parsed successfully, indexing 3,496 methods and 1,902 fields. Major resource groups include 59 geometry JSON files, 22 animation JSON files, 143 model files, 56 recipes, and the effect/entity/network/spell/armor class families. The metadata declares Forge 1.20.1 and All Rights Reserved.

This updates the previous inventory counts; use these directly measured counts as the current baseline. Archive enumeration and class-structure indexing are complete. Method-by-method bytecode behavior analysis and full source-to-project mapping are still incomplete. Milestone 1 therefore remains **IN PROGRESS**, not complete. See `docs/REFERENCE_JAR_WORK_LIST.md` for the detailed inventory and coverage boundary.

### Current source comparison checkpoint

| Scheduled set | Current source evidence | Status and confirmed gap |
|---|---|---|
| Auric Tesla | `AuricTeslaArmorItem`, `AuricTeslaArmorRenderer`, `ArmorAbilityHandler`, `AuricChargeEffect`, `ModItems` | PARTIAL. Four-piece registration/renderer and chestplate revive exist. Dash currently uses vanilla Arrows rather than custom homing darts. Confirmed defect: successful dash hits add a fixed 16 health; reference rule is 10 health plus 20% of actual damage dealt per successful hit. |
| Earthen Paladin | `EarthenPaladinArmorItem`, `EarthenPaladinArmorRenderer`, `ArmorAbilityHandler`, `EarthenProtectionEffect`, `EarthenAllyEffect` | PARTIAL. Four-piece activation and effects exist. Modifier cleanup, accurate recipient behavior, visual/presentation, progression, and runtime testing remain to be verified. |
| Plaguebringer | `PlaguebringerArmorItem`, `PlaguebringerArmorRenderer`, `ArmorAbilityHandler`, `PlagueEffect` | APPROXIMATION. Bounded flight and timed support waves exist, but support entities are vanilla Bees rather than the source's custom Plague Bee. Directional jet control and dedicated booster/canister visuals remain. |
| Arsenal T1 | `ArsenalT1ArmorItem`, `ArsenalT1ArmorRenderer`, `ModItems` | PARTIAL. Four armor pieces and renderer exist. Item class has no dedicated ability/tooltip implementation. Exact source self-shock target remains unidentified; no broad immunity should be added. |
| Mars / Exo-Tech | `ExoTechArmorItem`, `ExoTechArmorRenderer`, `MarsFlightLimit`, `MarsCannonsActivation`, `MarsCannonsArmor`, `MarsRailgunEntity`, `MarsEnergyCannonEntity` | PARTIAL. Bounded flight, cannon entities, renderers, animation and glow hookup exist. User-reported tracking/placement concerns and flight/cannon lifecycle behavior still require client/server in-game validation. |
| Fearmonger | `FearmongerArmorItem`, `FearmongerArmorRenderer`, registration/resources | LATER. Keep in scheduled position 6; verify actual passive attributes, visuals, recipes and any source ability before calling complete. |
| Distorted Envoy | `DistortedEnvoyArmorItem`, `DistortedEnvoyArmorRenderer`, registration/resources | LATER. Keep in scheduled position 7; inspect source animation and verify actual passive attributes/visuals before completion. |
| Catastrophe | No matching source-JAR armor item class; no current dedicated project armor item class found in the inspected Java tree | NOT STARTED. Remains owner-approved position 8; requires another approved design/ability reference. |
| Cataclysm | No matching source-JAR armor item class; no current dedicated project armor item class found in the inspected Java tree | NOT STARTED. Remains owner-approved position 9; requires another approved design/ability reference. |
| Demonshade | No matching source-JAR armor item class; no current dedicated project armor item class found in the inspected Java tree | NOT STARTED. Remains owner-approved position 10; requires another approved design/ability reference. |

The source comparison above is a focused armor checkpoint, not a complete comparison of all 443 source classes or all mod features. The exact owner order remains unchanged. Accessories stay paused. Safe spell presentation follows the armor work.


### Targeted bytecode evidence added — 2026-12-23

Targeted bytecode inspection now covers the Auric revive/dash packet, Earthen pulse packet, Plaguebringer boost packet and jetpack controller, Mars flight handler, God Killer Dart, Plague Bee, railgun cannon, Arsenal T1 armor item, Fearmonger armor item, Distorted Envoy armor item, and main server events. Confirmed values and class names are recorded in `docs/REFERENCE_JAR_WORK_LIST.md`.

A source/reference discrepancy is now explicitly recorded: the Plaguebringer packet's text string says "30s Flight", but the compiled active-duration constant is 400 ticks (20 seconds). The compiled constant remains the behavior baseline. Targeted bytecode review does not finish Milestone 1; remaining class families still require behavior inspection.


### Auric Tesla implementation checkpoint — 2026-12-23

Milestone 5 advanced: the confirmed fixed-healing mismatch in `ArmorAbilityHandler.auricDash` was corrected. Successful hits now award 10 health plus 20% of measured damage removed from target health and absorption; failed hits no longer receive knockback. The existing dash, cooldown, and eight-arrow launch remain unchanged. Code commit: `e8c57b777eb6556c049767b0909cc4115e8b5a0c`.

**Status remains PARTIAL.** Build/CI and runtime validation are pending. The vanilla Arrow approximation remains; next implementation task is the independently authored custom homing dart. This does not complete Milestones 1–3 or Milestone 5.
