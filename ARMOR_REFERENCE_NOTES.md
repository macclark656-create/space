# Armor Reference Notes

This file records the project's own visual references and implementation decisions. Create original geometry, textures, icons, and animations; do not copy third-party assets or implementation.

## Remnants of a Cruel World — visual direction

The supplied screenshots and clips establish the overall direction:
- Detailed, chunky Minecraft-style silhouettes with strong readable shapes.
- Layered armor plates, raised shoulders, large gauntlets/boots, and distinct helmet profiles.
- Controlled emissive accents that remain readable at normal Minecraft camera distance.
- Each set needs its own palette and silhouette.

The supplied images also include Catastrophe/Cataclysm armor references and other armor/weapon examples. They are style guidance, not assets to reuse.

## Auric Tesla — confirmed visual reference

The user identified the gold armor circled in the four-armor screenshot as Auric Tesla (second from the left). This is the authoritative visual target.

Observed details:
- Gold/amber layered plates and broad shoulder/forearm forms.
- Helmet with a dark face opening and bright cyan eyes.
- Bright pale-cyan chest accent.
- Dark waist/under-armor accents and gold leg armor.
- A distinct raised crest on the helmet.

Preserve these traits in an original Minecraft-style model and texture. Do not substitute the nearby dark or purple armor stands.

## Auric Tesla — implementation direction

The set is lightning-focused:
- A golden movement trail/afterimage while the complete set is worn.
- An active lightning ability with a readable charge-up, a short-range burst, and a cooldown.
- A defensive/utility effect that rewards timing rather than permanent invulnerability.
- Keep the set's ability and bonuses internally consistent with the mod's spell framework.

## Demonshade — on hold

No supplied image identifies Demonshade. Its appearance must not be inferred from another armor stand or screenshot. Do not model or implement Demonshade until an actual visual reference is available.

## Source verification status

- Auric Tesla screenshot identity confirmed by the user.
- Supplied screenshots and video links are recorded as project reference material; no unsupported video-specific animation or combat behavior is asserted.
- Demonshade has no supplied visual source.


## Uploaded reference archive: roacw-1.2.4.jar

The user supplied the Remnants of a Cruel World 1.2.4 JAR as an additional reference. Inspection confirms it contains Auric Tesla armor geometry, armor textures and a glow mask, item icons, an armor animation definition, Auric charge particle assets, and Auric dash/revival sound assets. Its animation definition includes an idle loop; the archive also contains Auric dash-related effect/resource names.

Important boundary: the archive declares its contents **All Rights Reserved**. Use it only to understand broad design intent, visual hierarchy, presentation, and gameplay themes. Do not copy, extract into this project, or adapt its model geometry, textures, sounds, animations, recipes, Java bytecode, or other assets/code. Ashen Remnants must use independently authored assets and implementation.

Reference implications for original Auric Tesla work:
- Preserve the user-confirmed gold armor identity, cyan energy accents, and prominent helmet crest.
- Build an original articulated armor silhouette with distinct helmet, torso, leg, and boot details.
- Treat the dash/charge theme as a gameplay direction; implement a fresh ability with original timing, effects, balancing, and code.
- The archive is an additional design reference, not a replacement for the user's screenshot confirmation or the project's Minecraft 1.21.1 / NeoForge target.
