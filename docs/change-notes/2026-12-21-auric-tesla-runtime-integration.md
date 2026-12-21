# Auric Tesla armor runtime integration — 2026-12-21

## Implemented

- Added `auric_tesla_armor_runtime.geo.json`, a GeckoLib-compatible runtime adaptation of the existing independently authored 13-bone Blockbench geometry.
- Preserved all 19 cubes, cube origins/sizes, pivots, rotations, UVs, and the existing 128×128 texture atlas. The adaptation changes the six body-part root names and inserts standard armor child bones:
  - `head` → `bipedHead` → `armorHead`
  - `body` → `bipedBody` → `armorBody`
  - positive-X `rightArm` → `bipedLeftArm` → `armorLeftArm`
  - negative-X `leftArm` → `bipedRightArm` → `armorRightArm`
  - positive-X `rightLeg` → `bipedLeftLeg` → `armorLeftLeg`
  - negative-X `leftLeg` → `bipedRightLeg` → `armorRightLeg`
- Added `AuricTeslaArmorItem` and `AuricTeslaArmorRenderer`, using the independent runtime geometry and staged project texture.
- Registered Auric Tesla armor material and all four armor items (helmet, chestplate, leggings, boots), added them to the Ashen Remnants creative tab, and added item models/localized names.
- Applied reference-confirmed protection values (helmet 13, chestplate 18, leggings 16, boots 13), enchantment value 18, toughness 10, and zero knockback resistance. Durability multiplier is 45. The vanilla equip sound is Netherite as a project fallback.
- Repair ingredient is currently empty because a project-approved repair/progression ingredient has not been confirmed.
- Added an empty animation resource and intentionally did not invent idle motion; the source JAR's Auric Tesla idle entry has no bone channels.

## Still incomplete / not verified

- No crafting recipes or survival progression path have been added. Source recipes depend on Cataclysm items and a source-specific tag that are not confirmed as project dependencies.
- No dedicated glow-mask layer has been added; the staged independent Blockbench texture is the renderer's base texture.
- Item inventory icons use vanilla golden armor sprites as temporary placeholders; dedicated original Auric Tesla icons remain outstanding.
- No Gradle build, CI pass, client startup, dedicated-server startup, or in-game equipped-rendering test has completed at this checkpoint. The latest CI run was queued.
- Demonshade remains deferred and untouched. Accessories remain paused.

## Validation performed

- Parsed the runtime geometry JSON.
- Confirmed 19 bones, 19 cubes, all parent references resolve, and no cube data was removed.
- Confirmed all four item model files and localization keys were created.
- Extended `scripts/validate_resources.py` to check the Auric Tesla runtime geometry's six humanoid roots, six armor child bones, parent references, 19-bone/19-cube counts, texture dimensions, and four item model files. The validator now also compares each source bone's pivot, rotation, and cube data against its runtime counterpart to guard against accidental geometry/UV changes. Commits: `18fac2980c7158f3ba586397eaf87c2b1b835bbe`, `837eece4292bf514f056e16380d9f49619ea077f`, and `82bdf85dd2cb0b65c6d88c1d1838e58650c31af9`.


## Visual asset quality recheck

A visual inspection of the actual 128×128 PNG shows that the current texture is a simple set of flat color swatches and geometric motifs, not a finished, detailed armor texture. The geometry is also a compact 13-bone/19-cube draft. Runtime registration is now connected, but this does **not** meet the intended detailed Minecraft-style final-art standard yet. Keep the existing model/texture as the current draft and schedule a dedicated visual-detail pass with an approved design reference; do not label the armor visually complete.


## Reference comparison and visual-detail brief

- The reference JAR's Auric Tesla armor geometry contains 41 bones and 74 cubes at 256×256 texture resolution; the independent Ashen Remnants draft currently contains 13 bones and 19 cubes at 128×128. This confirms the project asset is an early blockout, not a detailed equivalent.
- The reference visual direction reads as warm gold/brass plating over dark charcoal structure, with red/orange energy accents and small cool blue/cyan highlights. Treat these as broad visual cues only; author new shapes, UVs, and pixel art independently rather than copying source geometry or textures.
- Detail-pass targets: a more articulated helmet/crest, segmented shoulder plates, layered torso/chest focal structure, readable belt/back silhouette, separated thigh and boot armor, and a coherent emissive accent treatment. Keep the current geometry and texture as a preserved draft until the new independent art is reviewed.

- The source archive also includes both caped and capeless Auric Tesla geometry variants. The current independent Ashen Remnants draft has no cape; confirm the intended presentation against the supplied visual reference before adding one. The source hierarchy includes additional helmet plume/mask, chest, shoulder, and boot segmentation that the current compact draft does not yet represent.

- Localized the four pieces with the source-facing names Royal Helm, Cuirass, Cuisses, and Boots; the resource validator now checks all four localization keys. Registry IDs remain slot-oriented for the current Ashen Remnants implementation.

- During the final armor-scope sweep, removed eight obsolete Ashen Plate/Voidweave item localization keys from both the staged and runtime English language files. Those sets now have no leftover item-name translations in either language resource.
