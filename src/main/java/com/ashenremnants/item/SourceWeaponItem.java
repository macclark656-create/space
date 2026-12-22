package com.ashenremnants.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.ItemStack;

/** Initial gameplay effects for the imported weapon set; not a source-faithful port. */
public class SourceWeaponItem extends SwordItem {
    private final String weapon;

    public SourceWeaponItem(Tier tier, Properties properties, String weapon) {
        super(tier, properties);
        this.weapon = weapon;
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (!attacker.level().isClientSide()) {
            switch (weapon) {
                case "belladonna_spirit_staff" -> target.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 0));
                case "corvid_harbinger_staff" -> target.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 40, 0));
                case "defiled_greatsword" -> target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60, 0));
                case "earth_splitter" -> target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1));
                case "endo_hydra_staff" -> target.addEffect(new MobEffectInstance(MobEffects.POISON, 80, 0));
                case "high_ruler_sword" -> target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 100, 0));
                case "murasama_blade" -> target.setRemainingFireTicks(Math.max(target.getRemainingFireTicks(), 60));
                case "phaseblade" -> target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 0));
                case "phaseslayer" -> target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 80, 0));
                case "the_burning_sky" -> target.setRemainingFireTicks(Math.max(target.getRemainingFireTicks(), 100));
                case "the_hive" -> target.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 0));
            }
        }
        return super.hurtEnemy(stack, target, attacker);
    }
}
