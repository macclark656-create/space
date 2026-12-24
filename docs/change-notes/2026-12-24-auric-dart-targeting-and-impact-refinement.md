# Auric God Killer Dart targeting and impact refinement — 2026-12-24

## Changes

- Initial target acquisition now enforces a true 24-block distance in addition to the existing hostile-target and line-of-sight filters.
- Reacquisition now enforces the current 10-to-40-block search radius by squared distance as well as its bounding-box query.
- Proximity hit checks now enforce the 1.2-block distance rather than relying only on an expanded AABB.
- Successful entity hits create a short original electric-spark and End Rod impact burst.
- Block impacts create a short original electric-spark burst.
- Existing server-authoritative target selection, steering, and damage are unchanged. The existing spark trail is retained.

## CI

- Run #784 passed on cb6c04f902e06fe93f5c817da266b3f4ac90a960.
- Run #785 passed on 9b7fc5e2086abb40a962027432e457d061a21678.
- Run #786 passed on 91c8c5d1f55c0d8de53c6b1baae0e39ebdcde6ac.
- Resource validation reported 396 JSON resources and 23 Bedrock geometry files validated, including Auric Tesla armor-root/parent/cube/texture checks.
- Gradle compileJava, JAR packaging, and build succeeded. Gradle test reported NO-SOURCE; there are no automated Java test sources in this project checkpoint.

## Unresolved

- God Slayer Inferno duration is documented as 100 ticks, but its trigger, effect mechanics, stacking/refresh rules, and visuals remain unverified. It was not implemented by guessing.
- Auric armor piece recipes remain missing; only auric_codex.json is present among Auric-named recipes. Repair ingredient remains empty pending approved progression materials.
- In-game visuals, collision behavior, dedicated-server startup, and multiplayer remain unverified.
