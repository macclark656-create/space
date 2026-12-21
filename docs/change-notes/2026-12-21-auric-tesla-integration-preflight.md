# Auric Tesla integration preflight — 2026-12-21

## What was checked

- Reopened the independently authored Blockbench geometry and texture staged in the project.
- Confirmed the geometry declares a 128×128 texture atlas and contains 13 bones.
- The six root bones are named `head`, `body`, `rightArm`, `leftArm`, `rightLeg`, and `leftLeg`. The existing Exo-Tech GeckoLib armor model uses the conventional `bipedHead`, `bipedBody`, `bipedRightArm`, `bipedLeftArm`, `bipedRightLeg`, and `bipedLeftLeg` roots plus armor child bones. Auric Tesla's current draft therefore cannot safely be wired to the existing renderer pattern without a deliberate geometry/renderer compatibility pass.
- The reference JAR's Auric Tesla geometry has a different, much larger bone hierarchy. Its empty `idle` animation contains no bone channels and cannot supply visible motion.
- The source armor material reports protection values of boots 13, chestplate 18, leggings 16, helmet 13; durability multiplier 45; enchantment value 18; toughness 10; and zero knockback resistance. These are reference facts, not an instruction to copy the protected compiled implementation.
- The four source recipes depend on Cataclysm armor/items and a source-specific tech-armor tag. Those ingredients/tags are not yet confirmed as available in Ashen Remnants, so recipes must not be invented or ported blindly.

## Decision

Do not add Auric Tesla item registrations or a renderer against the current geometry draft yet. First perform a Blockbench/renderer compatibility pass that preserves the existing independently authored silhouette and texture while aligning the bone hierarchy and slot geometry with GeckoLib's armor expectations. Then validate the result in a client before adding progression. No Demonshade files were changed; Demonshade remains deferred.

## Verification

- Source and project JSON were inspected.
- No code or asset files were modified in this preflight.
- No Gradle build, client startup, or in-game rendering test was performed by this audit.
