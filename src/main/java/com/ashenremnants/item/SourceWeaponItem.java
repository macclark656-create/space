package com.ashenremnants.item;

import com.ashenremnants.client.SourceWeaponRenderer;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.function.Consumer;

/** Source weapon geometry is loaded from the original RoACW asset namespace. */
public class SourceWeaponItem extends SwordItem implements GeoItem {
    private final String weapon;
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public SourceWeaponItem(Tier tier, Properties properties, String weapon) {
        super(tier, properties);
        this.weapon = weapon;
    }

    public String sourceWeapon() {
        return weapon;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {}

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
        consumer.accept(new GeoRenderProvider() {
            private SourceWeaponRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getGeoItemRenderer() {
                if (renderer == null) renderer = new SourceWeaponRenderer(weapon);
                return renderer;
            }
        });
    }
}
