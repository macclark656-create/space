# Reference JAR inventory and armor comparison checkpoint — 2026-12-23

## Scope
Directly enumerated the uploaded `roacw-1.2.4.jar`, parsed every class-file structure, and compared the current `main` armor source for the first five scheduled sets.

## Confirmed archive inventory
- 1,341 ZIP entries
- 443 compiled class files; all class-file structures parsed successfully
- 3,496 methods and 1,902 fields indexed
- 379 JSON, 230 PNG, 40 OGG, 36 mcmeta, 5 other files
- JAR metadata: Forge 1.20.1; All Rights Reserved

## Confirmed project findings
- Auric dash healing is a fixed 16 health per successful hit; source reference is 10 health plus 20% of actual damage dealt.
- Auric darts remain vanilla Arrow approximations.
- Earthen pulse exists but needs lifecycle, recipient, visual, progression, and runtime verification.
- Plaguebringer support uses vanilla Bee stand-ins, not a custom Plague Bee; directional jet and booster visuals remain.
- Arsenal T1 self-shock protection remains blocked pending identification of the exact source effect.
- Mars / Exo-Tech requires in-game validation of cannon tracking/placement/lock-on and flight lifecycle.
- Fearmonger/Distorted Envoy are later in the required order; Catastrophe/Cataclysm/Demonshade remain final three and have no matching source-JAR armor item classes.

## Files updated
- `docs/REFERENCE_JAR_WORK_LIST.md`
- `docs/DEVELOPMENT_MILESTONES.md`
- `docs/ACTIVE_WORK_LIST.md`
- `docs/ARMOR_COMPLETION_AUDIT.md`
- `docs/RESUME_WHILE_AWAY.md`
- `PROGRESS.md`
- `KNOWN_ISSUES.md`

## Verification boundary
Archive inventory and class structure parsing are complete. Full method-by-method bytecode analysis and whole-mod feature comparison remain in progress. No build, client startup, dedicated-server startup, in-game rendering, or multiplayer test was performed as part of this documentation-only checkpoint.