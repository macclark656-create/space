# Armor visual quality target — 2026-12-21

The owner explicitly requests that Auric Tesla and Exo-Tech be finished to a level they can be proud of, matching the quality and ambition of the detailed Exo-Tech reference rather than stopping at a basic renderer hookup or placeholder appearance.

## Required visual finish

- Treat the owner's supplied detailed armor reference as the visual target. Preserve its recognizable silhouette, layered construction, proportions, and distinctive details.
- Auric Tesla: keep and build on the existing GitHub Blockbench geometry and texture; improve their detail and runtime fit rather than replacing them with generic armor. Replace all four temporary golden-armor inventory sprites with correct, individually identifiable Auric Tesla item art. The RoACW JAR is a reference; because it declares All Rights Reserved, do not copy its protected PNGs into the distributable project unless the owner confirms authorization. Create original matching item sprites from the approved visual reference if permission is not established.
- Exo-Tech: inspect the actual in-game model against the intended detailed reference and fix the model, texture, slot alignment, inventory icons, glow/emissive treatment, and animation presentation as needed. Do not assume the existing Mars renderer or idle controller means the visual result is finished.
- Both sets: inspect helmet, chestplate, leggings, and boots separately in inventory and when equipped. Check front, side, and back silhouettes, texture UV alignment, armor-slot visibility, and how all four pieces read together.
- Keep the result recognizably Minecraft-style, detailed, coherent, and polished. Avoid generic vanilla placeholders, flat swatch textures, missing details, and rushed simplifications.

## Acceptance / verification

- Do not mark either set visually complete from JSON presence or a successful compile alone.
- Record resource validation, build/package, client startup, and actual in-game visual inspection as separate statuses.
- A successful build is not proof of visual quality. If in-game inspection cannot be performed in the current environment, state that limitation plainly and leave the visual verification unchecked.
