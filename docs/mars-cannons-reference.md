# Mars Cannons reference inspection

Baseline: main at 4da4a21b1e60e750e85f59b577cfbbc1172900eb. Issue #3 is the project requirements reference. Exo-Tech mapping is already established.

## Source and observations

Reference: supplied roacw-1.2.4.jar. Inspected class signatures and selected bytecode with javap, and listed archive assets. This is not a complete behavioral port or an in-game verification.

- MarsCannonsSummonC2S has server-side activation, active-player and pending-respawn maps, dimension/respawn/logout hooks, and methods for spawning and discarding the pair. Its missile interval constant is 140 ticks and dimension respawn delay is 5 ticks. Its target search queries living entities in a 32-block inflated bounding box and selects the nearest matching predicate. The predicate needs further inspection before reproducing it.
- RailgunCannonEntity has owner and attack-state synchronization fields, combat cooldowns, compression/spin states, attack sequence tracking, and contact-hit tracking. The class also references spawn, idle, compression and spin animations.
- UnstableEnergyCannonEntity is a separate entity; both cannon models and renderers use GeckoLib. The renderers include glow and outline layers; the energy renderer has muzzle sampling. These signatures alone do not establish the complete animation timing or damage behavior.
- The archive contains assets/roacw/{geo,animations,textures}/entity/armorset_summon/ entries for mars_railgun_cannon and mars_unstable_energy_cannon, plus glow masks. Asset reuse must be checked against authorization and the target project's asset pipeline. No reference assets were copied in this change.

## Status and remaining work

MarsCannonsArmor checks the full Exo-Tech set. MarsCannonsSessions tracks a pair and handles server tick and shutdown cleanup. Neither creates or activates a cannon. No complete activation, entity registration, targeting, attack timing, rendering, synchronization, or gameplay verification is implemented by this documentation change.

Next: inspect the remaining bytecode and animation assets, implement a server-authoritative activation path and registered entities, connect client renderers and input, then build and test in single-player and multiplayer. Verify cooldowns, owner death, armor removal, logout, dimension transitions, respawn and shutdown. Document any differences from the reference and the provenance of each asset. A successful build is not a gameplay test.
