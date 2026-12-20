# Ashen Remnants — Confirmed Project Requirements

These requirements were confirmed by the project owner on 2026-12-20. Treat them as the working acceptance criteria for future implementation.

## Direction and scope

- Build a faithful recreation of the reference mod's content and progression, with original Ashen Remnants additions only when the owner approves them.
- Keep the reference progression and difficulty as close as practical.
- Implement the eight specified boss encounters only: Desert Scourge, Calamitas Clone, Leviathan + Anahita (one encounter with two entities), Providence, Devourer of Gods, Yharon, Exo Mechs, and Supreme Witch, Calamitas.
- Do not add major world-generation changes.
- Preserve compatibility with Iron's Spells 'n Spellbooks, Create, Accessories, and other compatible magic mods; keep optional compatibility optional where possible.
- Target Minecraft 1.21.1, NeoForge 21.1.266, Java 21.

## Visual fidelity

- Use the supplied screenshots and videos as the visual reference for all matching armor sets, weapons, and encounters.
- Reproduce recognizable reference designs as closely as possible: silhouette, proportions, color placement, armor plate layout, helmet/face details, shoulder and limb shapes, and signature visual effects.
- Use detailed Minecraft-style 3D models, not generic flat/vanilla armor as the final presentation.
- Create original implementation files and newly authored assets; do not transplant reference-mod source code or proprietary asset files.
- Auric Tesla and Demonshade: preserve their reference appearance; redesign their abilities.
- Other armor sets should have unique full-set bonuses, custom 3D models, glowing effects, and matching weapons/accessories.
- Visual effects requested: glowing armor, weapon trails, spell particles, boss attack effects, animated textures, and custom sound effects.

## Exo-Tech — first implementation priority

- Reproduce the circled Exo-Tech armor in the supplied 2026-11-28 screenshot as closely as possible.
- Match its bulky layered silhouette, dark gray/charcoal plating, teal/cyan mechanical accents, red details, yellow/cyan energy features, helmet/visor, and distinct shoulder/arm/torso/leg/boot shapes.
- Complete all four pieces: helmet, chestplate, leggings, and boots.
- Use detailed custom 3D geometry, correct equipped rendering, inventory icons, original detailed textures, and emissive/animated details where supported.
- Create automation is mandatory for every Exo-Tech armor piece.
- Exo-Tech should be one of the strongest sets, not necessarily the strongest.
- Each armor piece must have its own distinct ability; the full set may also have a coherent set bonus.
- Validate Create recipes, progression gating, multiplayer behavior, spell registration, and survival acquisition of Exo Discharge.

## Combat, bosses, and multiplayer

- Match each reference boss's actual phases and progression behavior as closely as evidence allows.
- Preserve reference-level boss difficulty.
- Support multiplayer for 2–4 players.
- Boss encounters need custom 3D models, animations, boss bars, sounds, particles, attacks, and appropriate summon items and progression drops.
- Weapons need unique special attacks, custom attack animations, boss-specific weapons, and projectile abilities.
- Recreate reference spells as closely as practical.
- Use boss-drop materials and Create machines in progression and crafting.
- No additional bosses beyond the eight listed.

## Release quality

- Final release should have no placeholder assets and no unfinished advertised features.
- Prefer correctness and completeness over speed.
- Verify builds and automated checks; separately identify anything that still requires in-game or multiplayer testing.
- Do not claim an implementation is complete or functional based only on compilation.
- Work directly on `main`, as explicitly requested by the owner.
