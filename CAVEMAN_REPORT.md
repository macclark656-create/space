# Cave Man Report — Auric God Killer Darts

**What changed**
- Before: Auric Dash threw 8 normal arrows.
- Now: Auric Dash makes 8 special God Killer Dart entities.
- Darts can turn toward a target after 6 ticks.
- Turn limit: 14 degrees each tick.
- Dart damage: 8.
- Dart speed at launch: 1.4.
- Dart lifetime: up to 200 ticks.
- No target? Still make all 8 darts. They fly forward and disappear later.
- Bad, dead, or missing target? Stop chasing it. Keep flying safely.
- Dash cooldown and dash movement were left alone.
- Dash hit, knockback, and corrected healing were left alone.

**What is not finished**
- The dart still looks like a normal Minecraft arrow. A new original model and texture are still needed.
- God Slayer Inferno is not added because its exact behavior has not been verified.
- Proximity-hit behavior is not added because its exact rules have not been verified.
- Full reference JAR audit is still PARTIAL.

**Checks**
- GitHub Actions build was started by the source commits. At the time this report was written, it was queued.
- No local Gradle build was run.
- No Minecraft test was run.
- Dedicated server and multiplayer behavior are not verified.

**Simple status**
- Custom dart entity: IMPLEMENTED IN SOURCE; build/runtime verification pending.
- Eight-dart volley: IMPLEMENTED IN SOURCE; runtime verification pending.
- Homing and lifetime: IMPLEMENTED IN SOURCE; runtime verification pending.
- Original dart art: MISSING.
- Inferno and proximity behavior: UNVERIFIED.


**Build update**
- The first CI build found a renderer compile error: ArrowRenderer is abstract.
- The renderer now has a concrete subclass that supplies the vanilla arrow texture.
- The dart lifetime boundary was corrected to allow the full 200 ticks.
- The next CI result is still pending. Do not call this build passed yet.


## New dart art update — 2026-12-24

- Dart no longer uses the Minecraft arrow model.
- It now has its own small dart shape: long body, pointed tip, and four fins.
- It has a new gold/brass and cyan texture made for this project.
- CI #754 passed before these art changes. CI #755, #756 and #757 are checking the new model, renderer, and texture. They were not finished at the last check.
- No Minecraft game test has happened yet.
- Inferno, close-range hit rules, and chasing a new target are still not verified.


**Build fix**
- CI found the new dart model was using an older Minecraft render method.
- The method was changed to the Minecraft 1.21.1 version.
- New CI run #761 is checking the fix. It has not passed yet.


**Second build fix**
- The model method was fixed, but the renderer was still calling the old method shape.
- The renderer now passes one packed color value in the Minecraft 1.21.1 format.
- CI run #765 is checking this latest fix.


**Auric armor check**
- Four armor pieces exist, with four separate inventory pictures.
- The armor has its own model, texture, animation, and glow layer in source.
- The four armor crafting recipes are not in the current data recipe folder. Their materials and boss progression are not guessed.
- The revive lockout is 5 minutes 15 seconds (6,300 game ticks), and the Auric Charge lasts 15 seconds.


## Dart behavior update

- The dart now checks close to itself for a target within 1.2 blocks and hits once.
- If it loses its target, it looks again every 5 ticks.
- Search starts at 10 blocks and grows by 6 blocks each second, up to 40 blocks.
- If it never gets a target, it disappears after 100 ticks.
- If it had a target, it can keep going up to 200 ticks while trying to find another.
- God Slayer Inferno lasts 100 ticks in the reference notes, but the exact effect behavior is not clear enough to copy yet. It is still not implemented.
- The custom dart shape and texture passed CI #765. The new retargeting code is waiting for its own build check.


**Retarget build fix**
- CI caught an invalid Java comparison between a monster and the dart itself.
- Removed that impossible check. Owner/alliance and living-target checks stay.
- A new build is checking the fix.
