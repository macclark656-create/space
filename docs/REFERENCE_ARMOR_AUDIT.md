# Reference armor audit

Inspected the supplied RoACW 1.2.4 JAR. This is an asset inventory, not a claim that the assets are integrated or that a set is complete. Verify redistribution rights before copying assets.

## Geometry files

Under `assets/roacw/geo/item/armor/`:

- `arsenal_t1_armor.geo.json`
- `arsenal_t1_armor_alt.geo.json`
- `auric_tesla_armor.geo.json`
- `auric_tesla_armor_capeless.geo.json`
- `distorted_envoy_armor.geo.json`
- `earthen_paladin_armor.geo.json`
- `fearmonger_armor.geo.json`
- `mars_armor.geo.json`
- `plaguebringer_armor.geo.json`

## Confirmed Auric Tesla resources

- `assets/roacw/animations/auric_tesla_armor.animation.json`
- `assets/roacw/textures/item/armor/auric_tesla_armor.png` and `auric_tesla_armor_glowmask.png`
- Item model and texture names: `auric_tesla_boots`, `auric_tesla_cuirass`, `auric_tesla_cuisses`, `auric_tesla_royal_helm`.
- Matching recipe files under `data/roacw/recipes/`.

## Remaining verification

Issue #3 is authoritative. Active sets are Catastrophe, Cataclysm, Auric Tesla, Demonshade and Exo-Tech. Do not infer a one-to-one mapping between other source names and these sets. Verify source references and approved mappings before implementation. Ashen Plate and Voidweave are excluded. Check model alignment, textures, animation binding, equipment bonuses, recipes and multiplayer in game. No build or in-game test was performed for this audit.


## Auric God Killer Dart implementation checkpoint — 2026-12-24

### Reference evidence status

The following values are documented from earlier reference inspection and project notes; they were not newly re-extracted from the All Rights Reserved JAR in this session:

- **CONFIRMED IN EXISTING NOTES:** eight darts per dash; initial target search radius 24 blocks; dart damage 8; launch speed 1.4; homing delay 6 ticks; maximum lifetime 200 ticks; dash cooldown 600 ticks.
- **OWNER-SUPPLIED / RECORDED VALUE, NOT RE-AUDITED THIS SESSION:** homing turn rate 14 degrees per tick.
- **UNVERIFIED:** God Slayer Inferno application, exact proximity-hit behavior, and any retargeting schedule/radius. These are intentionally not implemented as assumed behavior.

### Ashen Remnants implementation status

- **PARTIAL:** added a dedicated registered `GodKillerDartEntity` based on the existing Arrow collision/tracking implementation, with server-side homing steering after the six-tick delay, a 14-degree-per-tick steering cap, fixed eight-point hit damage, and a 200-tick lifetime.
- **PARTIAL:** the dash now creates exactly eight custom dart entities even when no valid target is found. With no target, they travel along the player's look direction and expire normally.
- **IMPLEMENTED IN SOURCE, NOT IN-GAME VERIFIED:** server-side target validation, owner/alliance rejection, safe clearing of stale/unavailable targets, and server-authored electric-spark trail particles. Vanilla projectile position/velocity tracking supplies client movement synchronization.
- **APPROXIMATION:** the client renderer currently uses the vanilla arrow renderer. An original dedicated dart model and texture are still required.
- **MISSING / UNVERIFIED:** God Slayer Inferno, proximity-hit behavior, reference retargeting behavior, and in-game collision/visual fidelity.
- Existing Auric dash movement speed, 30-second cooldown, forward hit area, successful-hit knockback, and corrected healing calculation were left unchanged.

The JAR was not re-audited during this checkpoint. Do not upgrade the full reference audit status based on this implementation.


## Auric dart visual implementation update — 2026-12-24

- **IMPLEMENTED IN SOURCE:** replaced the temporary vanilla Arrow renderer with an original EntityModel/EntityRenderer implementation. The model has a central shaft, pointed tip, and crossed fins; its client layer is registered through the NeoForge client event.
- **IMPLEMENTED IN SOURCE:** added a newly authored 32×16 gold/brass and cyan pixel texture at src/main/resources/assets/ashenremnants/textures/entity/projectile/god_killer_dart.png. No reference-JAR geometry or texture was used for this asset.
- **UNVERIFIED:** build and resource validation for the new model/texture are pending CI runs #755–#757. In-game orientation, lighting, and multiplayer rendering are not tested.
- The earlier build #754 passed for commit 867f36cc74a336dfa7a12b77d152db6207ac6e93, before the original model and texture were added.
- The custom dart implementation remains **PARTIAL** overall: Inferno, proximity-hit, and retarget-after-target-loss behavior remain UNVERIFIED/MISSING pending evidence.


### Model API correction

