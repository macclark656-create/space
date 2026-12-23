# Auric Tesla Dash healing correction — 2026-12-23

## Change
- Replaced the fixed 16-health award per successful Auric Dash hit in `ArmorAbilityHandler.auricDash`.
- The handler now measures the target's combined health and absorption before and after the hit, then awards `10 + 20% × actual damage removed` for each successful hit.
- Knockback is now applied only when the hit succeeds.
- Preserved the 30-damage attack request, 4.0 dash movement, eight-dart launch count, 24-block target search, 30-second cooldown, and server-side activation.

## Reference basis
- Previously completed direct inspection of the uploaded RoACW 1.2.4 bytecode confirmed the Auric Dash heal rule: 10 health plus 20% of damage dealt.
- This is a focused correction based on that recorded bytecode finding, not a claim that the entire reference JAR has been audited in this session.
- The JAR is All Rights Reserved; no reference code or assets were copied.

## Files changed
- `src/main/java/com/ashenremnants/ability/ArmorAbilityHandler.java`

## Validation
- Source change committed to `main`.
- Build and CI status: pending recheck.
- Client, dedicated-server, in-game, and multiplayer behavior: not verified.

## Remaining work
- Replace vanilla Arrow stand-ins with an independently authored custom homing dart, using the already documented source behavior as the specification.
- Recheck actual damage/healing behavior in game, including armor, absorption, damage cancellation, multiple targets, and healing caps.
- Continue the exact owner-approved armor order. Accessories remain paused.
