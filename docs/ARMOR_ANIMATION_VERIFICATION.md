# Armor animation verification

Reference: supplied RoACW 1.2.4 JAR, inspected directly. No build or gameplay test performed.

- `assets/roacw/animations/auric_tesla_armor.animation.json` contains an `idle` loop with no bone keyframes. Do not assume this file supplies a moving animation. Verify the model's pose and renderer binding separately.
- `assets/roacw/animations/item/armor/distorted_envoy_armor.animation.json` contains `idle`, `transform` (1.3333 seconds), and `jaw_idle` (2.5-second loop). This is a different source armor; do not apply it to an active set without a verified mapping.

## Acceptance checks

For each approved armor set, verify source model, texture, equipment slot, and animation binding. Check equip/unequip, walking, running, crouching, and first- and third-person rendering. Confirm bonuses apply only when intended and are removed on unequip; test multiplayer synchronization. Record actual in-game results separately from implementation and compilation.

The active sets are Catastrophe, Cataclysm, Auric Tesla, Demonshade, and Exo-Tech. Do not infer source mappings from filenames alone. Ashen Plate and Voidweave remain excluded. Check redistribution rights before copying source assets.