- CI run #755 exposed an MC 1.21.1 Model API mismatch: Model.renderToBuffer expects the five-argument signature ending in packedColor. Updated GodKillerDartModel to that signature and ModelPart's packed-color render call. The correction is committed as 952baea9da45018b54fc136db7764006f15aa22c; follow-up run #761 is pending.


- A second 1.21.1 compile diagnostic showed the renderer was still calling Model.renderToBuffer with the old eight-argument form. Updated the call to pass packedColor (0xFFFFFFFF), matching the new five-argument Model API. Fix commit ecbd94eecc6b86d23b7496429d5eea5fedd77ffa; CI #765 is queued.


### Auric armor crafting/progression gap

- **MISSING:** no dedicated Auric Tesla helmet, chestplate, leggings, or boots recipe JSON was found in the current src/main/resources/data/ashenremnants/recipe tree; the only Auric-named recipe found was auric_codex.json. Recipe ingredients and progression unlock conditions remain UNVERIFIED and must not be guessed.
- **SOURCE PRESENT:** all four armor item registrations, four generated item-model JSON files, four individual item textures, runtime armor geometry, base armor texture, glow mask, and client armor renderer exist. In-game fit and glow appearance remain UNVERIFIED.


## God Killer Dart reference behavior implementation update — 2026-12-24

Existing direct-JAR findings in docs/armor-abilities-reference-audit.md specify: 1.2-block proximity-hit radius; 100-tick lifetime when no target is acquired; reacquisition every 5 ticks; retarget radius grows from 10 to 40 blocks at 6 blocks/second; and God Slayer Inferno lasts 100 ticks. The current source now implements the 1.2-block proximity collision, no-target 100-tick timeout, and bounded retarget search cadence/radius growth. CI run #765 passed for the original custom model/renderer/texture on commit ecbd94eecc6b86d23b7496429d5eea5fedd77ffa. Retarget/proximity additions are newer and await CI #772. God Slayer Inferno's exact application and effect mechanics are not yet implemented because the existing audit records its duration but not enough effect behavior to reproduce safely.


- CI #772 found a Java type-check error in the new target predicate: Monster and GodKillerDartEntity are unrelated types, so comparing them directly is invalid. Removed the impossible self-comparison; target identity is still checked against the projectile owner, and entity liveness/dimension/alliance checks remain. Fix commit f0b92cd812026696ac29f441c56eabd46a746632; follow-up CI is pending.


## Current Auric Tesla implementation checkpoint — 2026-12-24 (supersedes earlier dart status above)

### God Killer Dart
- IMPLEMENTED IN SOURCE: a registered custom entity, original 41-bone/74-cube model, dedicated renderer, and original gold/brass/cyan texture are present. The client renderer aligns the model's local -Z axis using projectile yaw and pitch. The model and renderer are client-only event registrations.
- IMPLEMENTED IN SOURCE: eight darts spawn from the full-set Dash. Initial hostile target search is limited to a true 24-block distance and line of sight. Server-side homing begins after 6 ticks, caps steering at 14 degrees per tick, preserves velocity magnitude, and uses 8 damage.
- IMPLEMENTED IN SOURCE: no-target darts expire at 100 ticks; all darts have a 200-tick maximum. Reacquisition is checked every 5 ticks, starting at 10 blocks and growing 0.3 blocks/tick to 40 blocks. Both initial and reacquisition searches now enforce spherical distance limits rather than only AABB bounds.
- IMPLEMENTED IN SOURCE: 1.2-block proximity check, server-authored electric-spark trail, and original electric/End Rod impact bursts on successful entity hits and block impacts.
- CI VERIFIED: runs #784, #785, and #786 passed on commits cb6c04f902e06fe93f5c817da266b3f4ac90a960, 9b7fc5e2086abb40a962027432e457d061a21678, and 91c8c5d1f55c0d8de53c6b1baae0e39ebdcde6ac. These runs include the distance-bound and impact-particle refinements, resource validation, compileJava, and JAR packaging. Gradle test reports NO-SOURCE.
- UNVERIFIED / NOT IMPLEMENTED: God Slayer Inferno's trigger and effect mechanics. Existing archive notes establish a 100-tick duration only; no reliable details currently establish application trigger, effect payload, stacking, refresh, or visuals. No speculative effect was added.
- UNVERIFIED: in-game collision, visual appearance, dedicated-server startup, and multiplayer behavior.

