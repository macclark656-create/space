# RoACW 1.2.4 spell configuration reference

Read from the constructors in the supplied JAR with javap. This is reference data, not a spell implementation. Values are original defaults; do not assume all original schools exist in Ashen Remnants. Cast time is in ticks. A missing school is not yet resolved.

| Spell class | School | Rarity | Max level | Cooldown seconds | Mana per level | Base mana | Base power | Power per level | Cast ticks |
|---|---|---|---:|---:|---:|---:|---:|---:|---:|
| FinalRendSpell | Exo | Legendary | 5 | 16 | 15 | 150 | 25 | 1 | 70 |
| QuickStrikeSpell | Exo | Legendary | 5 | 16 | 15 | 50 | 5 | 3 | 6 |
| BurningMeteorSpell | Fire | Legendary | 5 | 30 | 5 | 10 | 12 | 3 | 20 |
| DreadSpell | Fire | Rare | 5 | 25 | 10 | 50 | 5 | 1 | 0 |
| SummonDarkRavenSpell | Fire | Legendary | 3 | 180 | 25 | 50 | 2 | 1 | 20 |
| ImpalingColumnSpell | unresolved | Rare | 5 | 30 | 15 | 75 | 10 | 5 | 15 |
| EarthlyVirtueSpell | Holy | Rare | 3 | 60 | 15 | 75 | 4 | 1 | 15 |
| SummonEndoHydraSpell | Ice | Legendary | 2 | 180 | 50 | 200 | 2 | 1 | 20 |
| SummonMiniPlaguebringerSpell | Lightning | Epic | 8 | 180 | 15 | 70 | 4 | 1 | 25 |
| SummonViriliSpell | Lightning | Legendary | 1 | 240 | 15 | 70 | 4 | 1 | 25 |
| PestilenceCloakSpell | Nature | Rare | 3 | 45 | 25 | 100 | 1 | 1 | 0 |
| SummonBelladonnaSpiritSpell | Nature | Common | 3 | 60 | 10 | 40 | 2 | 1 | 20 |

The original spell classes reference RoACW entities and other dependencies. Porting requires checking each cast type, animation, effects, targeting, summon entity and associated resources against the target API. This table does not establish gameplay parity or compilation.
