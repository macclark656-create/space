# Source weapon rendering

- SourceWeaponItem now implements GeckoLib GeoItem and supplies a per-item renderer.
- SourceWeaponRenderer points at the original RoACW geometry and weapon textures imported from the source JAR.
- The build-time model linker uses the source display transforms, including the Murasama held model name.
- A shared empty animation resource is used for static geometry. This is not a port of source animations.

## Not yet verified

The code has not been compiled or tested in Minecraft. Check the GitHub Actions build and test first/third person, GUI, ground and item frames. The source GUI icons are not yet integrated with the custom renderer; the model linker now selects the 3D model for all display contexts. Source glow masks and special render layers are not yet ported.

Weapon-specific spell containers, spell implementations, stats, effects and animations remain to be ported. The recovered preset mapping in roacw-weapon-spells.json is data, not working spell behavior. Do not treat these items as a complete source mod port.
