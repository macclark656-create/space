# CI conditional fix — 2026-12-21

## Failure
GitHub Actions run #279 passed resource validation and dependency retrieval, then failed at Java compilation with one error: `GearAttributeHandler.java:39: error: 'else' without 'if'`.

## Cause and correction
The previous cleanup removed the old Ashen Plate/Voidweave conditional branches but left the first remaining Exo-Tech branch starting with `else if`. Changed it to a standalone `if`, preserving the Exo-Tech and Hexbound Scepter attribute handling.

## Verification
- Fix commit: `776f3e841c4ca061934b915c99cabb51219f9d83`.
- The fix has been pushed to `main`.
- A successful build is not yet verified; wait for the workflow triggered by this commit.
