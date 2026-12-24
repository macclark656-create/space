# Armor Ability Reference Audit

Reference: owner-supplied `roacw-1.2.4.jar` (local inspection only; the JAR declares All Rights Reserved).

## Source classes and verified behavior

### Mars / Exo-Tech
- `net.kamaarion.roacw.items.armor.marsarmorset.MarsArmorFlightHandler`
- Mars tooltip advertises infinite creative flight. Ashen Remnants follows the owner-approved bounded adaptation instead: 60 seconds airborne, then 60 seconds recharge, full four-piece Exo-Tech check.
- Existing Mars cannons remain separate from flight.

### Auric Tesla
- `net.kamaarion.roacw.events.ServerEvents` lethal-hit handler checks only the Auric Tesla cuirass/chestplate, not a complete set.
- Revive sets health to 10.0 (5 hearts) and applies Auric Charge for 300 ticks (15 seconds).
- On Auric Charge removal, the reference adds Auric Exhaustion for 6,000 ticks (5 minutes). Therefore total time from revive until the revive can trigger again is approximately 5 minutes 15 seconds.
- `net.kamaarion.roacw.effects.AuricChargeEffect` constants: +50% armor, +50% armor toughness, +25% movement speed, +20% spell resistance, +5 attack damage, +10% spell power per amplifier level; heals 2 health every 40 ticks at amplifier 0.
- `net.kamaarion.roacw.network.armorset_abilities.PacketAuricTeslaDashC2S`: requires all four Auric Tesla pieces; 8 God Killer Darts; 24-block dart target search; God Killer Dart damage 8.0, launch speed 1.4, 14-degree-per-tick homing turn, 6-tick homing delay, and 200-tick lifetime; dash velocity magnitude 4.0; 30 damage in the forward hit area; 1.2 knockback; 20% damage returned plus 10 health per successful hit; compiled cooldown 600 ticks (30 seconds). Tooltip says 1 minute, so compiled code is the selected behavior.
- Ashen Remnants retains the earlier eight-projectile approximation, but the experimental homing enhancement was reverted and is not part of the current implementation. A custom God Killer Dart entity/model, reference homing behavior, proximity-hit behavior, and God Slayer Inferno effect remain unimplemented. Do not count the reverted experiment as completed.

### Earthen Paladin
- `net.kamaarion.roacw.network.armorset_abilities.PacketEarthenPaladinPulseC2S`
- Full four-piece check.
- Compiled values: 1,200 tick cooldown (60 seconds), 300 tick duration (15 seconds), 10-block ally radius.
- Wearer: +50% armor, +50% armor toughness, -30% movement speed.
- Nearby non-spectator players other than the wearer receive +25% armor and +25% armor toughness. The reference does not require Minecraft team membership for this recipient filter.
- Tooltip says 5 minutes; compiled 60 seconds is selected.

### Plaguebringer
- `net.kamaarion.roacw.network.armorset_abilities.PacketPlaguebringerJetBoostC2S`
- Full four-piece check.
- Compiled values: 400 ticks (20 seconds) active; 1,800 ticks (90 seconds) cooldown.
- The reference implementation spawns Plague Bee waves every 100 ticks (5 seconds), 1–3 bees per wave, selecting hostile targets within 24 blocks. Ashen Remnants now spawns 1–3 vanilla Bee entities on that cadence when a hostile target is nearby. The approximation sets bee attack damage to 3 and applies the existing Plague effect for 200 ticks on a bee hit. This is not the reference custom homing projectile, and dedicated Plague Bee model/animation and jet booster visuals remain outstanding. Wave-spawn code passed build #689; Plague Bee hit-effect event integration passed build #702.
- Tooltip says 5 minutes; compiled 90 seconds is selected.

### Arsenal T1
- `net.kamaarion.roacw.items.armor.arsenalt1armorset.ArsenalT1ArmorItem` is an armor item class and has a tooltip description stating the armor lets the wearer use Arsenal weapons without shocking themselves.
- No dedicated shock effect class, named shock status effect, or Arsenal weapon shock event handler was found in the inspected JAR class inventory/constant-pool search.
- Do not implement broad shock/damage immunity. The exact intended effect needs a concrete Arsenal weapon/effect reference before a safe narrow handler can be added.