### Armor and progression
- The runtime Auric armor geometry is 41 bones / 74 cubes at 256×256, with biped slot roots and armor detail bones. The older Blockbench draft remains 13 bones / 19 cubes at 128×128; it is not the runtime geometry.
- Four separate inventory item model JSON files and four separate original item textures are present. The armor base texture is 256×256; the four item sprites are separate compact pixel-art icons. Their in-game display remains unverified.
- AuricTeslaArmorRenderer loads the runtime Geo model and armor texture and adds AutoGlowingGeoLayer. The glow-mask file is present and contains cyan emissive regions. Actual emissive output remains in-game UNVERIFIED.
- The runtime geometry contains an articulated cape bone and 41 total bones / 74 cubes. Only the runtime caped geometry is selected by the current renderer; a capeless runtime switch is not implemented. AuricTeslaArmorItem loops the project's idle animation, which contains small decorative rotation channels for mask and pauldron details. Playback remains in-game UNVERIFIED.
- Material source values: protection helmet 13, chestplate 18, leggings 16, boots 13; enchantability 18; durability multiplier 45; toughness 10; knockback resistance 0. Repair ingredient is Ingredient.EMPTY.
- MISSING: no dedicated helmet/chestplate/leggings/boots survival recipe JSON was found; the only Auric-named recipe in the current recipe tree is auric_codex.json. No ingredients or progression gates are invented.
- Caped/capeless runtime selection is not established; the active renderer currently binds auric_tesla_armor_runtime.geo.json.

### Abilities
- Revive checks the chestplate alone, excludes bypass-invulnerability damage, restores 10 health, and applies 300 ticks of Auric Charge. Current implementation stores a 6,300-tick cooldown from revive time, equivalent to the 300-tick charge followed by 6,000 ticks of exhaustion when the charge completes normally.
- Auric Charge source currently applies +50% armor, +50% toughness, +25% movement speed, +5 attack damage, +20% spell resistance, +10% spell power, and heals 2 health every 40 ticks at amplifier 0.
- Full-set Dash remains 600 ticks cooldown, speed magnitude 4, forward hit area, 30 damage, 1.2 knockback, and 10 health plus 20% of measured health/absorption damage per successful hit.


### Auric revive cooldown persistence correction — 2026-12-24
- The cooldown is now a persistent remaining-tick counter (6,300 player ticks), decremented during PlayerTickEvent.Post. This prevents offline time from consuming the cooldown and matches the pause behavior of potion-effect durations.
- Existing absolute game-time cooldown data is retained as a compatibility fallback.
- PlayerEvent.Clone now carries Auric revive, Dash, Earthen, and Plaguebringer cooldown keys into the replacement player entity. Active Plague flight state is deliberately not copied.
- The source notes identify a 6,000-tick Auric Exhaustion status after the 300-tick Auric Charge. The exact effect payload and presentation remain unverified, so no no-icon or speculative status effect was registered. The full 6,300-tick lockout timing is implemented through persistent player-tick data.
- CI #812 passed after the cooldown-counter implementation. CI #813 passed for the respawn-clone persistence change on 7f2a22d700ea420cb4b68eb4eaea96774fa5769c, including resource validation, compileJava, and JAR packaging. Death/respawn and relog behavior remain in-game UNVERIFIED.


## Auric Tesla verification addendum — 2026-12-24

- Live source review at main commit `54977757a04872f020a1c59458d1e9a9838882d4` confirms the custom dart entity is registered as `ashenremnants:god_killer_dart`, launched eight per Dash, and rendered through a Dist.CLIENT-only event subscriber. The renderer uses the project's original model and texture. Entity tracking is configured for one-tick updates; runtime dedicated-server behavior remains UNVERIFIED.
- Current dart source performs server-side homing after six ticks, preserves current velocity magnitude while steering, reacquires Monster targets every five ticks within the documented growing radius, and performs a 1.2-block proximity query. Direct/proximity damage is 8.0 and successful damage produces server-sent impact particles. No God Slayer Inferno effect is applied.
- God Slayer Inferno remains UNVERIFIED: the available audit evidence establishes only a 100-tick duration. This pass did not perform an authorized fresh method-level reference-JAR inspection, so trigger, direct/proximity application, payload, attributes/damage, stacking/refresh, and client visuals remain unknown. No speculative effect was added.
- Revive source review confirms chestplate-only activation, 10 health restoration, and 300 ticks of Auric Charge. A persistent 6,300-player-tick counter represents the total lockout and pauses while the player is offline; PlayerEvent.Clone copies it and the compatibility deadline. A separate five-minute Exhaustion status effect/presentation is NOT IMPLEMENTED because its exact behavior is not verified. Thus the timer matches the total intended lockout, but the separate effect experience is not a complete recreation.
- Auric armor presentation resources are present (41 bones / 74 cubes, 256x256 base texture, four item icons, cyan glow mask, GeoArmorRenderer, idle animation). Fit, emissive output, animation playback, and cape behavior remain in-game UNVERIFIED. Issue #3 does not explicitly require a capeless option; the active runtime geometry is caped, and no switch was added without an approved requirement.
- Auric armor piece recipes remain MISSING; the only Auric-named recipe found is `auric_codex.json`. Repair ingredient remains `Ingredient.EMPTY`. No unverified Cataclysm item IDs or progression ingredients were introduced.
- CI #826 (run ID 51626899925) completed successfully for main commit `54977757a04872f020a1c59458d1e9a9838882d4`; Java 21 setup, resource validation, Gradle JAR build, and the workflow's audit/upload steps passed. This is compile/package/resource validation, not in-game, multiplayer, or dedicated-server verification.


