# Auric Tesla decorative idle — 2026-12-22

Added an original four-second looping animation to `animations/auric_tesla_armor.animation.json` and connected the GeckoLib controller in `AuricTeslaArmorItem`. The animation uses the existing runtime geometry's `maskDecor`, `pauldronDecorTilt`, and `pauldronDecorTilt2` bones, with subtle one-degree rotations. These names were checked against the runtime geometry. No source JAR assets were copied, and no Exo-Tech wearable model or combat behavior was changed.

The reference JAR's Auric Tesla idle has no bone channels; this is new decorative motion, not a reproduction of source animation. Check the resulting motion and slot alignment in the client. Build and in-game verification are pending; do not treat this as a completed armor set.
