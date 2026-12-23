# Mars Cannons asset inventory

Reference JAR: roacw-1.2.4.jar. Archive listing confirms these paths (relative to assets/roacw/):

- geo/entity/armorset_summon/mars_railgun_cannon.geo.json
- geo/entity/armorset_summon/mars_unstable_energy_cannon.geo.json
- textures/entity/armorset_summon/mars_railgun_cannon.png
- textures/entity/armorset_summon/mars_railgun_cannon_glowmask.png
- textures/entity/armorset_summon/mars_unstable_energy_cannon.png
- textures/entity/armorset_summon/mars_unstable_energy_cannon_glowmask.png
- textures/entity/armorset_summon/mars_railgun_cannon.png.mcmeta
- textures/entity/armorset_summon/mars_railgun_cannon_glowmask.png.mcmeta
- animations/entity/armorset_summon/mars_railgun_cannon.animation.json
- animations/entity/armorset_summon/mars_unstable_energy_cannon.animation.json

GitHub main: the attempted directory lookups for src/main/resources/assets/ashenremnants and its geo subdirectory failed. Existing repository asset presence is unverified, not proven absent. Inspect the repository tree before adding files.

Caveman report: Jar has two cannon shapes, two skins, two glow skins, two animations. Railgun also has texture metadata. GitHub folder check failed. No assets copied. Check permission before reuse. Models and textures alone do not make cannons shoot. No build or game test performed.
