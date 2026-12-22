# Summon bytecode inspection — 2026-12-22

Reference: supplied roacw-1.2.4.jar. Inspection only; no summon is implemented or verified by this document. The archive is marked All Rights Reserved; do not redistribute assets without authorization. Use javap -c -p on the named classes for method bodies.

## Source inventory

- Dark Raven: net.kamaarion.roacw.spells.fire.SummonDarkRavenSpell and entity.summon.dark_raven.DarkRavenEntity, DarkRavenAttackGoal, DarkRavenFollowOwnerGoal, DarkRavenMoveControl. Entity implements IMagicSummon, tracks owner UUID, spell power, charge victims and charge state; follow and charge are distinct goals. Spell getSummonCountForLevel returns 2 + 2 * max(0, level - 1). getRavenHealth uses (20 + 5 * level) times the entity power multiplier. Inspect charge collision, damage and target filtering before porting.
- Endo Hydra: spells.ice.SummonEndoHydraSpell and entity.summon.endo_hydra.EndoHydraEntity. IMagicSummon; separate head targeting, pending beam fire and attack sequence state. Beam projectile class is entity.projectile.endo_hydra_beam.EndoHydraBeamEntity. Geometry and glow layer are separate.
- Mini Plaguebringer: spells.lightning.SummonMiniPlaguebringerSpell and entity.summon.mini_plaguebringer.MiniPlaguebringerEntity. IMagicSummon; formation movement, attack cooldown, pending target and attack animation state; nested MiniPlaguebringerAttackGoal.
- Virili: spells.lightning.SummonViriliSpell and entity.summon.virili.ViriliEntity. Charge animation and rotation lock, owner UUID; ViriliAttackGoal has a Phase enum, with ViriliOwnerHoverGoal and ImpulseFlightMoveControl. Do not assume the same summon lifecycle as the IMagicSummon entities.
- Belladonna Spirit: spells.nature.SummonBelladonnaSpiritSpell and entity.summon.belladonna_spirit.BelladonnaSpiritEntity. Implements RangedAttackMob and IMagicSummon; attack windup, movement control and wander goal. Petal projectile is entity.projectile.belladonna_petal.BelladonnaPetalEntity.

All five have corresponding geo/entity/summon, textures/entity/summon and textures/gui/spell_icons entries under assets/roacw. The first four also have corresponding animations/entity/summon entries; Belladonna has one too. Check each resource and its dependencies individually; source assets are not automatically authorized for redistribution.

## Remaining work

This is an inventory, not a complete behavioral specification. Inspect each spell's onCast and scaling methods, entity tick and goals, lifetime and owner cleanup, projectile behavior, and registration dimensions/attributes. Implement and test against the pinned Iron's Spells API. No new summon registration, renderer, or gameplay verification is claimed here.
