package com.ashenremnants.registry;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

public enum ModTiers implements Tier {
    ASHEN(1800, 7.0F, 2.5F, 14, () -> Ingredient.of(net.minecraft.world.item.Items.IRON_INGOT)),
    STORMGLASS(900, 9.0F, 1.5F, 22, () -> Ingredient.of(net.minecraft.world.item.Items.AMETHYST_SHARD));

    private final int uses;
    private final float speed;
    private final float damage;
    private final int enchantValue;
    private final Supplier<Ingredient> repair;

    ModTiers(int uses, float speed, float damage, int enchantValue, Supplier<Ingredient> repair) {
        this.uses = uses; this.speed = speed; this.damage = damage;
        this.enchantValue = enchantValue; this.repair = repair;
    }

    @Override public int getUses() { return uses; }
    @Override public float getSpeed() { return speed; }
    @Override public float getAttackDamageBonus() { return damage; }
    @Override public TagKey<Block> getIncorrectBlocksForDrops() { return BlockTags.INCORRECT_FOR_DIAMOND_TOOL; }
    @Override public int getEnchantmentValue() { return enchantValue; }
    @Override public Ingredient getRepairIngredient() { return repair.get(); }
}
