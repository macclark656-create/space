# Resume Note — Ashen Remnants

Last updated: 2026-12-20  
Repository: https://github.com/macclark656-create/space  
Branch: `main` only

## Current owner direction

Continue implementing the remaining armor sets, spell visuals/animations, and Accessories integration. Keep project notes current so implementation state, source mappings, and CI results do not go stale.

## Reference and asset rules

- The supplied RoACW 1.2.4 JAR is a visual/technical reference for model proportions, UV layout, effects, and animation intent.
- The JAR declares `All Rights Reserved`. Do not copy its protected assets into distributable project resources without explicit redistribution permission. Create original or otherwise authorized assets.
- Preserve the Mars geometry/base texture/glow mask already in the repository.
- Do not invent source-to-project armor or spell mappings. Record unknown mappings as unassigned until verified.
- Auric Tesla's source animation file was inspected and contains only an empty looping idle entry; it has no bone channels. Do not claim it provides visible animation.

## Work completed in the latest slice

- Exo-Tech: added an original looping idle animation using the existing Mars geometry's `antennaLeft`, `antennaRight`, and `core` bones. Connected the animation resource and controller. The existing glow-mask render layer remains attached.
- Accessories: added localized tooltips to attribute accessory items explaining the compatible-slot requirement and number of attribute effects. Modifier values and application logic were not changed.
- Updated `PROGRESS.md` and `KNOWN_ISSUES.md` with the new state.
- Exact commits:
  - Animation resource: `230f7819ca3ce368d8a37fe37bc29a9f2461cdf8`
  - Animation controller: `d5fce44cf0f4f7a7e275b1dcb515f88bbdf929f5`
  - Renderer animation resource: `bc2002945c6d33866406476be295c40b294d64bc`
  - Accessory tooltip: `4c7b9637230a56ad5d5f669f9a80d6eb8df48649`
  - Accessory translations: `c99abe6b5ff071e7e53a5a41c5cfbceb31d7eb9a`
  - Progress refresh: `3adf5d4b7a67d5cbfc3990893692cff1b43aab69`
  - Known-issues refresh: `45f3517d27b20bfd1c8d1f6af7f111137151b269`
- Change notes: `docs/change-notes/2026-12-20-exotech-idle-animation.md` and `docs/change-notes/2026-12-20-accessory-tooltip-and-freshness.md`.

## Verification status

- Earlier CI run #109 passed for its own earlier commit only.
- CI run #133 was in progress after the accessory changes at the time of this update. Check its final conclusion and the run triggered by the latest documentation commit before reporting a pass.
- The new animation has not been verified in a running Minecraft client. Dedicated-server startup, armor alignment, emissive appearance, and Accessories slot/modifier behavior still require runtime testing.
- A successful Gradle build verifies compilation/packaging only; it does not prove visual or gameplay correctness.

## Next safe implementation sequence

1. Continue other armor work by checking approved mappings, repository assets, and distributable rights before adding a renderer or model. Auric Tesla currently lacks an integrated project renderer/model resource.
2. Improve spell presentation and animation only within safe, non-weapon functionality; do not expand combat/damaging behavior.
3. Continue Accessories usability and compatibility work, checking the actual Accessories API and dependency arrangement before changing slot behavior.
4. After each focused change, run resource validation and GitHub Actions. Test client/server and gameplay separately when possible.

## Freshness rules

- Before each Git write, fetch the latest `main` file and its current SHA.
- Add one dated file under `docs/change-notes/` for every meaningful code, asset, recipe, configuration, or gameplay change.
- Update `PROGRESS.md`, `KNOWN_ISSUES.md`, and this resume note when implementation state or verification changes.
- Record exact commit SHAs and CI run IDs/conclusions. Distinguish resource validation, build/package, client startup, dedicated-server startup, in-game rendering, and multiplayer verification.
- Re-check live source and CI before resuming after a pause; do not rely on stale notes where current code disagrees.
- Never mark a feature complete merely because it has a registry entry or resource file.


## Latest accessory milestone — 2026-12-20

- Added 14 JAR-identified non-weapon accessories as original Ashen Remnants implementations: five Affinity Rings, Alchemical Decanter, Auric Codex, Earthen Paladin Oath, Eldritch Soul Artifact, Ethereal Talisman, Evasion Scarf, Nightmare Tome, Statis Curse, and Wings of Rebirth.
- Registered them in the creative tab, gave them passive attribute modifiers, localized names, item model JSONs, and shaped crafting recipes.
- Their current item models use vanilla textures as temporary stand-ins. Custom art, wearable 3D renderers, slot runtime validation, balance, and in-game testing remain outstanding.
- Added data tags assigning rings to `ring`, the decanter/artifact/talisman to `belt`, the codex/oath/tome to `charm`, scarf/curse to `necklace`, and wings to `back`.
- Excluded Burst Sheath, Elemental Gauntlet, Elemental Quiver, and High Ruler Shield because they are weapon/shield-associated.
- See `docs/change-notes/2026-12-20-roacw-accessories.md`; `PROGRESS.md` and `KNOWN_ISSUES.md` were refreshed.
- Do not call this milestone build-verified until the latest GitHub Actions run completes successfully. Then test crafting, Accessories slot compatibility, and modifier equip/unequip behavior in a running game.
