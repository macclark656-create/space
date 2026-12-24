# Cave Man Report — Auric Tesla — 2026-12-24

## What works in the code
- Auric Dash makes 8 special darts.
- Darts chase monsters after 6 ticks.
- Darts turn at most 14 degrees each tick.
- Darts deal 8 damage and start at speed 1.4.
- Darts look for the first target within 24 blocks.
- If the target goes away, darts look again every 5 ticks.
- The new search starts at 10 blocks and grows to 40 blocks.
- Darts check for close hits within 1.2 blocks.
- No-target darts disappear after 100 ticks. Maximum life is 200 ticks.
- Darts have their own model and texture.
- Darts leave electric sparks and make electric impact particles.
- Auric revive and Dash code are present.
- Four armor pieces, four item pictures, armor model, armor texture, and glow mask exist.

## Build checks
- CI #783 passed for the previous source checkpoint. Java compile and JAR build passed.
- CI #784, #785, and #786 passed for the new distance and impact changes. #786 checked resources, compiled Java, and built the JAR. Automated test sources are absent.
- No game test has been done.

## Not done
- God Slayer Inferno: only the 100-tick duration is known. What it does and when it triggers are still unknown.
- Auric armor crafting recipes are missing.
- Armor fit, glow, and animation need an in-game check.
- Caped/capeless armor selection needs a decision/check.
- Dedicated-server and multiplayer tests are not done.

## Simple status
- Special darts: IMPLEMENTED IN SOURCE.
- Dart model and texture: IMPLEMENTED IN SOURCE.
- Dart build: previous checkpoint PASS; latest changes UNVERIFIED.
- God Slayer Inferno: UNVERIFIED.
- Auric armor recipes: MISSING.
- Game testing: UNVERIFIED.

**Armor look check**
- The real runtime armor model has 41 bones and 74 cubes.
- The armor texture is 256 by 256.
- Four separate inventory pictures exist.
- A cyan glow mask exists and the renderer has a glow layer.
- A small idle animation moves mask and shoulder details.
- The current model includes a cape. A capeless switch is not connected.
- The game still needs to be opened to check how all this looks.


**Revive cooldown fix**
- The 5 minute 15 second cooldown now counts while the player is in the game.
- Logging out does not burn the cooldown away.
- Cooldown data is copied when the player respawns.
- The 15-second Charge still works.
- The separate Exhaustion icon/effect is not copied yet because its exact behavior and a proper original icon are not confirmed.
- CI #812 passed for the timer change. CI #813 passed for the respawn fix. Resource checks, Java compile, and JAR build passed.


## New check — 2026-12-24

- CI #826 finished **PASS** on main commit `54977757a04872f020a1c59458d1e9a9838882d4`. The mod JAR built and resource checks passed.
- I checked the five dart/ability/renderer/registration source files. Eight custom darts launch. They seek Monsters, steer on the server, can reacquire targets, check close hits, and deal 8 damage. Their own model and texture are registered on the client side. The game still needs to be run to prove the full behavior.
- God Slayer Inferno is still **UNKNOWN**. We only know it lasts 100 ticks. We do not know what triggers it or what it does, so no fake effect was added.
- Revive uses the chestplate, restores 10 health, and gives 15 seconds of Auric Charge. The 5 minute 15 second lockout is saved as a player-tick counter and copied on respawn. The separate five-minute Exhaustion effect/icon is still missing.
- Armor pictures/model/glow/animation files exist, but we have not checked their fit or look inside Minecraft. The cape is still part of the active model. Issue #3 does not say a capeless option is required.
- Four armor crafting recipes are still missing. Repair material is not set. We did not guess ingredients.
- No game test, multiplayer test, or dedicated-server test was done.


## Asset-path clarification — 2026-12-24

- A capeless Auric geometry file exists at the repository-root path `geo/item/armor/auric_tesla_armor_capeless.geo.json` and parses as 40 bones / 73 cubes. It is not in the active `src/main/resources/assets/ashenremnants/geo/armor/` runtime resource path. The active renderer selects `auric_tesla_armor_runtime.geo.json` (41 bones / 74 cubes), which includes the `cape` and `nutCape` bones. No runtime capeless switch is wired. Issue #3 does not expressly require capeless presentation; do not copy the root-level geometry into runtime resources or add a switch without confirming the intended use/authorization.
- A root-level `mob_effect/auric_exhaustion.png` file also exists, but it is not under the active Ashen Remnants resource namespace. `ModEffects` has no Auric Exhaustion registration or effect class. This does not establish that the icon is an authorized Ashen Remnants asset or that the missing effect's mechanics are known. Do not wire it in speculatively.
- No `src/test` or test directory exists in the current repository tree; the relevant workflow does not provide focused automated behavior coverage for revive persistence.


