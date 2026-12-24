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