## Asset-path clarification — 2026-12-24

- A capeless Auric geometry file exists at the repository-root path `geo/item/armor/auric_tesla_armor_capeless.geo.json` and parses as 40 bones / 73 cubes. It is not in the active `src/main/resources/assets/ashenremnants/geo/armor/` runtime resource path. The active renderer selects `auric_tesla_armor_runtime.geo.json` (41 bones / 74 cubes), which includes the `cape` and `nutCape` bones. No runtime capeless switch is wired. Issue #3 does not expressly require capeless presentation; do not copy the root-level geometry into runtime resources or add a switch without confirming the intended use/authorization.
- A root-level `mob_effect/auric_exhaustion.png` file also exists, but it is not under the active Ashen Remnants resource namespace. `ModEffects` has no Auric Exhaustion registration or effect class. This does not establish that the icon is an authorized Ashen Remnants asset or that the missing effect's mechanics are known. Do not wire it in speculatively.
- No `src/test` or test directory exists in the current repository tree; the relevant workflow does not provide focused automated behavior coverage for revive persistence.


## Auric Tesla follow-up verification — 2026-12-24

- Rechecked `main` at `e9d5253a0f8e53c9568daa9580aa4c80fe635f6d`. The active `AuricTeslaArmorRenderer` selects `geo/armor/auric_tesla_armor_runtime.geo.json`, the Auric base texture, and the Auric animation, and adds `AutoGlowingGeoLayer`. This verifies source wiring only; helmet/body, shoulder/arm, leg/boot alignment, front/side/back appearance, glow output, idle playback, and cape behavior remain **UNVERIFIED** in-game.
- `ModItems` registers four Auric Tesla armor items. The root-level capeless geometry is not selected by the renderer or active runtime resource path. Master Issue #3 does not require a capeless option; do not add a switch without a separate owner requirement.
- No Auric armor-piece recipes or repair ingredient were verified in this pass. Do not invent recipe inputs, repair materials, or progression gates.
- No gameplay source changes were made during this checkpoint.


## Auric Tesla investigation update — 2026-12-24 (build #844)

- GitHub Actions run #844 (51628051069) for commit d4d47d810d5b2b1ddb07eb9f75b7d8660d701b74 completed with conclusion SUCCESS. JSON/model-texture resource validation and the Gradle JAR build succeeded; all remaining workflow steps, including source-reference exports and JAR-content audit, also completed successfully. No failure logs were produced because the run succeeded. This validates the workflow build, not in-game behavior.
- Re-inspected ModItems.java: four Auric Tesla armor pieces and Auric Codex are registered. No Auric ingot, Auric ore, raw Auric material, or Auric boss-drop item registration appears in this item registry. The only Auric recipe under data/ashenremnants/recipe is auric_codex.json; no four armor-piece recipes exist.
- ModArmorMaterials.AURIC_TESLA currently uses Ingredient.EMPTY as its repair ingredient. No verified Auric repair material or progression dependency was found in active registered items/recipes. Do not substitute Exo Alloy or Exo Mechs Core without an explicit source-backed requirement.
- Source export artifacts from run #844 were created, but this review did not establish an authorized way to inspect the reference JAR's armor recipe definitions. Reference recipe dependencies remain UNVERIFIED/BLOCKED, not guessed.
- Runtime geometry/texture/glow-mask/animation/renderer remain source-wired as documented above. Alignment, front/side/back appearance, glow output, idle playback, and cape behavior remain UNVERIFIED until tested in a Minecraft client.



## Auric Tesla continuation checkpoint — 2026-12-24 (CI #844 and crafting audit)

- GitHub Actions run #844 (run ID `51628051069`) completed with conclusion **success** on commit `d4d47d810d5b2b1ddb07eb9f75b7d8660d701b74`. Java 21/Gradle setup, resource validation, JAR build/upload, and audit steps passed. No failed job steps were reported. This is build verification only, not runtime verification.
- Rechecked Auric registrations and materials. Four armor items are registered. `ModArmorMaterials.AURIC_TESLA` retains protection 13/18/16/13, enchantability 18, toughness 10, and `Ingredient.EMPTY` repair ingredient.
- `ModItems` contains no Auric ingot, raw Auric material, or Auric ore item registration. The recipe tree contains only `auric_codex.json` among Auric-named recipes. That codex recipe uses echo shards, books, and `ashenremnants:exo_mechs_core`; it is not evidence for armor crafting or repair.
- Boss progression source tracks the eight Ashen Remnants encounter stages, but the inspected boss event/progression classes do not define Auric material drops. No loot-table files were present in the resource tree. Exact reference armor ingredients and a corresponding project progression material remain unverified; do not invent them.
- Active runtime geometry was parsed from `src/main/resources/assets/ashenremnants/geo/armor/auric_tesla_armor_runtime.geo.json`: 41 bones, 74 cubes, 256×256 atlas, and a cape bone. Renderer source selects this geometry, the active armor texture, the looping idle animation, and `AutoGlowingGeoLayer`. Asset/source presence is confirmed; fit, glow output, animation playback, and cape behavior remain in-game UNVERIFIED.
- No change to armor recipes, repair material, ability mechanics, or runtime presentation was made in this checkpoint. God Slayer Inferno remains UNVERIFIED beyond its 100-tick duration; dart Monster/LivingEntity target parity remains UNVERIFIED; Auric Exhaustion remains unregistered and unsupported by verified mechanics/asset authorization.



