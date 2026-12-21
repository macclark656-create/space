# Ashen Remnants — Project Checklist

Target: Minecraft 1.21.1 · NeoForge 21.1.266 · Java 21  
Primary branch: `main`  
Reference: Remnants of a Cruel World 1.2.4, approved screenshots/videos, and the Calamity Wiki.

This checklist tracks implementation separately from compilation and in-game verification. A checked asset-approval item does not mean the feature is integrated or playable.

## 1. Project foundation

- [x] Confirm target Minecraft, NeoForge, and Java versions.
- [x] Record the approved project scope and acceptance criteria in Issue #3.
- [x] Locate the reference geometry and PNG texture assets in the repository.
- [x] User approved the source geometry as-is.
- [x] User approved the source textures as-is.
- [ ] Audit source-to-working-copy mappings and record provenance for every reused asset.
- [x] Resource validation is included in CI, including Bedrock geometry structure and imported Mars texture-dimension checks.
- [ ] Verify clean client and dedicated-server startup in the target environment.

## 2. Armor sets

### Source asset handling
- [x] Preserve approved source geometry without redesign or replacement.
- [x] Preserve approved source textures and glow masks without repainting or replacement.
- [ ] Map every armor model to its correct texture, glow mask, and material setup.
- [x] Package the Mars armor source geometry, base texture, and glow mask under the mod resource tree without altering originals.
- [ ] Verify UV alignment, transparency, and emissive rendering in-game.

### Exo-Tech
- [x] Register the four Exo-Tech armor items.
- [x] Add armor material and attribute modifiers.
- [x] Add initial distinct server-side passive effects for each piece.
- [x] Add full-set modifiers.
- [x] Add four Create mechanical-crafting recipes requiring Exo Mechs Core.
- [ ] Integrate the approved detailed 3D equipped model.
- [ ] Replace temporary/basic item art with reference-matched art.
- [ ] Finalize and test the four player-facing abilities and full-set bonus.
- [ ] Implement Exo Mechs Core as an actual Exo Mechs encounter drop.
- [ ] Add survival acquisition for Exo Discharge.
- [ ] Test crafting, abilities, armor rendering, and progression in-game.

### Remaining armor sets
- [ ] Catastrophe — items, model, textures, stats, abilities, recipes, and testing.
- [ ] Cataclysm — items, model, textures, stats, abilities, recipes, and testing.
- [ ] Auric Tesla — items, approved source model/textures, abilities, recipes, and testing.
- [ ] Demonshade — items, approved source model/textures, abilities, recipes, and testing.
- [x] Ashen Plate — foundation items, modifiers, and set bonus are present; complete verification.
- [x] Voidweave — foundation items, modifiers, and set bonus are present; complete verification.
- [ ] Verify all seven sets together for balance and progression.

## 3. Boss encounters

For each encounter: source-matched model and animations; entity registration; movement and targeting; attacks and phases; boss bar, sounds, particles, loot; unique summon item; world spawning without a special arena; persistence; multiplayer behavior; and in-game testing.

- [ ] Desert Scourge
- [ ] Calamitas Clone
- [ ] The Leviathan + Anahita — one combined encounter with both entities.
- [ ] Providence, the Profaned Goddess
- [ ] The Devourer of Gods
- [ ] Yharon, Dragon of Rebirth
- [ ] The Exo Mechs
- [ ] Supreme Witch, Calamitas

Shared boss requirements:
- [ ] Verify appearance, movement, attacks, phases, and fight behavior against references.
- [ ] Give every boss its own unique summoning item.
- [ ] Ensure bosses spawn in the world and do not require special arenas.
- [ ] Implement boss drops and progression unlocks.
- [ ] Test encounters with 2–4 players.

## 4. Weapons, spells, and progression

- [ ] Inventory the approved weapons, accessories, spells, materials, and source assets.
- [ ] Implement each approved weapon's distinct attacks, animations, and projectile behavior.
- [ ] Complete approved spell behavior and Iron's Spells integration.
- [x] Register the Exo Discharge spell with Iron's Spells.
- [ ] Implement survival acquisition for Exo Discharge.
- [ ] Complete Create processing and mechanical automation recipes.
- [ ] Connect materials and drops to the correct boss progression.
- [ ] Verify recipes, loot, unlocks, and progression in survival mode.

## 5. Technical compatibility and quality

- [x] CI resource validation checks JSON syntax, duplicate keys, language entries, recipe type IDs, and local item-model texture references.
- [x] CI build run #50 succeeded (compilation/package validation only).
- [ ] Review Create and Accessories dependency handling; make compatibility optional where feasible and approved.
- [x] Add GeckoLib 4.9.6 to the Gradle runtime classpath and declare it in NeoForge mod metadata.
- [ ] Implement and register the client-side GeckoLib armor renderer.
- [ ] Verify client startup and rendering.
- [ ] Verify dedicated-server startup and server-side behavior.
- [ ] Verify world save/reload and boss progression persistence.
- [ ] Add automated tests for supported logic where practical.
- [ ] Run in-game tests for armor, weapons, spells, recipes, boss AI, drops, and multiplayer.
- [ ] Record bugs and known limitations with reproduction steps.

## 6. Release readiness

- [ ] No placeholder content presented as finished.
- [ ] No unapproved bosses, redesigns, or gameplay additions.
- [ ] All reused/new assets have documented provenance and correct licensing.
- [ ] All required content is implemented.
- [ ] CI build passes on the final commit.
- [ ] Client and dedicated server are tested.
- [ ] 2–4 player multiplayer is tested.
- [ ] Update README.md, PROGRESS.md, and changelog with evidence-based status.
- [ ] Package and test the release JAR.

## Status definitions

- **Approved:** the user has accepted the source/reference asset or design.
- **Implemented:** the code/assets for the feature exist and are connected.
- **Compiled:** the project builds successfully.
- **Verified in-game:** the feature has been tested in the target Minecraft environment.
- Do not treat one status as proof of another.

## Current next milestone

**Armor runtime integration:** map the approved source geometry and textures to the armor renderers, then verify model loading, texture paths, glow-mask behavior, and in-game appearance. Preserve the approved source assets.
