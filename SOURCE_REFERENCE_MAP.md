# Source Reference Map — Ashen Remnants

This file records the exact reference inputs supplied for the current design pass. It is deliberately conservative: it does not invent visual details that have not been inspected, and it distinguishes reference intent from implementation.

## Supplied visual references

| Input | Supplied file | Use in this project | Verification status |
|---|---|---|---|
| Image reference A | `images.webp` | General visual reference supplied with the project conversation. | File received; detailed visual notes still need to be transcribed before implementation. |
| Image reference B | `screenshot-2026-11-28-154523-png.webp` | Screenshot reference supplied with the project conversation. | File received; detailed visual notes still need to be transcribed before implementation. |
| Armor reference | `catastrophe-and-cataclysm-armors-png.webp` | Reference for the Catastrophe and Cataclysm armor direction. | File received; exact part-by-part silhouette/material notes still need to be transcribed. |
| Image reference C | `screenshot-2026-11-28-154659-png.webp` | Screenshot reference supplied with the project conversation. | File received; detailed visual notes still need to be transcribed before implementation. |

The four files above are conversation attachments, not files currently tracked in this repository. Do not assume they are present in the build.

## Supplied video references

The conversation's `videos.txt` contains these two references:

- `https://www.youtube.com/shorts/vNWoo-5byCk`
- `https://www.youtube.com/shorts/4iy2lHx84eI`

The current source-review environment could not retrieve either video. Their content must therefore remain **unverified** until the clips can be reviewed directly. No boss movement, attack timing, animation, camera behavior, or visual feature should be attributed to either clip without that review.

## Existing project design sources

The repository's own `DEVELOPMENT_ROADMAP.md` defines these encounter identities and environments:

| Encounter ID | Roadmap identity | Environment |
|---|---|---|
| `dune_wyrm` | Desert Scourge-inspired encounter | Desert |
| `ember_echo` | Calamitas Clone-inspired encounter | Overworld |
| `tidebreaker` | Leviathan + Anahita-inspired combined encounter | Ocean |
| `profaned_seraph` | Providence-inspired encounter | Overworld, day |
| `star_devourer` | Devourer of Gods-inspired encounter | Overworld, night |
| `cinder_drake` | Yharon-inspired encounter | Jungle |
| `ironclad_trinity` | Exo Mechs-inspired encounter | Overworld |
| `ashen_witch_queen` | Supreme Witch, Calamitas-inspired encounter | Overworld |

The roadmap states that these are inspirations for progression shape. The project README requires original names, stats, code, and art. Those constraints remain in force: references guide the design target, but source-game assets or copied proprietary code are not to be imported.

## One-to-one implementation rule

For every boss or armor feature, implementation work must have a traceable entry containing:

1. The exact source file or video timestamp being used.
2. The observed feature (silhouette, proportions, materials, movement, attack telegraph, phase transition, or armor piece).
3. The corresponding Ashen Remnants asset/class/resource path.
4. Any intentional adaptation required by Minecraft's blocky 3D style and the project's original-art requirement.
5. Verification state: `Planned`, `Written`, `Compiled`, `Tested`, or `Verified in-game`.

Do not mark an entry source-matched merely because its name is inspired by a reference encounter. For the two inaccessible videos, leave source-specific behavior unimplemented or explicitly marked as awaiting review rather than guessing.

## Current implementation baseline

The checked-in code currently has the boss progression enum, world-wide defeat data, death event hook, and generic summon-item class. The repository progress notes state that no boss entity types, entity models, animations, AI, or registered summon items exist yet. These are foundations only; this map does not upgrade their status.

## Build baseline checked for this audit

The latest Actions run visible during this audit was run #23 for commit `158e57b5d1ddac3586239ca88c73d3535105ca28`, with conclusion `success`. That confirms the repository state at that commit passed its CI build. It does not verify in-game behavior or source fidelity of any boss or armor.