### Fearmonger and Distorted Envoy
- JAR contains armor item, model, layer, and renderer classes for both sets.
- No separate armor ability tooltip or dedicated full-set ability handler was identified in the inspected armor classes and relevant event/network class inventory.
- Treat them as no-confirmed-special-ability until further source evidence is found; do not invent an ability.

### Catastrophe, Cataclysm, Demonshade
- These remain in the owner-approved Ashen Remnants lineup and project documentation.
- No matching armor item classes were found in the JAR's `net/kamaarion/roacw/items/armor` package. Use other approved owner references for their design/abilities; do not mislabel them as JAR-backed sets.

## Current Ashen Remnants implementation status

- Implemented in source: Auric revive and Auric Charge effect; the earlier Auric Dash approximation; Earthen Protection pulse; Plaguebringer bounded jet flight with timed vanilla-bee support waves; H/B/N keybinds and server payload. CI build #689 passed for Plaguebringer wave scheduling; build #702 passed for the Plague Bee hit-effect event API correction, and build #703 passed after reverting the experimental Auric homing changes.
- Mars bounded flight timer/status exists in source; latest CI status must be checked for the exact main commit.
- Arsenal shock protection remains unimplemented because the reference does not identify a narrowly targetable shock effect.
- Custom God Killer Dart entity/model/homing is not implemented; current eight-projectile approximation uses vanilla arrows. The current dash healing is also a fixed approximation and should be corrected to 10 health plus 20% of actual damage dealt per successful hit.
- Plague support waves currently use vanilla Bee stand-ins rather than the reference custom PlagueBeeEntity. The custom entity/model/renderer and dedicated booster/canister visuals remain outstanding.
- Fearmonger and Distorted Envoy have no verified active ability to port.
- Catastrophe, Cataclysm, and Demonshade still need separate approved source references and item implementation.
- No in-game or multiplayer verification is recorded. CI compilation is not gameplay verification.

## Follow-up JAR audit — 2026-12-23\n\nThe reference work list is consolidated in `docs/REFERENCE_JAR_WORK_LIST.md`. Additional direct archive inspection confirmed the Plaguebringer custom bee-wave constants (1–3 bees, 100-tick interval, 2-block spawn radius, 24-block target search), the client jetpack controller, and dedicated canister/flight visual-effects class. It also confirmed the God Killer Dart's 1.2-block proximity-hit radius, 100-tick no-target lifetime, 10-to-40-block retarget search growth, 5-tick reacquisition interval, and 100-tick God Slayer Inferno duration.\n\nThe exact owner work order is: Auric Tesla, Earthen Paladin, Plaguebringer, Arsenal T1, Mars / Exo-Tech, Fearmonger, Distorted Envoy, Catastrophe, Cataclysm, Demonshade. Catastrophe, Cataclysm, and Demonshade are the final three.\n\n## Source integrity
No reference JAR source code or proprietary assets were copied into Ashen Remnants. This audit records behavior/constants only.


## Auric Tesla implementation correction — 2026-12-24

The earlier implementation-status bullets above are historical and superseded by this checkpoint:

- **IMPLEMENTED IN SOURCE:** the custom GodKillerDartEntity replaced the Arrow volley; eight darts are spawned, with 8 damage, 1.4 launch speed, 6-tick homing delay, 14-degree steering cap, and 200-tick maximum life.
- **IMPLEMENTED IN SOURCE:** the original custom dart model, client renderer, and independently authored texture are present. CI #765 passed on commit ecbd94eecc6b86d23b7496429d5eea5fedd77ffa for this model/renderer/texture implementation. This proves compile/package/resource validation only.
- **IMPLEMENTED IN SOURCE, CI PENDING:** 1.2-block proximity hit, 100-tick timeout when no target is acquired, reacquisition every 5 ticks, and retarget radius growth from 10 to 40 blocks at 6 blocks/second. These use the additional direct-archive findings already recorded above. Latest code commit at this checkpoint: a894edaac2c64d5b229597f1fa220fba6cedaf21; CI #772 is in progress.
- **UNVERIFIED / NOT IMPLEMENTED:** God Slayer Inferno is documented as a 100-tick effect, but this audit does not currently establish its exact trigger, damage/attribute behavior, stacking, or visual rules. Do not create a guessed effect implementation.
- **UNVERIFIED:** client in-game appearance, actual projectile collision feel, dedicated-server startup, multiplayer sync, and runtime retargeting.


### God Killer Dart source implementation checkpoint — 2026-12-24

