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
