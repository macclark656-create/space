# create test modpack compatibility target

This document records the uploaded `create test 1.0.0.mrpack` as the integration target for Ashen Remnants. Values below were checked against the profile's Modrinth manifest and archive contents, not inferred from the project build files.

## Exact profile target

- Profile: `create test`, version `1.0.0`
- Minecraft: `1.21.1`
- NeoForge: `21.1.266`
- Create: `6.0.10`
- Iron's Spells 'n Spellbooks: `3.16.5`
- Accessories: `1.1.0-beta.54+1.21.1`
- Curios: `9.6.1-1.21.1`
- GeckoLib: `4.9.6`
- JEI: `19.76.1.484`

The profile manifest indexes 188 mod files and the archive contains 52 additional mod JARs under overrides. The active pack includes a large Create addon ecosystem, Iron's Spells addons, and both Accessories and Curios. Disabled files (for example, filenames ending in `.jar.disabled`) are not treated as active mods.

No Ashen Remnants file appears in the profile archive, so the uploaded pack is a clean compatibility target rather than a pack that already contains the mod.

## Integration requirements

1. Keep the core mod buildable against Minecraft 1.21.1, NeoForge 21.1.266, and Java 21.
2. Validate Create mechanical-crafting recipes against Create 6.0.10.
3. Validate Iron's Spells spell registration and spell data against 3.16.5.
4. Do not assume Accessories and Curios are interchangeable. Existing Ashen Remnants accessory items use the Accessories API; Curios support would need a separate integration.
5. Check recipe IDs, registry IDs, item/attribute interactions, and client resource loading against the pack's active mods and addons.
6. Avoid adding new major world-generation changes or bosses outside the approved Ashen Remnants scope.
7. Keep Create and Accessories marked required while core classes directly reference their APIs. Changing metadata to optional alone would risk class-loading failures; optional support requires isolating integration code first.
8. Do not claim pack compatibility until the mod has been installed into this exact profile and client/server startup plus gameplay have been tested.

## Current code risks to validate

- `ModItems` directly references Create's `SequencedAssemblyItem`, so Create is currently a hard dependency.
- `AttributeAccessoryItem` directly extends Accessories' `AccessoryItem`, so Accessories is currently a hard dependency.
- The profile also has Curios installed, but the mod does not currently register a Curios implementation.
- Existing Exo-Tech mechanical-crafting recipes use Create's recipe type; they still need in-game recipe viewer and crafting validation in Create 6.0.10.
- The current Exo-Tech recipe chain is not yet gated by Exo Mechs progression materials.

## Next verification pass

- Build against the exact pack jars and check all dependency API signatures.
- Install the resulting JAR in a copy of this profile.
- Verify dedicated-server startup, client startup, resource loading, JEI recipe display, mechanical crafting, spell casting, and accessory equipment.
- Test with and without optional compatibility mods only after their integrations have been isolated.