- The custom dart entity, original model/renderer/texture, 1.2-block proximity hit, 100-tick no-target timeout, and 5-tick reacquisition with 10-to-40-block radius growth are now implemented in source. The latest retarget predicate correction is commit f0b92cd812026696ac29f441c56eabd46a746632; its CI run #778 is pending.
- CI #765 passed for the custom model/renderer/texture before the retarget/proximity additions. It does not verify the latest entity behavior.
- God Slayer Inferno's 100-tick duration is in the archive notes. Exact trigger and effect mechanics remain unverified in the currently available audit, so the effect is not yet implemented.
- In-game, multiplayer, and dedicated-server verification remain outstanding.


## Current Ashen Remnants Auric Tesla status — 2026-12-24 (supersedes earlier status paragraphs)

The earlier paragraphs above describing vanilla Arrow stand-ins and a missing custom dart are historical and no longer describe main.

- God Killer Dart IMPLEMENTED IN SOURCE: custom registered entity, original model/renderer/texture, eight-dart volley, 8 damage, 1.4 launch speed, 6-tick homing delay, 14-degree steering cap, 200-tick max lifetime, 100-tick no-target timeout, 1.2-block proximity check, five-tick reacquisition, 10-to-40-block retarget growth at 6 blocks/second, server-authoritative steering and collision damage.
- Target search correction: current source enforces true distance bounds for both initial 24-block acquisition and 10-to-40-block reacquisition. The previous implementation used AABB bounds alone; the newer code adds squared-distance filters.
- Visual polish: server sends electric sparks during flight and electric/End Rod impact particles on successful entity hits and block impacts. These are original Ashen Remnants presentation choices, not claims about the reference effect visuals.
- CI: #784, #785, and #786 passed for the distance-bound and impact-particle refinements. #786 on 91c8c5d1f55c0d8de53c6b1baae0e39ebdcde6ac completed resource validation, compileJava, JAR packaging, and Gradle build; test reports NO-SOURCE.
- God Slayer Inferno: reference notes record 100 ticks only. Trigger, effect behavior, stacking/refresh, and visuals remain UNVERIFIED; no effect was fabricated.
- Auric armor: four items, individual pixel-art inventory icons, 41-bone/74-cube runtime geometry, 256×256 armor texture, cyan glow mask, renderer, and a looping idle animation with small mask/pauldron rotations are present. The current runtime geometry includes a cape bone; a capeless runtime switch is not implemented. In-game fit, icon appearance, animation playback, and emissive output remain UNVERIFIED.
- Crafting/progression: no Auric armor piece recipes were found; auric_codex.json is the only Auric-named recipe in the current recipe tree. Repair ingredient is empty. Materials and progression remain MISSING/UNVERIFIED until approved dependencies are established.
- Runtime testing: no in-game, dedicated-server, or multiplayer verification has been performed.


### Auric revive lockout persistence — 2026-12-24
- The 6,300-tick lockout is stored as a persistent remaining-tick counter and decremented only while the player ticks. A prior absolute game-time deadline remains as a backward-compatibility fallback.
- PlayerEvent.Clone copies Auric revive, Auric Dash, Earthen, and Plaguebringer cooldown data to the replacement player. Active Plague flight is not copied.
- Reference notes identify a 6,000-tick Auric Exhaustion effect after 300 ticks of Auric Charge. Exact effect behavior and original icon are not established, so no speculative effect class was retained. Timing is represented by the persistent cooldown counter.
- CI #812 passed for the counter implementation/removal of the temporary effect stub. CI #813 passed for PlayerEvent.Clone on 7f2a22d700ea420cb4b68eb4eaea96774fa5769c; resource validation, compileJava, and JAR packaging passed.


## Verification checkpoint — 2026-12-24 (main 54977757a04872f020a1c59458d1e9a9838882d4)

