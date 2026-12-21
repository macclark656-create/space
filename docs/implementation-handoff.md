# Ashen Remnants — implementation handoff

Updated: 2026-12-20

This document turns the owner's Issue #3 and `PROJECT_REQUIREMENTS.md` into an implementation sequence based on the repository state recorded in `PROGRESS.md`.

## Rules that must not be broken

1. Target Minecraft 1.21.1, NeoForge 21.1.266, Java 21.
2. Preserve the eight approved encounters and seven named armor sets. Do not add or rename bosses.
3. Keep The Leviathan + Anahita as one combined encounter containing two entities.
4. Each boss needs its own unique summon item. Bosses spawn in the world; no special arenas.
5. Use the original Remnants of a Cruel World 1.2.4 JAR as the primary implementation reference, alongside the owner's screenshots and videos. Inspect the JAR before implementing a feature or creating an asset.
6. Reuse matching JAR models, textures, animations, sounds, and other suitable assets wherever permitted. Create replacements only when the JAR has no suitable match or reuse is not authorized. Never transplant proprietary source code.
7. Audit Ashen Remnants for duplicate or overlapping files, registrations, items, recipes, features, and systems. Keep one authoritative implementation for each intended feature; remove duplicates only after checking references and dependencies. Do not delete source-JAR contents as part of this cleanup.
8. Do not add unapproved content, replacement designs, or unrelated redesigns.
9. Keep implementation, successful compilation, and in-game verification as separate status levels.
10. Work on `main`, as the owner requested. Keep changes small and buildable.

## Current verified baseline

- CI build run #50 passed on 2026-12-20, including dependency setup, resource validation, Gradle build, and artifact upload.
- Ashen Plate and Voidweave foundations exist.
- Exo-Tech armor items, Create mechanical-crafting recipes, Exo Mechs Core item, and Exo Discharge spell registration exist.
- Exo-Tech currently has initial passive effects: visor night vision, cuirass resistance, greaves jump boost, and treads slow falling.
- Boss progression/persistence and a generic summon-item framework exist.
- No in-game or multiplayer verification is recorded. There are no automated gameplay tests.

## Implementation order and acceptance checks

### 1. Audit duplicates, then finish Exo-Tech

- First inspect existing registrations, recipes, assets, and systems to identify duplicate or overlapping implementations. Resolve references before removing anything.
- Replace flat item presentation with four reference-matched inventory icons and detailed Minecraft-style 3D armor geometry.
- Implement the matching equipped renderer; verify armor positioning and visibility in first- and third-person.
- Create detailed textures and supported emissive/animated effects.
- Turn the four initial passive effects into deliberate, tested piece abilities with clear player feedback; keep the full-set bonus coherent and balanced.
- Implement the Exo Mechs encounter drop for `exo_mechs_core`, and verify the crafting gate in survival.
- Add a survival acquisition route for Exo Discharge.
- Test all four Create mechanical-crafting recipes and automation chains in-game.

**Done means:** all four pieces craft through the intended Create route, require progression material, render correctly in inventory and equipped, abilities work on server and client, and spell acquisition works in survival.

### 2. Remaining armor sets

Implement Catastrophe, Cataclysm, Auric Tesla, and Demonshade in the approved progression order. Preserve the reference silhouettes and color placement. Auric Tesla and Demonshade ability redesigns do not authorize visual redesigns. Demonshade must be rebuilt from the owner's supplied sprite; previously rejected generic drafts are not approved.

For Ashen Plate and Voidweave, retain the existing foundations while completing reference-matched visuals, effects, gear, and in-game checks.

### 3. Boss encounters

Implement only these eight, in the established order: Desert Scourge; Calamitas Clone; Leviathan + Anahita; Providence; Devourer of Gods; Yharon; Exo Mechs; Supreme Witch, Calamitas.

For each encounter: verify reference appearance, movement, attack patterns, phases, targeting, transformations, boss bar, sounds, particles, drops, summon item, progression unlocks, despawn/death handling, and multiplayer behavior. Use the Calamity Wiki and the supplied videos/screenshots as behavior references. Do not treat a registered entity or summon item as a finished boss.

### 4. Weapons and spells

Use the audited source-asset inventory to identify matching reference geometry, textures, animation metadata, projectile visuals, particles, and sounds. The user's Blockbench tests reported successful imports for 12 weapons and the spell/projectile test pack; this is model/texture compatibility evidence only, not in-game renderer or combat verification.

Implement original compatible assets where redistribution is not authorized. Recreate signature weapon attacks, projectiles, spell behavior, animation timing, sounds, and effects. Integrate with Iron's Spells where specified.

### 5. Release verification

- Clean CI build and resource validation.
- Client and dedicated-server startup.
- Inventory/equipped model and emissive rendering.
- Survival crafting and Create automation.
- Boss summon, AI, phases, drops, progression, persistence, and multiplayer for 2–4 players.
- Spell and weapon behavior.
- Record exact game/dependency versions and any known limitations.

## Immediate blockers / decisions

- The Exo Mechs Core has no implemented boss drop because Exo Mechs does not yet exist.
- The repo metadata currently declares Create and Accessories as required dependencies; review optional compatibility behavior.
- The source asset inventory records all 59 geometry paths; exact supporting texture, animation, and sound path mapping may still need feature-specific inspection.
- No in-game test evidence is recorded.
- The root `Create-Cosmonautics-main.zip` needs a necessity/licensing review before removal.

## Asset handling note

The source JAR is the fidelity reference. Record exact source paths and permission status when handling assets. Where redistribution rights are unclear, create original assets that match the reference rather than copying the source file.

## Communication note

The owner already understands the source JAR's licensing status and the restriction on redistributing its assets. Do not repeatedly bring up this explanation in every new chat or routine project update. Mention it only when it directly affects a specific implementation, asset-handling, or release decision.
