# CI compile reference cleanup — 2026-12-21

## Problem
GitHub Actions run #272 reached resource validation successfully but failed at Java compilation. The compiler reported stale references to removed Ashen Plate and Voidweave armor registrations, plus a missing `ASH_INGOT` item reference.

## Changes
- Removed obsolete Ashen Plate and Voidweave per-piece attribute branches and set-bonus checks from `GearAttributeHandler`.
- Changed the Ashen tool tier's unavailable repair ingredient reference to vanilla iron ingots so the enum compiles against the current item registry.
- Changed the creative-tab icon from the removed `ASH_INGOT` registration to the registered `EXO_ALLOY_INGOT`.

## Verification
- The failure log for run #272 identified 16 Java compiler errors from these stale symbols.
- GitHub Actions runs #273 and #274 were queued after the fixes were pushed.
- This note does not claim a successful Gradle build, packaged JAR, game launch, or in-game verification. Those remain pending until CI completes.