- God Slayer Inferno: **UNVERIFIED**. The only supported effect datum in the current audit trail is a 100-tick duration. No authorized fresh method-level JAR inspection was performed in this pass. Trigger, hit-type coverage, effect payload, damage/attribute behavior, stacking/refresh, and client visuals must not be inferred from duration alone. The Ashen Remnants dart currently does not apply this effect.
- Dart review: eight custom darts are created for every Dash, including when no initial target exists. Initial search is limited to alive, visible, non-allied Monsters within an actual 24-block radius. The entity stores a target UUID, resolves it server-side, rejects dead/removed/wrong-level/owner/allied targets, and reacquires every five ticks with the documented 10-to-40-block growing radius. Homing starts after six ticks and retains current speed while changing direction by at most 14 degrees per tick. The 1.2-block proximity check and ordinary Arrow entity/block collision both run server-side; successful entity damage is 8.0 and the dart is discarded after impact. Vanilla entity tracking carries movement/position to clients. The renderer/model registration is isolated behind a Dist.CLIENT mod-bus subscriber. Dedicated-server runtime remains UNVERIFIED.
- The proximity scan currently queries LivingEntity while target acquisition is Monster-only. This is an implementation detail worth comparing against reference behavior; do not silently narrow or widen it without evidence.
- Revive review: chestplate-only, 10 health, 300-tick Auric Charge, 6,300-player-tick total lockout. The counter decrements in PlayerTickEvent.Post and is copied in PlayerEvent.Clone. Offline time does not decrement the counter. The separate five-minute Exhaustion effect is not implemented; exact mechanics/icon remain unknown. Automated test sources are absent (the preceding CI test task reported NO-SOURCE), so persistence behavior is source-reviewed and build-checked, not unit-tested.
- Visual/crafting status: armor fit/glow/animation/cape presentation remain in-game UNVERIFIED; no capeless option is explicitly required by Issue #3. Four Auric armor recipes remain MISSING, and repair ingredient remains empty pending verified progression dependencies.
- CI #826 / 51626899925 passed on this checkpoint; no in-game or dedicated-server test is claimed.


## Asset-path clarification — 2026-12-24

- A capeless Auric geometry file exists at the repository-root path `geo/item/armor/auric_tesla_armor_capeless.geo.json` and parses as 40 bones / 73 cubes. It is not in the active `src/main/resources/assets/ashenremnants/geo/armor/` runtime resource path. The active renderer selects `auric_tesla_armor_runtime.geo.json` (41 bones / 74 cubes), which includes the `cape` and `nutCape` bones. No runtime capeless switch is wired. Issue #3 does not expressly require capeless presentation; do not copy the root-level geometry into runtime resources or add a switch without confirming the intended use/authorization.
- A root-level `mob_effect/auric_exhaustion.png` file also exists, but it is not under the active Ashen Remnants resource namespace. `ModEffects` has no Auric Exhaustion registration or effect class. This does not establish that the icon is an authorized Ashen Remnants asset or that the missing effect's mechanics are known. Do not wire it in speculatively.
- No `src/test` or test directory exists in the current repository tree; the relevant workflow does not provide focused automated behavior coverage for revive persistence.


## Auric Tesla follow-up verification — 2026-12-24

- Current `GodKillerDartEntity` acquires and steers toward `Monster` targets, while its proximity query and `onHitEntity` accept eligible `LivingEntity` targets. Both paths exclude the owner and allies. Vanilla `Arrow` collision may also invoke entity-hit handling. The difference is confirmed in current source, but reference behavior could not be verified through an authorized reference-inspection method in this checkpoint; leave the target-class parity question **UNVERIFIED** and do not change it by assumption.
- Dart registration uses `MobCategory.MISC`, a 0.25×0.25 hitbox, tracking range 8, and update interval 1. Renderer registration is isolated in a `Dist.CLIENT` mod-bus subscriber. These are source-level observations, not dedicated-server/runtime proof.
- `ModEffects` registers Auric Charge but no Auric Exhaustion. The five-minute Exhaustion mechanics and the root-level icon's authorization/ownership are not established. No effect or asset was added.
- The reference JAR's only supported God Slayer Inferno detail remains a 100-tick duration. Trigger, direct/proximity application, mechanics, damage/attributes, stacking/refresh, icon, and client visuals remain **UNVERIFIED**.
- Revive behavior remains chestplate-only, 10 health restored, 300-tick Auric Charge, and a 6,300-player-tick persistent lockout copied on `PlayerEvent.Clone`. No focused automated test framework exists in the current repository tree; no tests were added.


## Auric recipe and CI follow-up — 2026-12-24

