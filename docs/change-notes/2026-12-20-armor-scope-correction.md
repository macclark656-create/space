# Armor scope correction — 2026-12-20

## Source checked
- Owner-provided `roacw-1.2.4.jar`, reopened and inspected directly.
- GitHub master requirements: Issue #3.
- Current armor audit and work-order notes.

## Finding
- Archive contains 1,341 entries.
- Searches for `ashen_plate`, `ashenplate`, `ash_plate`, `voidweave`, and `void_weave` returned zero archive-path matches.
- The JAR's armor geometry resources include Arsenal T1, Auric Tesla, Distorted Envoy, Earthen Paladin, Fearmonger, Mars, and Plaguebringer. No Ashen Plate or Voidweave armor geometry or textures were found.
- No matching AshenPlate or Voidweave implementation identifiers were found in the current repository search recorded by the armor audit.

## Change
- Removed Ashen Plate and Voidweave from the active Ashen Remnants armor lineup.
- Active lineup is now Catastrophe, Cataclysm, Auric Tesla, Demonshade, and Exo-Tech.
- Updated GitHub Issue #3, the active work list, progress, known issues, and resume note to remove the old seven-set claim and the unsupported statement that Ashen Plate/Voidweave foundations existed.

## Scope and verification
- Documentation/scope correction only. No armor code or assets were deleted or newly implemented.
- The JAR is still a reference only and declares All Rights Reserved. Do not copy protected assets or compiled implementation into distributable project files.
- Source JAR filenames must not be mapped to planned Ashen Remnants set names without verification.
- No build or in-game test was required or performed for this documentation-only change.
