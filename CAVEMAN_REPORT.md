# Cave Man Report — Auric Tesla — 2026-12-24

## What works in the code
- Auric Dash makes 8 special darts.
- Darts chase monsters after 6 ticks.
- Darts turn at most 14 degrees each tick.
- Darts deal 8 damage and start at speed 1.4.
- Darts look for the first target within 24 blocks.
- If the target goes away, darts look again every 5 ticks.
- The new search starts at 10 blocks and grows to 40 blocks.
- Darts check for close hits within 1.2 blocks.
- No-target darts disappear after 100 ticks. Maximum life is 200 ticks.
- Darts have their own model and texture.
- Darts leave electric sparks and make electric impact particles.
- Auric revive and Dash code are present.
- Four armor pieces, four item pictures, armor model, armor texture, and glow mask exist.

## Build checks
- CI #783 passed for the previous source checkpoint. Java compile and JAR build passed.
- CI #784, #785, and #786 passed for the new distance and impact changes. #786 checked resources, compiled Java, and built the JAR. Automated test sources are absent.
- No game test has been done.

## Not done
- God Slayer Inferno: only the 100-tick duration is known. What it does and when it triggers are still unknown.
- Auric armor crafting recipes are missing.
- Armor fit, glow, and animation need an in-game check.
- Caped/capeless armor selection needs a decision/check.
- Dedicated-server and multiplayer tests are not done.

## Simple status
- Special darts: IMPLEMENTED IN SOURCE.
- Dart model and texture: IMPLEMENTED IN SOURCE.
- Dart build: previous checkpoint PASS; latest changes UNVERIFIED.
- God Slayer Inferno: UNVERIFIED.
- Auric armor recipes: MISSING.
- Game testing: UNVERIFIED.

**Armor look check**
- The real runtime armor model has 41 bones and 74 cubes.
- The armor texture is 256 by 256.
- Four separate inventory pictures exist.
- A cyan glow mask exists and the renderer has a glow layer.
- A small idle animation moves mask and shoulder details.
- The current model includes a cape. A capeless switch is not connected.
- The game still needs to be opened to check how all this looks.


**Revive cooldown fix**
- The 5 minute 15 second cooldown now counts while the player is in the game.
- Logging out does not burn the cooldown away.
- Cooldown data is copied when the player respawns.
- The 15-second Charge still works.
- The separate Exhaustion icon/effect is not copied yet because its exact behavior and a proper original icon are not confirmed.
- CI #812 passed for the timer change. CI #813 passed for the respawn fix. Resource checks, Java compile, and JAR build passed.
