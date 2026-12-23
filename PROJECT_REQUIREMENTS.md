# Ashen Remnants — Confirmed Project Requirements

These requirements include the owner-approved armor lineup expansion requested on 2026-12-23. Treat them as working acceptance criteria.

## Direction and scope
- Build a faithful recreation of the approved reference content and progression, with original Ashen Remnants additions only when the owner approves them.
- Keep reference progression and difficulty as close as practical.
- Implement the eight specified boss encounters only: Desert Scourge, Calamitas Clone, Leviathan + Anahita (one encounter with two entities), Providence, Devourer of Gods, Yharon, Exo Mechs, and Supreme Witch, Calamitas.
- Do not add major world-generation changes.
- Preserve compatibility with Iron's Spells 'n Spellbooks, Create, Accessories, and other compatible magic mods; keep optional compatibility optional where possible.
- Target Minecraft 1.21.1, NeoForge 21.1.266, Java 21.

## Approved armor lineup
The owner-approved Ashen Remnants armor lineup contains ten sets:
1. Catastrophe
2. Cataclysm
3. Auric Tesla
4. Demonshade
5. Exo-Tech / Mars
6. Earthen Paladin
7. Plaguebringer
8. Arsenal T1
9. Fearmonger
10. Distorted Envoy

Reference-source status matters: the supplied RoACW 1.2.4 JAR contains armor class groups for Auric Tesla, Mars, Earthen Paladin, Plaguebringer, Arsenal T1, Fearmonger, and Distorted Envoy. Its inspected armor package did not contain Catastrophe, Cataclysm, or Demonshade armor classes. Keep those three in the approved project lineup, but source their exact design/ability requirements only from other approved project references or explicit owner direction. Ashen Plate and Voidweave remain excluded.

## Armor ability requirements
- Preserve existing armor items, models, textures, recipes, attributes, and attacks.
- Every full-set ability must validate all four correct pieces on the server.
- A chestpiece-only ability must remain chestpiece-only only when the reference explicitly says so.
- Cooldowns and active durations must survive armor swaps, logout/relogin, death, and dimension changes as appropriate.
- Never revoke flight granted by another mod or game mode.
- Distinguish implemented, compiled, and verified-in-game status.

### Verified reference constants
- Auric Tesla revive: chestplate tooltip specifies lethal-hit revive to 5 hearts, Auric Charge, 5-minute cooldown. Dash: full set, eight God Killer Darts, compiled target search radius 24 blocks. Inspect complete bytecode for exact dash cooldown/damage/healing before final implementation.
- Earthen Paladin pulse: compiled values are 300 ticks (15 seconds), 1,200 ticks (60-second cooldown), and 10-block ally radius. Tooltip says 5 minutes; compiled values take precedence.
- Plaguebringer jet boost: compiled values are 400 ticks (20 seconds), 1,800 ticks (90-second cooldown). Tooltip says 5 minutes; compiled values take precedence.
- Mars: owner-approved Ashen Remnants flight is limited to 60 seconds airborne with 60 seconds recharge, requires all four Exo-Tech pieces, and must preserve other flight sources.
- Arsenal T1: inspect and protect only against the intended Arsenal weapon shock effect.
- Fearmonger and Distorted Envoy: audit classes, attributes, effects, and event handlers; do not invent abilities if absent.

## Visual fidelity
- Use supplied screenshots and videos as visual references.
- Reproduce recognizable silhouettes, proportions, color placement, plate layout, helmet details, and signature effects.
- Use detailed Minecraft-style 3D models, not generic flat/vanilla armor as final presentation.
- Create original implementation files and newly authored assets. The supplied RoACW JAR declares All Rights Reserved; do not transplant its source code or redistribute proprietary assets without permission.
- Auric Tesla and Demonshade preserve approved appearance requirements; redesign abilities only when already approved.
- Other sets need distinct bonuses, custom models, glow effects, and matching gear where source references exist.

## Exo-Tech
- Reproduce the owner-supplied Exo-Tech screenshot: bulky layered silhouette, dark gray/charcoal plating, teal/cyan mechanical accents, red details, yellow/cyan energy features, and distinct body-part shapes.
- Complete helmet, chestplate, leggings, and boots.
- Create automation is mandatory for every Exo-Tech armor piece.
- Each piece has a distinct ability; full set has its own coherent bonus.
- Crafting involves Create automation and Exo Mechs progression materials.

## Combat, bosses, and multiplayer
- Match each reference boss's actual phases and progression behavior as closely as evidence allows.
- Support 2–4 player multiplayer.
- Boss encounters need custom models, animations, boss bars, sounds, particles, attacks, and progression drops.
- Weapons need unique special attacks, animations, and projectile abilities.
- Recreate approved spells and integrate with Iron's Spells where specified.
- Use boss-drop materials and Create machines in progression.
- No additional bosses beyond the eight approved encounters.

## Release quality
- No placeholder content presented as finished.
- Verify builds and automated checks; separately identify work requiring in-game or multiplayer testing.
- Do not claim implementation is complete or functional based only on compilation.
- Work directly on main when requested by the owner.
