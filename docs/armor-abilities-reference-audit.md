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
- Ashen Remnants now launches all eight darts as server-spawned, no-gravity vanilla Arrow stand-ins (8.0 damage, 1.4 launch speed). A server-side homing tick begins after 6 ticks, turns toward the target by up to 14 degrees per tick, reacquires hostile targets every 5 ticks with a 10-block search radius growing by 6 blocks per second to 40, expires after 100 ticks without a target, and has a 200-tick maximum lifetime. The custom God Killer Dart entity/model, its 1.2-block proximity-hit behavior, and God Slayer Inferno effect are still not reproduced. Builds #690 and #691 passed for the homing and no-target-launch changes; gameplay remains untested.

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
- The reference implementation spawns Plague Bee waves every 100 ticks (5 seconds), 1–3 bees per wave, selecting hostile targets within 24 blocks. Ashen Remnants now spawns 1–3 vanilla Bee entities on that cadence when a hostile target is nearby. The approximation sets bee attack damage to 3 and applies the existing Plague effect for 200 ticks on a bee hit. This is not the reference custom homing projectile, and dedicated Plague Bee model/animation and jet booster visuals remain outstanding. Wave-spawn code passed build #689; bee hit-effect integration is pending build #696.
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

- Implemented in source: Auric revive and Auric Charge effect; Auric Dash with eight homing arrow approximations; Earthen Protection pulse; Plaguebringer bounded jet flight with timed vanilla-bee support waves; H/B/N keybinds and server payload. CI builds #689, #690, and #691 passed. Build #696 is pending for the bee hit-effect refinement.
- Mars bounded flight timer/status exists in source; latest CI status must be checked for the exact main commit.
- Arsenal shock protection remains unimplemented because the reference does not identify a narrowly targetable shock effect.
- Custom God Killer Dart entity/model/homing is not implemented; current eight projectile approximation uses vanilla arrows.
- Plague Bee waves and dedicated booster visuals are not implemented.
- Fearmonger and Distorted Envoy have no verified active ability to port.
- Catastrophe, Cataclysm, and Demonshade still need separate approved source references and item implementation.
- No in-game or multiplayer verification is recorded. CI compilation is not gameplay verification.

## Source integrity
No reference JAR source code or proprietary assets were copied into Ashen Remnants. This audit records behavior/constants only.
