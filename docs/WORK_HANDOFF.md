# Ashen Remnants — Work Handoff

Last updated: 2026-12-21  
Repository: https://github.com/macclark656-create/space  
Working branch: `main` only

## Project target

- Minecraft 1.21.1, NeoForge 21.1.266, Java 21.
- GeckoLib 4.9.6.
- Preserve the approved Remnants of a Cruel World reference assets and visual direction. Do not repaint, simplify, replace, or redesign source assets without approval.
- User wants a focused, short-turnaround project. Keep scope practical; do not promise a completion date that has not been validated.
- Treat GitHub as the source of truth. Put implementation notes, progress, known issues, and handoffs in this repository. Do not rely on local-only notes.

## Current repository checkpoint

Latest repository checkpoint before the new handoff documentation: `61dd9ca02308755ff98d9d56ff917952d0ce8636`. The handoff documentation itself has since been updated on `main`.

GitHub Actions history:
- Run **#106** (commit `3093111cc622ee40bd1b06e26d1b82fb13777fdb`) failed at Java compilation because the `ArmorItem.Type` switch omitted `BODY`.
- Fixed by adding an explicit unsupported `BODY` case in commit `3ff63033b7788de15c28390714388fed99488e8c`.
- GitHub Actions run **#109** completed successfully for `61dd9ca02308755ff98d9d56ff917952d0ce8636`; resource validation, Java 21 setup, Gradle JAR build, and artifact upload passed. This is build/package verification only, not in-game verification.

### Exo-Tech equipped armor renderer — first pass, not verified in-game

Files involved:
- `src/main/java/com/ashenremnants/registry/ModItems.java`
- `src/main/java/com/ashenremnants/item/ExoTechArmorItem.java`
- `src/main/java/com/ashenremnants/client/ExoTechArmorRenderer.java`
- `src/main/resources/assets/ashenremnants/geo/armor/mars_armor.geo.json`
- `src/main/resources/assets/ashenremnants/textures/armor/mars_armor.png`
- `src/main/resources/assets/ashenremnants/textures/armor/mars_armor_glowmask.png`

Current renderer references the Mars source geometry and base texture:
- `ashenremnants:geo/armor/mars_armor.geo.json`
- `ashenremnants:textures/armor/mars_armor.png`

The four Exo-Tech registry fields are typed as `DeferredItem<ExoTechArmorItem>` and use the `exoArmor(...)` helper. The helper now handles all `ArmorItem.Type` enum values; `BODY` is explicitly rejected because Exo-Tech only defines helmet, chestplate, leggings, and boots.

Renderer status:
- GeckoLib-backed armor renderer/item integration has been added in the latest commits.
- GeckoLib 4.9.6 API compatibility still needs CI/build confirmation.
- Dedicated-server classloading safety needs review.
- The source glow mask is present but an emissive render pass is not yet implemented.
- Animation controller currently does not play the source animation.
- No equipped-player in-game visual test has been recorded. Do not call the renderer complete.

## Immediate next actions

1. Start with `docs/RESUME_WHILE_AWAY.md` and fetch the latest `main` head before any edits.
2. Resolve Java/NeoForge/GeckoLib 4.9.6 compile or runtime issues before adding more renderer features.
3. Confirm client-only renderer registration does not cause dedicated-server classloading failures.
4. Test all four armor slots on a player model in-game and correct alignment/visibility.
5. Implement the Mars glow-mask emissive pass while preserving the original texture unchanged.
6. Connect the source model animation only after verifying the animation names and GeckoLib API.
7. Update `PROGRESS.md` and `KNOWN_ISSUES.md` after each meaningful verified change.

## Approved content and design constraints

