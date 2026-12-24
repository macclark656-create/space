# God Killer Dart implementation — 2026-12-24

## Scope

Replace Auric Dash's eight vanilla Arrow stand-ins with a dedicated Ashen Remnants entity and original client presentation. Reference JAR is All Rights Reserved; this change uses independently written code and original art only.

## Implemented in source

- Registered GodKillerDartEntity as ashenremnants:god_killer_dart.
- Auric Dash creates eight custom darts, including when no target is initially found.
- Server-authoritative target steering starts after 6 ticks and caps each turn at 14 degrees per tick.
- Launch speed is 1.4; direct/proximity hit damage is 8.
- Target selection begins with the 24-block hostile search performed by ArmorAbilityHandler.
- Proximity-hit checks use a 1.2-block expanded collision area; a dart is discarded after one hit.
- A dart that never acquires a target expires after 100 ticks. A dart with a target has a 200-tick maximum.
- If its target becomes invalid/unavailable, the dart clears the stale UUID and attempts reacquisition every 5 ticks. Search radius starts at 10 blocks, grows by 0.3 blocks per tick (6 blocks/second), and caps at 40 blocks.
- Original model geometry, client renderer, and 32×16 gold/brass/cyan texture are included. No reference geometry or texture was copied.

## Reference facts retained

Existing archive notes record: eight darts; 24-block initial target search; 8 damage; 1.4 launch speed; 6-tick homing delay; up to 14 degrees of steering per tick; 200-tick maximum life; 1.2-block proximity hit; 100-tick no-target maximum; reacquisition every 5 ticks with 10-to-40-block search growth at 6 blocks/second; and a 100-tick God Slayer Inferno duration.

## Remaining gaps

- God Slayer Inferno's exact trigger and effect mechanics are not sufficiently described in the current audit. It is not implemented by guessing.
- No in-game, dedicated-server, or multiplayer runtime verification has been performed.
- CI #765 passed for the custom model/renderer/texture on commit ecbd94eecc6b86d23b7496429d5eea5fedd77ffa. CI #772 found an invalid Java comparison in the retarget predicate; the impossible comparison was removed in commit f0b92cd812026696ac29f441c56eabd46a746632. Follow-up CI #778 was in progress when this note was written.
- Four Auric armor crafting recipes remain missing from the current project data tree; recipe materials and progression must be confirmed before adding them.

## Auric Tesla preserved behavior

The existing Dash speed, 600-tick cooldown, forward hit, 1.2 knockback, and corrected 10 health plus 20% measured damage healing were preserved. The revive remains chestplate-only, restores 10 health, applies 300 ticks of Auric Charge, and uses a total 6,300-tick lockout (15-second charge plus five-minute exhaustion).

## Verification boundary

A successful Gradle build confirms compilation and packaging only. It does not prove projectile feel, visuals, armor fit, client rendering, dedicated-server startup, or multiplayer behavior.
