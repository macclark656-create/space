# Ashen Remnants (working title)

Original Iron's Spells 'n Spellbooks addon for Minecraft 1.21.1 / NeoForge 21.1.266.
Calamity-inspired *progression shape*, original names, stats, code and art. Not a copy of ROACW.

## First build contents
- Materials: Ash Ingot, Void Thread
- Armor: Ashen Plate (heavy, melee), Voidweave (light, caster) with full-set bonuses
- Weapons: Emberfang Rapier, Ashen Warhammer, Stormglass Dagger, Hexbound Scepter
- Accessories (Accessories mod): Ember Signet (ring), Voidthread Amulet (necklace), Cinderheart Charm (charm), Ashen Sash (belt)
- All textures are generated placeholders: replace files under src/main/resources/assets/ashenremnants/textures/

## Build
1. `./scripts/fetch-deps.sh` (downloads the exact pack jars into ./libs; CI does this automatically)
2. `gradle build` (Gradle 8.10+, Java 21); the jar lands in build/libs

## Status
| Stage | State |
|---|---|
| Source written | yes |
| Compiled | NO |
| Tests | none |
| Verified in-game | NO |

Highest-risk spots if compile fails: AttributeAccessoryItem (Accessories API),
AttributeRegistry field names (Iron's Spells), ModDevGradle plugin version.