- Eight boss encounters: Desert Scourge, Calamitas Clone, The Leviathan + Anahita (one combined encounter with two entities), Providence, Devourer of Gods, Yharon, Exo Mechs, Supreme Witch, Calamitas.
- Seven armor sets: Catastrophe, Cataclysm, Auric Tesla, Demonshade, Exo-Tech, Ashen Plate, Voidweave.
- Each boss has a unique summoning item; bosses spawn in the world without special arenas; boss sizes vary; multiplayer target is 2–4 players.
- Exo-Tech is the current priority. Each armor piece needs a distinct ability. Create automation is intended for every Exo-Tech piece. Exo Mechs Core is the progression gate; Exo Discharge needs a survival acquisition path.
- Do not invent unapproved content or assume a source model maps to an armor set without evidence/approval.
- Tesla and Demonshade references and the user's supplied project instructions must be followed when those sets are implemented.

## Additional user verification notes

- User reports six source armor models, all 12 weapon models, and the spell/projectile test pack import correctly in Blockbench using geometry first and matching texture second. This verifies Blockbench import only, not runtime rendering, emissive behavior, animation playback, or gameplay.
- Demonshade draft 03 exists but is not approved or Blockbench-tested; its supplied sprite remains the visual source of truth. Previous bear-like draft was rejected.
- User reports the six tested armor models should retain their original geometry, pivots, and UVs. Keep glow masks separate from base textures.

## Source asset facts

- Reference archive: RoACW 1.2.4 (1.20.1), supplied as `roacw-1.2.4.jar`.
- Source geometry files are Bedrock/Blockbench-style JSON; simply placing them in resources does not make Minecraft render them.
- Mars geometry and base/glow textures have been copied byte-for-byte into the mod resource tree.
- Auric Tesla source files are present in the source JAR inventory, including geometry, base/glow textures, and a capeless geometry variant.
- `docs/source-armor-asset-inventory.md` records the inspected source model inventory.
- Never overwrite original source assets during renderer work.

## Existing foundations and incomplete systems

- Ashen Plate and Voidweave foundations, modifiers, and set bonuses exist.
- Exo-Tech has four registered items, a material, attributes, passive per-piece effects, full-set modifiers, and four Create mechanical-crafting recipes requiring `ashenremnants:exo_mechs_core`.
- Exo Mechs Core is registered, but its boss encounter/drop is not implemented.
- Exo Discharge is registered with Iron's Spells; creative test scrolls exist, but survival acquisition is unfinished.
- Boss progression enum, persistent progression data, generic summon-item foundation, and debug command exist.
- Actual boss entity types, models, animations, AI, attacks, phases, boss bars, sounds, particles, loot, and unique summon items linked to real entities remain incomplete.
- Create and Accessories are currently required dependencies; optional compatibility is not complete.
- No multiplayer encounter test or full gameplay validation has been recorded.

## Verification rule

Keep these states distinct:
- **Source present**: code/assets exist in the repository.
- **Build verified**: current commit's CI build succeeds.
- **In-game verified**: tested in the target Minecraft/NeoForge environment.
- **Multiplayer verified**: tested with the intended 2–4 player setup.

Never promote a feature to a stronger state without the corresponding evidence.


## Latest owner handoff

The owner explicitly asked to use the supplied RoACW 1.2.4 archive as the basis for all remaining armor, spell, weapon, and animation integration, and said they will be away for a while. The detailed continuation checklist is in `docs/RESUME_WHILE_AWAY.md`.

The JAR declares `All Rights Reserved`. The request is recorded, but does not itself establish rights-holder permission to redistribute the archive's assets. Do not bulk-copy geometry, textures, icons, animations, sounds, or other protected resources without that permission. Continue mapping the source files, using assets already present/authorized in the repository, and implementing compatible registration/rendering/gameplay code.

Fresh renderer inspection:
- `ExoTechArmorRenderer.getAnimationResource(...)` returns `null`.
- The Exo-Tech item controller returns `PlayState.STOP`; source animation playback is not connected.
- Glow-mask emissive rendering is not implemented.
- The first-pass renderer has not been verified in-game.