## Follow-up verification — 2026-12-24 (CI #856 and registry audit)

- GitHub Actions run #856 (ID `51628496196`) completed **success** on `030e6bd842c96289c07a1bd1116d969bf0a831d8`. The build job completed successfully. No failed job steps were returned. This is build evidence, not client/server runtime verification.
- Rechecked the complete current source tree: `ModItems` registers the four Auric Tesla armor pieces and Auric Codex, but no Auric ingot/raw chunk/ore item. Root-level art files named `auric_ingot.png`, `raw_auric_chunk.png`, `charged_auric_ingot.png`, and ore/block textures are staging assets, not active registered item/block IDs or recipe dependencies.
- The only Auric recipe remains `auric_codex.json`; it crafts the Codex from echo shards, books, and Exo Mechs Core. It does not establish armor recipes. Existing Exo-Tech mechanical recipes confirm that Create mechanical crafting is used elsewhere, but do not prove Auric ingredients or pattern.
- `ModArmorMaterials.AURIC_TESLA` still uses `Ingredient.EMPTY`. The project has no registered Auric repair item. Boss progression classes define the eight encounter stages and defeat flags; `BossEvents` only records defeat and broadcasts a message. No Auric drop registration or loot-table resource exists in the checked tree.
- Runtime geometry parses as 41 bones / 74 cubes, 256×256 atlas, with cape bone. Renderer source selects that geometry, armor texture, idle animation, and `AutoGlowingGeoLayer`. The idle animation references three existing geometry bones; no missing target bone was detected. This is structural validation only; fit, visible glow, animation playback, and cape appearance remain in-game UNVERIFIED.
- `AuricTeslaArmorItem` references its renderer only through the `@OnlyIn(Dist.CLIENT)` renderer-provider method; actual dedicated-server classloading still needs runtime testing. Dart server/client separation likewise remains source-inspected, not runtime-tested.
- No gameplay code was changed. Recipe/repair work remains BLOCKED pending exact authorized reference recipe data and owner-approved progression material mapping.


## Auric Tesla source confirmation — 2026-12-24

### Exact reference crafting and repair data

The uploaded `roacw-1.2.4.jar` contains four shaped armor recipes. All use `roacw:charged_auric_ingot` (A), `cataclysm:witherite_ingot` (S), the matching Cataclysm Ignitium piece (I), the matching Cataclysm Cursium piece (C), and a slot-specific tag (T):

| Piece | Pattern | T tag |
|---|---|---|
| Royal helmet | `ATA / ISC / (blank)` | `roacw:craftable_with_tech_helm` |
| Cuirass | `A A / ISC / ATA` | `roacw:craftable_with_tech_chest` |
| Cuisses | `ATA / ISC / A A` | `roacw:craftable_with_tech_leggings` |
| Boots | `(blank) / ISC / ATA` | `roacw:craftable_with_tech_boots` |

Each T tag contains the corresponding `traveloptics:mechanized_exoskeleton_helmet/chestplate/leggings/boots` item. The reference charged-ingot recipe uses four Auric Ingots, `traveloptics:withered_excrucis`, `irons_spellbooks:lightning_bottle`, and `roacw:ascendant_spirit_essence`, producing four charged ingots. Ascendant Spirit Essence is made from `roacw:abyssal_energy`, `roacw:bitterfrost_soul`, and `roacw:ignited_fragment`. The reference also defines Auric Ingots from smelting/blasting Auric Ore, Deepslate Auric Ore, and Raw Auric Chunk, plus the related block conversions.

Compiled reference armor-material initialization independently confirms the repair ingredient is Cataclysm `IGNITIUM_INGOT`.

### Ashen Remnants integration status

These values are source-confirmed, but recipes remain **BLOCKED**: the project currently registers no Auric Ore, Raw Auric Chunk, Auric Ingot, Charged Auric Ingot, Ascendant Spirit Essence, or Auric storage blocks. The project dependency metadata does not declare Cataclysm or TravelOptics, and the project has no approved replacement item mapping for their armor pieces or material chain. The only active Auric recipe remains the Codex recipe; it is not evidence for armor crafting. No speculative recipes or dependencies were added. Repair remains `Ingredient.EMPTY` until the Cataclysm dependency/item mapping is approved.

