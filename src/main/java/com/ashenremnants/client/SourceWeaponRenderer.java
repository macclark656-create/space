package com.ashenremnants.client;

import com.ashenremnants.item.SourceWeaponItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

/** Render the original RoACW weapon geometry and texture for each item. */
public final class SourceWeaponRenderer extends GeoItemRenderer<SourceWeaponItem> {
    public SourceWeaponRenderer(String weapon) {
        super(new GeoModel<SourceWeaponItem>() {
            @Override
            public ResourceLocation getModelResource(SourceWeaponItem item) {
                return ResourceLocation.fromNamespaceAndPath("roacw", "geo/item/weapon/" + weapon + ".geo.json");
            }

            @Override
            public ResourceLocation getTextureResource(SourceWeaponItem item) {
                // GeckoLib binds a texture directly, rather than using the block atlas's
                // animated-sprite ticker. Bind a cropped source frame instead of the
                // entire vertical animation sheet.
                int frames = switch (weapon) {
                    case "phaseblade" -> 8;
                    case "phaseslayer" -> 21;
                    case "singularity" -> 10;
                    default -> 0;
                };
                if (frames > 0) {
                    int ticksPerFrame = weapon.equals("phaseblade") ? 2 : 1;
                    long frame = net.minecraft.Util.getMillis() / (50L * ticksPerFrame) % frames;
                    return ResourceLocation.fromNamespaceAndPath("roacw", "textures/item/weapon/" + weapon + "_frame_" + frame + ".png");
                }
                return ResourceLocation.fromNamespaceAndPath("roacw", "textures/item/weapon/" + weapon + ".png");
            }

            @Override
            public ResourceLocation getAnimationResource(SourceWeaponItem item) {
                return ResourceLocation.fromNamespaceAndPath("ashenremnants", "animations/source_weapon.animation.json");
            }
        });
    }
}
