# Exo-Tech idle animation

Date: 2026-12-20

## Change
- Added an original looping GeckoLib animation for the Exo-Tech/Mars armor.
- The animation gives the two helmet antenna bones a restrained alternating sway and adds a very small movement to the chest core.
- Connected the animation resource to the Exo-Tech GeoModel and changed its item controller from STOP to the looping idle animation.
- Kept the existing geometry, pivots, UVs, base texture, and separate glow-mask rendering unchanged.

## Verification boundary
- The animation JSON and bone identifiers were authored against the existing Mars geometry in this repository.
- GitHub Actions build and resource validation are the next checks.
- Visual timing and bone behavior still require an in-game client test; this change is not claimed as runtime-verified.
