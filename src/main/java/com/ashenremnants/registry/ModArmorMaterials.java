package com.ashenremnants.registry;

import com.ashenremnants.AshenRemnants;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.List;

public final class ModArmorMaterials {
    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS =
            DeferredRegister.create(Registries.ARMOR_MATERIAL, AshenRemnants.MODID);

    // Exo-Tech: Create-manufactured, top-tier defense, caster/skirmisher hybrid
    // Exo-Tech: Create-manufactured, top-tier defense, caster/skirmisher hybrid
    public static final Holder<ArmorMaterial> EXO_TECH = ARMOR_MATERIALS.register("exo_tech", () ->
            new ArmorMaterial(defense(4, 9, 7, 4), 18, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(ModItems.EXO_ALLOY_INGOT.get()),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "exo_tech"))),
                    3.0F, 0.1F));

    // Reference-confirmed Auric Tesla protection/enchantment/toughness values.
    // Repair ingredient is intentionally empty until a project-approved progression material is defined.
    public static final Holder<ArmorMaterial> AURIC_TESLA = ARMOR_MATERIALS.register("auric_tesla", () ->
            new ArmorMaterial(defense(13, 18, 16, 13), 18, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.EMPTY,
                    List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "auric_tesla"))),
                    10.0F, 0.0F));

    public static final Holder<ArmorMaterial> ARSENAL_T1 = ARMOR_MATERIALS.register("arsenal_t1", () ->
            new ArmorMaterial(defense(3, 8, 6, 3), 18, SoundEvents.ARMOR_EQUIP_CHAIN,
                    () -> Ingredient.EMPTY,
                    List.of(new ArmorMaterial.Layer(ResourceLocation.withDefaultNamespace("iron"))),
                    0.0F, 0.0F));

    // Protection and durability from RoACW 1.2.4 ROACWArmorMaterials.
    public static final Holder<ArmorMaterial> DISTORTED_ENVOY = ARMOR_MATERIALS.register("distorted_envoy", () ->
            new ArmorMaterial(defense(6, 11, 8, 6), 18, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.EMPTY, List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "distorted_envoy"))), 0.0F, 0.0F));

    // Protection and durability from RoACW 1.2.4 ROACWArmorMaterials.
    public static final Holder<ArmorMaterial> EARTHEN_PALADIN = ARMOR_MATERIALS.register("earthen_paladin", () ->
            new ArmorMaterial(defense(7, 11, 9, 8), 18, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.EMPTY, List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "earthen_paladin"))), 0.0F, 0.0F));

    // Protection and durability from RoACW 1.2.4 ROACWArmorMaterials.
    public static final Holder<ArmorMaterial> FEARMONGER = ARMOR_MATERIALS.register("fearmonger", () ->
            new ArmorMaterial(defense(7, 13, 10, 7), 18, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.EMPTY, List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "fearmonger"))), 0.0F, 0.0F));

    // Protection and durability from RoACW 1.2.4 ROACWArmorMaterials.
    public static final Holder<ArmorMaterial> PLAGUEBRINGER = ARMOR_MATERIALS.register("plaguebringer", () ->
            new ArmorMaterial(defense(6, 10, 8, 6), 18, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.EMPTY, List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "plaguebringer"))), 0.0F, 0.0F));

    private static EnumMap<ArmorItem.Type, Integer> defense(int boots, int chest, int legs, int helmet) {
        EnumMap<ArmorItem.Type, Integer> map = new EnumMap<>(ArmorItem.Type.class);
        map.put(ArmorItem.Type.BOOTS, boots);
        map.put(ArmorItem.Type.LEGGINGS, legs);
        map.put(ArmorItem.Type.CHESTPLATE, chest);
        map.put(ArmorItem.Type.HELMET, helmet);
        map.put(ArmorItem.Type.BODY, 0);
        return map;
    }

    private ModArmorMaterials() {}
}
