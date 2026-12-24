# Auric Tesla revive cooldown persistence — 2026-12-24

## Implementation

- Auric revive still restores 10 health and applies Auric Charge for 300 ticks.
- Added a persistent per-player remaining-tick counter for the full 6,300-tick lockout. It decrements during player ticks, so time spent offline does not consume the cooldown, matching the way status-effect durations pause while the player is offline.
- Kept the prior absolute game-time deadline as a compatibility fallback for player data created by older versions.
- Added PlayerEvent.Clone handling to carry Auric revive remaining ticks and existing armor ability cooldown keys into the replacement player entity after respawn/dimension clone.
- The same clone handler carries Dash, Earthen, and Plaguebringer cooldown deadlines. Active Plague flight is intentionally not copied into the new player entity.
- A temporary no-icon Auric Exhaustion effect stub was tested, then removed. The exact source effect payload and presentation were not established by the current audit, and the project does not yet have a verified original exhaustion icon. The cooldown timing is implemented without inventing effect modifiers or a missing HUD icon.

## Verification

- CI #812 passed after the cooldown-counter implementation and removal of the speculative effect stub.
- CI #813 passed for the PlayerEvent.Clone persistence change on commit 7f2a22d700ea420cb4b68eb4eaea96774fa5769c. Resource validation checked 396 JSON resources and 23 Bedrock geometry files; compileJava and JAR packaging passed. Gradle test is NO-SOURCE.
- No in-game relog, death/respawn, or multiplayer test has been performed.