- Build #844 (Actions run ID 51628051069, commit d4d47d810d5b2b1ddb07eb9f75b7d8660d701b74) completed successfully. Resource validation and Gradle JAR packaging passed; the full workflow completed without failed steps. This is not runtime verification.
- Active ModItems registers Auric Tesla helmet, chestplate, leggings, boots, and Auric Codex. It does not register an Auric ingot/ore/raw material or an Auric boss-drop item. Existing Exo progression items are not evidence of Auric recipe dependencies.
- Only auric_codex.json exists among Auric-named recipes. The four armor-piece recipes remain MISSING. ModArmorMaterials.AURIC_TESLA explicitly uses Ingredient.EMPTY; repair remains MISSING.
- The workflow exported reference item/spell data artifacts, but no authorized method-level recipe inspection was established in this pass. Exact RoACW armor recipe ingredients and repair item remain UNVERIFIED/BLOCKED. No recipes or repair ingredient were invented.
- God Slayer Inferno remains known only to last 100 ticks; trigger, hit path, mechanics, stacking, and visuals are UNVERIFIED. Dart acquisition/proximity target-class mismatch remains UNVERIFIED. Auric Exhaustion remains unregistered with unknown mechanics and unverified icon authorization.
- Active 41-bone/74-cube runtime model and renderer wiring remain as documented; all actual fit and visual behavior requires client testing.



## Auric Tesla evidence checkpoint — 2026-12-24 (CI #844)

- CI #844 / run ID `51628051069` completed **success** for commit `d4d47d810d5b2b1ddb07eb9f75b7d8660d701b74`. Resource validation and Gradle JAR build passed. No failed job steps were reported; this does not verify gameplay.
- God Slayer Inferno: still only the 100-tick duration is supported by the current evidence. Trigger, direct-hit versus proximity-hit application, effect payload, damage/attribute changes, stacking/refresh, visuals, and icon remain UNVERIFIED. No implementation change.
- Dart targeting: acquisition remains Monster-only while proximity/collision accepts LivingEntity. Owner/alliance checks, server-side target logic, and client renderer separation remain source-inspected; reference parity and dedicated-server/multiplayer runtime behavior remain UNVERIFIED. No predicate change without reference evidence.
- Revive remains chestplate-only, restores 10 health, grants 300 ticks of Auric Charge, and uses a persistent 6,300-player-tick lockout copied by PlayerEvent.Clone. The separate Auric Exhaustion effect is not registered; root-level icon presence does not authorize its use or establish mechanics.
- No suitable existing automated test framework/source directory was found; Gradle test has previously reported NO-SOURCE. No disruptive test framework was introduced.



## Follow-up verification — 2026-12-24 (CI #856)

- CI #856 / run ID `51628496196` completed **success** for commit `030e6bd842c96289c07a1bd1116d969bf0a831d8`. Build job passed; no failed steps reported. No in-game or dedicated-server test was performed.
- God Slayer Inferno remains UNVERIFIED beyond its 100-tick duration. No new authorized method-level reference evidence was available; trigger, hit path, payload, damage/attributes, stacking/refresh, visuals, and icon remain unknown.
- God Killer Dart remains unchanged. Acquisition uses Monster while proximity/collision accepts LivingEntity; no exact reference evidence resolves that difference. Server-authoritative target/damage logic and client renderer separation are source-inspected, but dedicated-server and multiplayer behavior remain UNVERIFIED.
- Revive remains chestplate-only, 10 health restored, 300-tick Auric Charge, persistent 6,300-player-tick lockout copied through PlayerEvent.Clone. No separate Auric Exhaustion effect is registered. Root-level icon assets do not establish asset authorization or mechanics.
- No test framework was introduced; repository has no test source tree and prior Gradle test output reported NO-SOURCE.


## Auric lifecycle follow-up — 2026-12-24

- The reference JAR's Auric Charge lifecycle applies 6,000 ticks of harmful Auric Exhaustion when Charge expires or is removed.
- The reference Exhaustion effect has no curative items and no separate periodic damage behavior.
- Ashen Remnants now registers `auric_exhaustion` and applies it from both NeoForge effect-expiry and effect-removal events. Its cure set is cleared through NeoForge 1.21.1 `fillEffectCures`.
- Existing chestplate-only revive behavior, 300-tick Auric Charge, persistent 6,300-player-tick cooldown, and PlayerEvent.Clone persistence were preserved.
- No projectile/combat behavior changes remain from this checkpoint. Other unverified abilities are not marked complete.
- The Exhaustion icon is not wired into active resources: root-level image files are not treated as approved runtime assets without provenance confirmation.
- No in-game, dedicated-server, or multiplayer test was performed.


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