## Follow-up source check — 2026-12-24

- Darts look for Monsters, but their close-hit check can hit other living things too. The code also blocks the owner and allies. We do not know if the reference does the same, so this stays **UNVERIFIED**.
- The dart uses normal Minecraft projectile tracking. Its renderer is marked client-only. This is code inspection, not proof that a dedicated server or multiplayer game works.
- God Slayer Inferno: still only known to last 100 ticks. What starts it and what it does are **UNKNOWN**.
- Auric Exhaustion: no active effect is registered. The loose icon does not prove the effect or permission to use that image. Nothing was added.
- The capeless model is not a required option in Issue #3. The cape model remains active.
- The four Auric armor recipes and repair material are still missing. No ingredients were guessed.
- No automated test folder exists. Armor fit, glow, animation, cape, server startup, and multiplayer still need real game tests.
- No gameplay code changed during this source-check checkpoint.


## Auric Tesla update — build #844 — 2026-12-24

- Build #844 finished and passed. Resource checks and JAR build passed. All workflow steps passed too.
- The game was not launched. Passing the build does not prove the armor works in-game.
- The mod has four Auric armor pieces and an Auric Codex. It does not currently register an Auric ingot, ore, raw Auric item, or Auric boss-drop item.
- Only the Codex recipe exists. The four armor recipes are still missing.
- The armor repair ingredient is empty. We did not pick a random material.
- We could not verify the reference armor recipe ingredients through an authorized inspection method, so we did not make up recipes.
- The active cape model, texture, glow layer, and idle animation are wired in code. Whether they line up and look right needs a real Minecraft client test.
- God Slayer Inferno, dart target parity, and Auric Exhaustion still have unknown reference details. No guesses were added.



## New simple check — 2026-12-24

- **Build #844: PASS.** The mod JAR built and resource checks passed. GitHub says the whole run finished successfully. No failed steps showed up.
- **Armor recipes: NOT DONE.** Four Auric armor recipes are missing. Only the Auric Codex recipe exists. We found no registered Auric ingot/raw item or Auric loot drop in the checked files.
- **Repair: NOT DONE.** The armor still has no repair ingredient. The code says `Ingredient.EMPTY`.
- **Do not guess.** The Codex recipe uses echo shards, books, and Exo Mechs Core. That does not prove what the armor needs.
- **Armor model files: PRESENT.** The live model has 41 bones and 74 cubes. It has a cape. The renderer connects the texture, idle animation, and glow layer.
- **Looks in game: NOT CHECKED.** We still need to open Minecraft and check fit, glow, animation, and cape.
- **Mystery effects: UNKNOWN.** God Slayer Inferno only has a known 100-tick duration. Dart target rules and Auric Exhaustion are not fully known. No guesses were added.
- **Game/server tests: NOT DONE.** A successful build does not prove the mod works in a real game or on a dedicated server.



## Simple follow-up — 2026-12-24 (Build #856)

- **Build 856: PASS.** GitHub finished the build successfully. No failed steps reported.
- **Auric armor recipes: STILL MISSING.** The game registers four armor pieces, but no Auric ingot/raw material item or Auric boss drop is registered.
- **Pictures are not items.** Auric ingot and ore PNG files exist in the project root, but that does not make those materials usable in Minecraft.
- **Repair: STILL EMPTY.** No approved repair item found.
- **Model files: CHECKED.** 41 bones, 74 cubes, cape bone, texture, idle animation, and glow layer are wired in source. We did not open Minecraft to check how they look.
- **Mystery powers: STILL UNKNOWN.** Inferno, dart target difference, and Auric Exhaustion need proof. No guessing.
- **Dedicated server/game test: NOT DONE.** Build passing does not prove the game works.


## Simple Auric Tesla update — 2026-12-24

- Found the exact four reference armor recipes.
- Found the exact repair item: Cataclysm Ignitium Ingot.
- Still cannot turn recipes on: the needed Cataclysm, TravelOptics, and Auric materials are not set up in this project.
- Did not guess ingredients or add dependencies.
- Auric Exhaustion is now registered: 6,000 ticks after Auric Charge ends.
- Revive cooldown stays persistent.
- Model files still show 41 bones and 74 cubes. Minecraft visuals were NOT tested.
- CI had a NeoForge API error; fixed the wrong method. New build runs #871–#876 were still running at last check.
- No game client or dedicated server was tested.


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
