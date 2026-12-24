package com.ashenremnants.client.model;

import com.ashenremnants.entity.GodKillerDartEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;

/** Original compact, four-finned Auric dart model. */
public final class GodKillerDartModel extends EntityModel<GodKillerDartEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath("ashenremnants", "god_killer_dart"), "main");

    private final ModelPart root;

    public GodKillerDartModel(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("shaft",
                CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -0.5F, -5.0F, 1.0F, 1.0F, 10.0F),
                net.minecraft.client.model.geom.PartPose.ZERO);
        root.addOrReplaceChild("tip",
                CubeListBuilder.create().texOffs(16, 0).addBox(-1.0F, -1.0F, -7.0F, 2.0F, 2.0F, 2.0F),
                net.minecraft.client.model.geom.PartPose.ZERO);
        root.addOrReplaceChild("horizontal_fins",
                CubeListBuilder.create().texOffs(16, 8).addBox(-2.0F, -0.5F, 1.0F, 4.0F, 1.0F, 3.0F),
                net.minecraft.client.model.geom.PartPose.ZERO);
        root.addOrReplaceChild("vertical_fins",
                CubeListBuilder.create().texOffs(0, 8).addBox(-0.5F, -2.0F, 1.0F, 1.0F, 4.0F, 3.0F),
                net.minecraft.client.model.geom.PartPose.ZERO);
        return LayerDefinition.create(mesh, 32, 16);
    }

    @Override
    public void setupAnim(GodKillerDartEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        // The entity renderer aligns the model's local -Z axis to projectile velocity.
    }

    @Override
    public void renderToBuffer(com.mojang.blaze3d.vertex.PoseStack poseStack,
                               com.mojang.blaze3d.vertex.VertexConsumer buffer,
                               int packedLight, int packedOverlay,
                               int red, int green, int blue, int alpha) {
        root.render(poseStack, buffer, packedLight, packedOverlay,
                red / 255.0F, green / 255.0F, blue / 255.0F, alpha / 255.0F);
    }
}
