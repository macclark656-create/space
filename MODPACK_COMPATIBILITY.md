# create test modpack compatibility target

This document records the uploaded `create test 1.0.0.mrpack` profile as the integration target for Ashen Remnants.

## Pack target

- Minecraft: 1.21.1
- NeoForge: 21.1.266
- Create: 6.0.10
- Iron's Spells 'n Spellbooks: 3.16.5
- Accessories: 1.1.0-beta.54
- Curios: 9.6.1
- GeckoLib: 4.9.6
- JEI: 19.76.1.484

The profile also contains a large Create addon ecosystem, multiple Iron's Spells spell/compatibility addons, and both Accessories and Curios. The exact mod list is recorded in the Modrinth profile manifest; disabled entries are not treated as active mods.

## Integration requirements

1. Keep the core mod buildable against Minecraft 1.21.1, NeoForge 21.1.266, and Java 21.
2. Validate Create mechanical-crafting recipes against the pack's Create 6.0.10 version, not just the minimum Create version used by the standalone project.
3. Validate Iron's Spells spell registration and spell data against 3.16.5.
4. Avoid assuming Accessories and Curios are interchangeable. Any equipment integration must target the correct API and remain optional where feasible.
5. Check registry IDs, recipe conflicts, item/attribute interactions, and client resource loading against the pack's active mods.
6. Do not add new major world-generation changes or additional bosses beyond the approved Ashen Remnants scope.
7. Do not claim pack compatibility until the mod has been launched and tested in this exact profile.

## Current limitation

The uploaded profile does not currently contain an Ashen Remnants jar in its indexed mod list. This file records the target environment; it does not itself install the mod or prove runtime compatibility.

## Next verification pass

- Compare the project's declared mod dependencies with the pack's installed versions.
- Check Create and Iron's Spells API usage for version-specific assumptions.
- Check whether Create and Accessories can safely be optional without class-loading failures.
- Build the mod and then perform client/server startup and gameplay checks in the exported pack.
