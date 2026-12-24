# Auric Tesla recipe and exhaustion checkpoint — 2026-12-24

## Reference evidence

The supplied `roacw-1.2.4.jar` contains four shaped Auric Tesla recipes. Each recipe uses Charged Auric Ingots, the corresponding Cataclysm Ignitium armor piece, the matching Cataclysm Cursium armor piece, Cataclysm Witherite Ingot, and a slot-specific `roacw:craftable_with_tech_*` tag. The four tags each point to the matching TravelOptics mechanized exoskeleton piece.

The charged-ingot recipe combines four Auric Ingots, TravelOptics Withered Excrucis, Iron's Spells Lightning Bottle, and RoACW Ascendant Spirit Essence to produce four Charged Auric Ingots. Ascendant Spirit Essence uses Abyssal Energy, Bitterfrost Soul, and Ignited Fragment. The reference also includes Auric Ore / Deepslate Auric Ore / Raw Auric Chunk smelting and blasting routes and block conversions.

Compiled reference armor-material initialization confirms Cataclysm Ignitium Ingot as the Auric Tesla repair ingredient.

## Project blocker

Ashen Remnants currently registers none of the Auric ore, raw chunk, ingot, charged ingot, essence, or storage-block chain. Project metadata does not declare Cataclysm or TravelOptics, and no owner-approved replacement item mapping exists. The four armor recipes and repair therefore remain BLOCKED. No invented substitutions or dependencies were added; the current empty repair ingredient remains unchanged.

## Auric Exhaustion implementation

Reference event behavior applies 6,000 ticks of Auric Exhaustion when Auric Charge expires or is removed. The effect is harmful, has no curative items, and has no separate periodic damage behavior. Ashen Remnants now registers Auric Exhaustion and applies it from both NeoForge effect expiry and removal events. NeoForge 1.21.1 uses `fillEffectCures`; an older `getCurativeItems()` override caused CI failures and was corrected in commit `6942720eab5fea6b6abe93d5f6ccdda732368a23`.

The existing chestplate-only revive, 300-tick Auric Charge, persistent 6,300-player-tick cooldown, and clone persistence were preserved.

## Model source check

Active runtime geometry remains 41 bones / 74 cubes / 256×256, including cape. Renderer source selects the active runtime geometry, texture, idle animation, and automatic glow layer. The three animation target bones exist. No Minecraft client test was performed; visual fit, glow output, animation playback, and cape appearance remain UNVERIFIED. No capeless toggle was added.

## CI checkpoint

- Runs #857–#863: success.
- Runs #864–#870: failure from the incompatible `getCurativeItems()` override; the reported compiler error was “method does not override or implement a method from a supertype”.
- Commit `6942720eab5fea6b6abe93d5f6ccdda732368a23` replaces it with NeoForge 1.21.1 `fillEffectCures`.
- Runs #871–#876 were in progress at the time this note was authored; no final success is claimed for them.
- No client, dedicated-server, or multiplayer runtime test was performed.

## Relevant commits

- Auric Exhaustion class added: `601f9fc5fcb51223d8dc9084d11c16dd7da17527`
- Charge lifecycle handler added: `9a4fce34ca172bb9ecb69c379c53c58851cf02df`
- Auric effect registration: `cd306f4a63c7a215833b0258e03c396528fa23a8`
- Event listeners: `d35b3adbff9d081320983401bad593376e19d6de`
- NeoForge cure API correction: `6942720eab5fea6b6abe93d5f6ccdda732368a23`

No Auric recipe, repair ingredient, or presentation runtime behavior was changed in this checkpoint.


## CI closeout — 2026-12-24

- Runs #864–#870 failed on the obsolete NeoForge effect-cure override. The compiler reported that the method did not override a method from its supertype.
- Commit `6942720eab5fea6b6abe93d5f6ccdda732368a23` replaced it with the NeoForge 1.21.1 `fillEffectCures` extension.
- Run #871 (ID `51629726573`): **success**.
- Run #872 (ID `51629849107`): **failure** during the intermediate sequential revert state.
- Runs #873 (ID `51629856020`), #874 (ID `51629863229`), #875 (ID `51629868664`), and #876 (ID `51629874651`): **success**.
- Run #876 built commit `379c50730c8c0bf6b892db4409fba3aeeebf95e0`. Java 21 setup, dependency fetch, resource/model validation, Gradle JAR build, JAR upload, and audit/upload steps all passed.
- Runs #877–#882 are documentation-commit workflows and were still in progress at this closeout. The latest known run is #882 (ID `51630050562`) for commit `2b04cb6a5a804039924d78fc76432b14a3cae429`.
- No Minecraft client, dedicated-server, or multiplayer runtime test was performed. The successful CI build is not runtime verification.