### Auric Exhaustion implementation

Reference lifecycle inspection confirms that removal or expiry of Auric Charge applies 6,000 ticks of harmful Auric Exhaustion. The reference effect has no curative items and no separate periodic damage behavior. Ashen Remnants now registers Auric Exhaustion and applies it on Auric Charge expiry/removal. The existing persistent 6,300-player-tick revive cooldown and clone persistence remain unchanged. The effect cure implementation uses NeoForge 1.21.1's `fillEffectCures` extension to clear the cure set.

### Presentation source check

The active runtime geometry still parses as 41 bones / 74 cubes with a 256×256 atlas and cape bone. Renderer source selects this geometry, the armor texture, the looping idle animation, and `AutoGlowingGeoLayer`. All three animation target bones exist. These are static source checks only: helmet/body/limb fit, front/side/back appearance, actual glow output, animation playback, and cape appearance remain **UNVERIFIED** pending an actual Minecraft client test. No capeless switch was added.

No Minecraft client, dedicated-server, or multiplayer runtime test was available for this checkpoint.


## CI closeout — 2026-12-24

- Runs #864–#870 failed on the obsolete NeoForge effect-cure override. The compiler reported that the method did not override a method from its supertype.
- Commit `6942720eab5fea6b6abe93d5f6ccdda732368a23` replaced it with the NeoForge 1.21.1 `fillEffectCures` extension.
- Run #871 (ID `51629726573`): **success**.
- Run #872 (ID `51629849107`): **failure** during the intermediate sequential revert state.
- Runs #873 (ID `51629856020`), #874 (ID `51629863229`), #875 (ID `51629868664`), and #876 (ID `51629874651`): **success**.
- Run #876 built commit `379c50730c8c0bf6b892db4409fba3aeeebf95e0`. Java 21 setup, dependency fetch, resource/model validation, Gradle JAR build, JAR upload, and audit/upload steps all passed.
- Runs #877–#882 are documentation-commit workflows and were still in progress at this closeout. The latest known run is #882 (ID `51630050562`) for commit `2b04cb6a5a804039924d78fc76432b14a3cae429`.
- No Minecraft client, dedicated-server, or multiplayer runtime test was performed. The successful CI build is not runtime verification.


## Auric Tesla CI and approval checkpoint — 2026-12-24

### CI runs #877–#888

All twelve requested GitHub Actions runs completed successfully. Each run had one `build` job. Java 21 setup, Gradle 8.10.2 setup, dependency fetch, resource/model validation, Gradle JAR build, JAR upload, reference/content audit and upload steps all completed successfully. Failure-only diagnostic upload was skipped because no build failure occurred. No failure logs exist for these runs.

Run number | Run ID | Built commit | Result
---|---:|---|---
#877 | 51630001137 | 15d82cabf27036cf11d7c37f9abb6ee73cc88b1
#878 | 51630012248 | 9911deecbe3f96af2739b990ed1cc7865e7b72bb
#879 | 51630020934 | 306fd637dfcc22f4ed9a56d6dc0aa8343c05b131
#880 | 51630031797 | 58e298362a1d30881d1b8fab3980f52ed05cdd48
#881 | 51630039527 | 044e695ea5c306f35f8f83aeceebcba586d32cf5
#882 | 51630050562 | 2b04cb6a5a804039924d78fc76432b14a3cae429
#883 | 51630184512 | 10a09cb0d17aa17340b0c623105955976e0c9290
#884 | 51630192623 | b8e643ca11afbc2afb60045c6aca364956d51eb1
#885 | 51630202191 | 5b96330ca33b203d4ec6375aa14fc3eff2d0b339
#886 | 51630211681 | acc57e8d613263b7a9bada41c9cc3366f22dad18
#887 | 51630219143 | a486a6f94c73820879e164ba54526d1795fb929a
#888 | 51630227399 | 5c211e2d92c3237053841a6df2e710040021bf28

These results establish CI compilation, resource validation, packaging, and workflow artifact/audit completion only. They do not establish Minecraft client, dedicated-server, or multiplayer runtime behavior.

### Dependency approval and recipe integration

