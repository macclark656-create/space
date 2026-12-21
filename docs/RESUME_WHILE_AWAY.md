# Resume Note — Ashen Remnants

Last updated: 2026-12-21
Repository: https://github.com/macclark656-create/space
Branch: `main` only

## Owner's latest instruction

The owner asked to use the supplied RoACW 1.2.4 JAR as the basis for the remaining armor, spell, weapon, and animation work, and asked that this note be left because they will be away for a while. Preserve the source designs and pairings; do not substitute generic designs or make unapproved creative changes.

## How to use the source JAR (owner clarification)

The owner clarified: **use the JAR as a reference**. Treat it as the visual and technical reference for appearance, model proportions, UV/texture layout, animation intent, effects, weapon/spell identity, and source-to-feature mapping. Inspect the archive deeply and use it to guide faithful, newly authored Ashen Remnants implementations. Do not treat the JAR as a source to bulk-extract and redistribute exact protected files: it declares `license="All Rights Reserved"`, and no separate redistribution permission has been provided. Preserve the reference's recognizable design language and behavior as closely as practical while authoring original project assets/code. Do not invent unrelated redesigns.

## Work scope to resume

1. **Armor:** finish Exo-Tech rendering first; preserve the current Mars geometry/texture already in the repository. Verify GeckoLib 4.9.6 API compatibility, client/server classloading, armor slot alignment, animation hookup, and separate glow-mask rendering. Then map the remaining source armor models to the seven approved Ashen Remnants sets only where the mapping is supported by project instructions; do not guess.
2. **Weapons:** inventory all 12 source weapon geometries and their matching base textures, glow masks, item icons, and animations. Map each only to an approved Ashen Remnants weapon or explicitly mark it as an unassigned source reference. Implement item registrations, renderers, behaviors, recipes, sounds, and progression in small buildable steps.
3. **Spells/projectiles:** map the source spell and projectile models, textures, animation definitions, particles, and sounds. Connect them to approved Iron's Spells registrations and projectile/entity behavior. Keep creative-only test access distinct from survival acquisition.
4. **Animations:** inventory animation files and exact controller/animation identifiers for armor, weapons, spells, summons, and entities. Connect only verified compatible definitions; do not use a STOP/no-op controller as a completed animation integration.
5. **Bosses and progression:** implement the approved encounters and their unique summoning items, drops, loot, progression gates, and 2–4 player scaling. Leviathan and Anahita remain one combined encounter with two entities.
6. **Verification:** after each coherent slice, run the resource validator and GitHub Actions build. Keep source-present, build-verified, in-game-verified, and multiplayer-verified statuses separate.

## Current checkpoint

- Latest known main checkpoint before this note: `61dd9ca02308755ff98d9d56ff917952d0ce8636`.
- Latest known CI run #109 passed resource validation, Java 21 setup, Gradle JAR build, and artifact upload. This verifies build/package only, not in-game behavior.
- Exo-Tech currently has four registered armor pieces and a first-pass GeckoLib renderer referencing the Mars model. The renderer returns no animation resource; the item controller returns STOP; glow-mask emissive rendering is not implemented. No in-game equipped-player verification is recorded.
- The Exo-Tech item sprites still need a proper approved solution. The source JAR's 16x16 Mars and Auric Tesla item icons are reference material only unless redistribution permission is confirmed.
- The JAR inventory is recorded in `docs/source-jar-asset-inventory.md`; armor details are in `docs/source-armor-asset-inventory.md`; the latest extraction audit, selected animation identifiers, and implementation gaps are in `docs/roacw-reference-extraction-audit.md`.

## Rules while resuming

- Work only on `main`; fetch the latest branch head before each Git write.
- Keep commits focused and buildable. Do not claim a whole category is finished because files are registered or copied.
- Do not invent mappings, abilities, attacks, recipes, or boss behavior that have not been approved.
- Do not overwrite the original Mars geometry, base texture, or glow mask already in the repository.
- Update `PROGRESS.md`, `KNOWN_ISSUES.md`, and this note after meaningful changes.


## Latest source extraction checkpoint — 2026-12-21

The supplied JAR was inspected and 550 resource files were extracted into the temporary local inspection area (245 JSON, 230 PNG, 35 .mcmeta, 40 OGG). The extracted source resources were not bulk-added to GitHub. The new audit at `docs/roacw-reference-extraction-audit.md` records the exact checked source paths, 12 weapon geometry names, spell/projectile texture groups, 22 animation JSON paths, and selected animation identifiers.

Important implementation findings:
- Mars armor's `idle` animation has no bone channels; connecting that identifier alone will not animate the armor.
- The current Exo-Tech item controller still returns STOP and the renderer returns no animation resource.
- Mars glow-mask texture is present in mod resources, but no emissive render pass exists.
- Exo Discharge is implemented and registered, but its survival acquisition path is still missing.
- No spell geometry is yet connected to an Ashen Remnants projectile renderer.
- Do not map all 12 source weapons to existing project items by name similarity alone; check approved content and source behavior first.

Continue on `main`, starting with the Exo-Tech renderer lifecycle/client-server boundary and glow-mask pass, then Auric Tesla, weapons, spells/projectiles, and their exact animation pairings. Update the audit and progress after each verified slice. A successful CI build does not substitute for in-game verification.
