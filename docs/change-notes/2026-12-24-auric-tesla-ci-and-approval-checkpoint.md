# Auric Tesla CI and approval checkpoint — 2026-12-24

## Repository checkpoint

- Branch: `main`.
- Starting HEAD before this documentation pass: `5c211e2d92c3237053841a6df2e710040021bf28`.
- Target: Minecraft 1.21.1, NeoForge 21.1.266, Java 21.
- No gameplay, combat, or projectile behavior changed in this checkpoint.

## CI runs #877–#888

All twelve runs completed successfully. Each had one `build` job. Java 21 setup, Gradle 8.10.2 setup, dependency fetch, resource/model validation, Gradle JAR build, JAR upload, source/content audit, and audit upload steps succeeded. Failure-only diagnostic upload was skipped because no build failure occurred. There are no failure logs for these runs.

| Run | Run ID | Commit SHA | Result |
|---:|---:|---|---|
| 877 | 51630001137 | `15d82cabf27036cf11d7c37f9abb6ee73cc88b1f` | SUCCESS |
| 878 | 51630012248 | `9911deecbe3f96af2739b990ed1cc7865e7b72bb` | SUCCESS |
| 879 | 51630020934 | `306fd637dfcc22f4ed9a56d6dc0aa8343c05b131` | SUCCESS |
| 880 | 51630031797 | `58e298362a1d30881d1b8fab3980f52ed05cdd48` | SUCCESS |
| 881 | 51630039527 | `044e695ea5c306f35f8f83aeceebcba586d32cf5` | SUCCESS |
| 882 | 51630050562 | `2b04cb6a5a804039924d78fc76432b14a3cae429` | SUCCESS |
| 883 | 51630184512 | `10a09cb0d17aa17340b0c623105955976e0c9290` | SUCCESS |
| 884 | 51630192623 | `b8e643ca11afbc2afb60045c6aca364956d51eb1` | SUCCESS |
| 885 | 51630202191 | `5b96330ca33b203d4ec6375aa14fc3eff2d0b339` | SUCCESS |
| 886 | 51630211681 | `acc57e8d613263b7a9bada41c9cc3366f22dad18` | SUCCESS |
| 887 | 51630219143 | `a486a6f94c73820879e164ba54526d1795fb929a` | SUCCESS |
| 888 | 51630227399 | `5c211e2d92c3237053841a6df2e710040021bf28` | SUCCESS |

CI proves compilation, resource validation, packaging, and workflow steps only. It does not prove in-game or dedicated-server behavior.

## Dependency approval and recipe blockers

- Master Issue #3 does not approve Cataclysm or TravelOptics as project dependencies. The current `deps.tsv`, `build.gradle`, and `neoforge.mods.toml` do not declare either dependency.
- No target-version artifact/version for either dependency is pinned by the project. Compatibility with Minecraft 1.21.1 / NeoForge 21.1.266 is **UNVERIFIED**.
- Reference IDs confirmed in the existing recipe audit include `cataclysm:witherite_ingot`, repair item `cataclysm:ignitium_ingot`, TravelOptics mechanized exoskeleton helmet/chestplate/leggings/boots, `traveloptics:withered_excrucis`, and the matching `roacw:craftable_with_tech_*` tags. Do not guess Cataclysm armor slot IDs; re-extract the exact registry names from the reference recipe JSON before wiring them.
- The project has no owner-approved decision to add Auric Ore, Deepslate Auric Ore, Raw Auric Chunk, Auric Ingot, Charged Auric Ingot, Ascendant Spirit Essence, or Auric storage blocks.
- Four armor recipes and repair remain **BLOCKED**. Do not substitute materials or add dependencies before explicit approval.

Approval required:
1. Approve or reject Cataclysm and TravelOptics as optional/required dependencies for the exact target stack.
2. Approve or reject the complete Auric ore/raw/ingot/charged-ingot/essence/storage-block progression chain.
3. If approved, verify target-version mod artifacts and extract every exact matching armor item ID before implementing recipes or repair.

## Auric Exhaustion and revive

Current source files were re-opened at this checkpoint:

