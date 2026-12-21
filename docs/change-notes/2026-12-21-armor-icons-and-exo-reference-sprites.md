# Restore Auric Tesla inventory sprites and apply supplied Exo references

- Restored the four Auric Tesla inventory sprites to their previous known-good versions from commit `a51daf95cc1b41be5b8d6bb447d9637e3137903e`, reversing the unintended redraw in the latest icon pass.
- Replaced `exo_circuit.png` with the user-provided Mysterious Circuitry sprite, following the same direct-reference treatment as the Dubious Plating item.
- Replaced `exo_mechs_core.png` with the user-provided Exo Prism sprite, converted to PNG for the existing Minecraft texture path.
- No item registry IDs, recipes, armor geometry, or Exo-Tech wearable model/texture files were changed. Build and in-game rendering verification pending.