- Master Issue #3 does not approve adding Cataclysm or TravelOptics as project dependencies. Its current dependency list/compatibility statements cover NeoForge, Minecraft, GeckoLib, Iron's Spells, Accessories, and Create; it does not grant permission for these two additional mods.
- Current `deps.tsv`, `build.gradle`, and `neoforge.mods.toml` do not declare Cataclysm or TravelOptics. No target-version artifact/version for either is pinned by this project. Minecraft 1.21.1 / NeoForge 21.1.266 compatibility is therefore **UNVERIFIED**, not assumed.
- Reference identifiers recorded from the recipe audit include `cataclysm:witherite_ingot`, repair item `cataclysm:ignitium_ingot`, `traveloptics:mechanized_exoskeleton_helmet`, `traveloptics:mechanized_exoskeleton_chestplate`, `traveloptics:mechanized_exoskeleton_leggings`, `traveloptics:mechanized_exoskeleton_boots`, `traveloptics:withered_excrucis`, and the four matching `roacw:craftable_with_tech_*` tags. Matching Cataclysm Ignitium/Cursium armor slot IDs are not repeated here without a fresh item-registry extraction.
- The project also has no owner-approved decision to add Auric Ore, Deepslate Auric Ore, Raw Auric Chunk, Auric Ingot, Charged Auric Ingot, Ascendant Spirit Essence, or Auric storage blocks. The four armor recipes and repair remain **BLOCKED**. Do not substitute materials, add optional dependencies, or guess item IDs.
- Approval needed: explicitly approve or reject (1) Cataclysm and TravelOptics as optional/required dependencies for Minecraft 1.21.1 NeoForge, and (2) the complete Auric ore/raw/ingot/charged-ingot/essence/storage-block progression chain. If approved, then verify exact target-version artifacts and extract every matching slot item ID before implementation.

### Auric Exhaustion and revive preservation

- Current source registers `ashenremnants:auric_exhaustion` in `ModEffects`, and the mod constructor registers both `MobEffectEvent.Expired` and `MobEffectEvent.Remove` listeners through `AuricChargeLifecycle`.
- `AuricChargeLifecycle` applies 6,000 ticks of Auric Exhaustion when the removed/expired instance is Auric Charge and the event is server-side. `AuricExhaustionEffect.fillEffectCures` clears the cure set; no curative items are offered. The effect class defines no separate periodic damage behavior.
- Existing chestplate-only revive, 300-tick Auric Charge, persistent 6,300-player-tick cooldown, and clone persistence are preserved; no cooldown logic was changed in this checkpoint.
- The staged root-level exhaustion icon is not wired into active resources. Its provenance/authorization remains **UNVERIFIED**; do not copy it into the runtime namespace without approval.

### Presentation and runtime testing

- Preserve the active 41-bone / 74-cube / 256×256 Auric geometry with cape bones. Existing renderer/texture/idle-animation/glow-layer wiring is source-verified; animation target bones exist.
- Helmet/body/shoulder/arm/leg/boot alignment, front/side/back appearance, actual glow output, animation playback, and cape behavior remain **UNVERIFIED** because no Minecraft client test was performed. No capeless switch was added.
- No dedicated-server startup or multiplayer test was performed. Source registration and client-only renderer separation are static checks, not runtime proof.

### Scope and current status

No combat or projectile behavior was changed in this checkpoint. Preserve the eight approved encounters and all ten approved armor sets; Accessories remain paused; do not start Earthen Paladin until Auric Tesla is actually complete. The latest `main` HEAD observed before these documentation updates was `5c211e2d92c3237053841a6df2e710040021bf28`. Earlier statements that Auric Exhaustion was unregistered are superseded by the later source-confirmed implementation checkpoint above.


## Auric Tesla continuation checkpoint — 2026-12-24 (CI #889–#894)

### CI verification

All six GitHub Actions runs completed with conclusion SUCCESS. Each run had one `build` job, and every substantive step succeeded: Java 21 setup, Gradle 8.10.2 setup, dependency fetch, resource/model validation, Gradle JAR build, JAR upload, source inventory/reference exports, and built-JAR content audit/upload. The failure-only Gradle diagnostic upload was skipped because no failure occurred. No failed steps or failure logs were reported.

| Run | Run ID | Commit SHA | Result |
|---:|---:|---|---|
| 889 | 51660146978 | `e71472f9ac785e7a679013261c7a02d4e3f999a6` | SUCCESS |
| 890 | 51660153193 | `13dac18b308cf49bf05367856e5696af1e07ca37` | SUCCESS |
| 891 | 51660159514 | `c27bfbf3370c6c6fef1bbaa3806e6091ecda22b1` | SUCCESS |
| 892 | 51660165245 | `f40396742b63e7f998881899f768782cfb2d724b` | SUCCESS |
| 893 | 51660171299 | `43f3991bd8ccd51ec9c5b192aa404bb9e27c9ac2` | SUCCESS |
| 894 | 51660210081 | `c3f0f6d991b31f31e5fcad0af8edb517edfb449e` | SUCCESS |

These are compile/resource-validation/package/workflow results only. They do not establish Minecraft client presentation, dedicated-server startup, or multiplayer runtime behavior.

### Owner approval status

Rechecked Issue #3 and its comments. The recorded approval covers armor implementation order only; it does not approve Cataclysm or TravelOptics dependencies and does not approve the Auric material progression chain. No approval was found for Cataclysm, TravelOptics, Auric Ore, Deepslate Auric Ore, Raw Auric Chunk, Auric Ingot, Charged Auric Ingot, Ascendant Spirit Essence, or Auric storage blocks. Compatibility of Cataclysm/TravelOptics with Minecraft 1.21.1 and NeoForge 21.1.266 remains UNVERIFIED. Four Auric armor recipes and repair ingredient remain BLOCKED. No dependency, recipe, material, or substitute was added.