- `src/main/java/com/ashenremnants/effect/AuricExhaustionEffect.java` — blob SHA `aef696b92ab43a38e06950aa290e6e96a0b718c9`. It clears the cure set with NeoForge 1.21.1 `fillEffectCures`; no curative items are offered.
- `src/main/java/com/ashenremnants/ability/AuricChargeLifecycle.java` — blob SHA `2c027d33b26c22da11797adf0d17ee1bb49fad5a`. It applies 6,000 ticks on server-side Auric Charge expiry/removal.
- `src/main/java/com/ashenremnants/registry/ModEffects.java` — blob SHA `984525396c22c848d3ffd5e738e5d5b89fc953c9`. Registers `ashenremnants:auric_exhaustion`.
- `src/main/java/com/ashenremnants/AshenRemnants.java` — blob SHA `4125a51be4decd5d252d3edaf30b6a78bca088fd`. Registers both lifecycle listeners on the NeoForge event bus.
- Existing chestplate-only revive, 300-tick Auric Charge, persistent 6,300-player-tick cooldown, and clone persistence were not changed in this checkpoint.
- The staged root-level effect icon is not wired into active resources. Provenance/authorization remains **UNVERIFIED**.

## Presentation and runtime verification

- Active Auric geometry remains 41 bones / 74 cubes / 256×256 with cape bones.
- Existing renderer, texture, idle-animation, and glow-layer wiring is source-verified; animation targets exist.
- No Minecraft client test was performed. Helmet/body/shoulder/arm/leg/boot fit, front/side/back appearance, glow output, idle playback, and cape behavior remain **UNVERIFIED**.
- No dedicated-server startup or multiplayer test was performed. Source-level client separation is not runtime proof.
- No capeless switch was added.

## Scope

Preserve all eight approved encounters and all ten approved armor sets. Accessories remain paused. Do not start Earthen Paladin until Auric Tesla is actually complete. No combat/projectile changes were made.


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


## Auric Tesla continuation checkpoint — 2026-12-24 (CI #901–#906)

### CI verification

All six documentation-triggered GitHub Actions runs completed successfully. Each had one `build` job. Java 21 and Gradle 8.10.2 setup, dependency fetch, source inventory/resource generation, JSON/model-texture validation, JAR build, JAR upload, source/reference exports, built-JAR audit, and audit upload succeeded. Failure-only diagnostic upload was skipped because no failure occurred. No failed steps were reported.

| Run | Run ID | Commit SHA | Result |
|---:|---:|---|---|
| 901 | 51672033529 | `21b4d44c4da8d3c05fc7f01361a4c2c8a427bd39` | SUCCESS |
| 902 | 51672039572 | `f7417b7b6fae05cfea8c8963325deb480136357e` | SUCCESS |
| 903 | 51672045857 | `6bcf9f5fb2c6f6bb9f603c32558487214187442e` | SUCCESS |
| 904 | 51672052537 | `bcdb2f9bd4f67e3c26baf160ab85b03d1fc35437` | SUCCESS |
| 905 | 51672059167 | `467ea738bbc3ab5ab23a24a28283284dcbde1c48` | SUCCESS |
| 906 | 51672064617 | `a43dcaba724e537606bdbea88d92ac449371d9b3` | SUCCESS |

These results establish CI compilation, resource validation, packaging, and workflow audit only. They do not establish client rendering, dedicated-server startup, or multiplayer behavior.

### Approval and implementation gate

The current Issue #3 review still records approval for armor order only. Cataclysm/TravelOptics dependencies and the complete Auric material progression remain unapproved. Four Auric armor recipes and repair ingredient remain BLOCKED; no guessed IDs, substitutes, materials, recipes, or dependencies were added.

### Presentation/runtime and scope

The current documented active Auric geometry/renderer/texture/animation/glow wiring remains source-inspection evidence only. No Minecraft client, dedicated-server, or multiplayer test was performed. Armor fit, front/side/back appearance, glow, idle playback, and cape behavior remain UNVERIFIED. No source gameplay, combat, or projectile behavior was changed. Accessories remain paused, and Earthen Paladin remains gated on Auric Tesla completion.

### Next safe task

Arrange a real Minecraft client presentation check using the current built JAR and record observations for each armor slot, all viewing angles, glow, idle animation, and cape. If no client is available, keep these items UNVERIFIED. Do not alter gameplay to compensate for unobserved visual issues.
