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

    // helmet, chestplate, leggings, boots
    public static final Holder<ArmorMaterial> ASHEN_PLATE = ARMOR_MATERIALS.register("ashen_plate", () ->
            new ArmorMaterial(defense(3, 7, 6, 3), 12, SoundEvents.ARMOR_EQUIP_IRON,
                    () -> Ingredient.of(ModItems.ASH_INGOT.get()),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "ashen_plate"))),
                    2.0F, 0.05F));

    public static final Holder<ArmorMaterial> VOIDWEAVE = ARMOR_MATERIALS.register("voidweave", () ->
            new ArmorMaterial(defense(1, 4, 3, 1), 25, SoundEvents.ARMOR_EQUIP_LEATHER,
                    () -> Ingredient.of(ModItems.VOID_THREAD.get()),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "voidweave"))),
                    0.0F, 0.0F));

    // Exo-Tech: Create-manufactured, top-tier defense, caster/skirmisher hybrid
    public static final Holder<ArmorMaterial> EXO_TECH = ARMOR_MATERIALS.register("exo_tech", () ->
            new ArmorMaterial(defense(4, 9, 7, 4), 18, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(ModItems.EXO_ALLOY_INGOT.get()),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "exo_tech"))),
                    3.0F, 0.1F));

    // Auric Tesla: high-tier golden armor with a lightning affinity.
    public static final Holder<ArmorMaterial> AURIC_TESLA = ARMOR_MATERIALS.register("auric_tesla", () ->
            new ArmorMaterial(defense(4, 9, 7, 4), 18, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(ModItems.AURIC_ALLOY.get()),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "auric_tesla"))),
                    3.0F, 0.10F));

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
