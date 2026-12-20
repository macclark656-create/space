# TECHNICAL DOCUMENTATION

## Boss progression foundation

- boss/BossType: encounter ID, progression stage, environment rule and prerequisites.
- boss/AshenBoss: interface implemented by boss entities; exposes bossType().
- boss/BossProgressData: world-wide SavedData stored with the Overworld; exposes defeat tracking, prerequisite checks and final-pair completion.
- boss/BossEvents: listens for LivingDeathEvent, records defeated bosses and broadcasts a translated message.
- item/BossSummonItem: reusable summon item. Checks difficulty, progression, environment, duplicate active boss and spawn clearance. Consumes the item only after a successful spawn.
- command/AshenCommands: /ashenremnants bosses lists progression; /ashenremnants bosses mark <id> and /ashenremnants bosses reset are operator-only debug operations.

## Persistence and multiplayer

Boss defeat progress is stored per world, shared by players, and saved through Minecraft SavedData. This is intentionally not per-player progression.

## Validation status

This foundation is source-only until the CI build and in-game tests confirm API compatibility and behavior. Boss entities and summon-item registrations are not yet implemented.
