# Demonshade Blockbench Draft 03

A new Minecraft-style 3D interpretation based on the small Demonshade sprite supplied by the project owner. This is not an extracted original model and is not yet approved or in-game tested.

## Files
- `demonshade_armor.geo.json` — Bedrock geometry import for Blockbench.
- The matching 128×128 texture and enlarged reference sprite are provided in the downloadable ZIP linked from Issue #3.

## Design direction
- Flame-like rising crest on the helmet (not animal ears or bear-like shapes).
- Dark charcoal armor with red, orange, and gold accents sampled from the supplied sprite.
- Face slit, chest flame emblem, shoulder plates, arm guards, greaves, and boots.

## Import
1. In Blockbench, choose **File → Import → Bedrock Geometry** and select `demonshade_armor.geo.json`.
2. Apply `demonshade_armor.png` from the ZIP as the texture.
3. Inspect the crest, face opening, chest emblem, shoulders, arms, legs, and boots.

## Status / limitations
- First-pass geometry draft; proportions and UV placement still need visual review in Blockbench.
- The reference sprite is only 36×56 pixels, so some details are ambiguous.
- This is a combined display/test model, not yet split into the three equipment items (helm, breastplate, greaves) or connected to a NeoForge armor renderer.
- Bright texture pixels are not emissive lighting. No in-game behavior or rendering has been verified.