### Auric Exhaustion and revive source check

Reopened current source at main before this documentation update. Blob SHAs: `AuricExhaustionEffect.java` `aef696b92ab43a38e06950aa290e6e96a0b718c9`; `AuricChargeLifecycle.java` `2c027d33b26c22da11797adf0d17ee1bb49fad5a`; `ModEffects.java` `984525396c22c848d3ffd5e738e5d5b89fc953c9`; `AshenRemnants.java` `4125a51be4decd5d252d3edaf30b6a78bca088fd`. Source confirms registration of `ashenremnants:auric_exhaustion`, 6,000-tick application when Auric Charge expires or is removed on the server, an empty cure set/no curative items, and both lifecycle listeners registered on the NeoForge event bus. The previously recorded chestplate-only revive, 300-tick Auric Charge, persistent 6,300-player-tick cooldown, and clone persistence remain unchanged. The staged effect icon remains unwired; provenance is UNVERIFIED.

### Presentation and server runtime

The active geometry remains 41 bones / 74 cubes / 256×256 with cape bones. No Minecraft client was available for this pass. Helmet/body/shoulder/arm/leg/boot alignment, front/side/back appearance, glow output, idle animation playback, and cape behavior remain UNVERIFIED. No capeless switch was added. No dedicated-server startup or multiplayer test was run. Static source separation is not runtime proof.

### Scope and writes

No gameplay, combat, or projectile behavior changed. Preserve all eight approved encounters and ten armor sets; Accessories remain paused; Earthen Paladin remains blocked until Auric Tesla is finished. No client/server runtime claims are made from CI.


## Auric Tesla continuation checkpoint — 2026-12-24 (CI #895–#900)

### CI verification

All six GitHub Actions runs completed with conclusion SUCCESS. Each run had one `build` job. Java 21 setup, Gradle 8.10.2 setup, dependency fetch, source inventory/resource generation, JSON/model-texture validation, Gradle JAR build, JAR upload, source/reference exports, built-JAR content audit, and audit upload all succeeded. The failure-only Gradle diagnostic upload was skipped because no failure occurred. Failed steps: none.

| Run | Run ID | Commit SHA | Result |
|---:|---:|---|---|
| 895 | 51671432620 | `dec45f469b26e5b0bbb626ddc1be47d3ce0cf620` | SUCCESS |
| 896 | 51671438890 | `430c891463e9192675532a5af86ac6931daf075c` | SUCCESS |
| 897 | 51671443887 | `178a2a41bb980ea1543eac07cb8869cd4e4638bb` | SUCCESS |
| 898 | 51671450268 | `1e2ce9bcef854af8d70b1d7668651cb6d377d0ca` | SUCCESS |
| 899 | 51671458270 | `0e90defa318920f2a1fef0ddab660f13e265602e` | SUCCESS |
| 900 | 51671463170 | `cf3c87cbf1f10282e1b3266f36156fcdcc8c4ed6` | SUCCESS |

These results verify CI compilation, resource validation, packaging, and workflow audits only. They do not verify Minecraft client behavior, dedicated-server startup, or multiplayer runtime behavior.

### Owner approval and recipe gate

Rechecked all 20 comments on master Issue #3. The owner-confirmed armor implementation order is documented, but no explicit approval exists for Cataclysm or TravelOptics dependencies, nor for Auric Ore → Deepslate Auric Ore → Raw Auric Chunk → Auric Ingot → Charged Auric Ingot → Ascendant Spirit Essence → storage blocks. Both decisions remain NOT APPROVED. Four Auric armor recipes and repair ingredient remain BLOCKED. No dependency, recipe, material registration, substitute, or guessed registry ID was added. Minecraft 1.21.1 / NeoForge 21.1.266 compatibility for Cataclysm and TravelOptics remains UNVERIFIED; if approved, exact target artifacts and registry IDs must be confirmed from authoritative sources before implementation.

### Auric effect and revive preservation

The preceding source checkpoint remains the basis: Auric Exhaustion is registered and applied for 6,000 ticks after server-side Auric Charge expiry/removal; chestplate-only revive restores 10 health and grants 300 ticks of Auric Charge; persistent 6,300-player-tick cooldown and clone persistence are preserved. No gameplay or combat source was changed in this documentation checkpoint. These are source-inspection findings, not runtime verification.

### Runtime and scope

No Minecraft client or dedicated-server environment was available/performed in this pass. Armor fit, front/side/back presentation, glow output, idle animation, cape behavior, dedicated-server startup, and multiplayer behavior remain UNVERIFIED. Preserve all eight approved encounters and ten armor sets; Accessories remain paused; do not start Earthen Paladin until Auric Tesla is finished. No combat or projectile behavior was changed.
