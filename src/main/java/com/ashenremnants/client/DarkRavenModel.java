package com.ashenremnants.client;

import com.ashenremnants.entity.DarkRavenEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;
import com.ashenremnants.AshenRemnants;

/** Independently authored angular raven silhouette. */
public class DarkRavenModel extends EntityModel<DarkRavenEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "dark_raven"), "main");
    private final ModelPart body, left, right;
    public DarkRavenModel(ModelPart root) {
        body = root.getChild("body");
        left = body.getChild("left");
        right = body.getChild("right");
    }
    public static LayerDefinition layer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2, -2, -4, 4, 4, 8)
                .texOffs(0, 12).addBox(-2, -4, -7, 4, 4, 4)
                .texOffs(16, 12).addBox(-1, -2, -9, 2, 2, 2)
                .texOffs(0, 22).addBox(-2, 0, 4, 4, 1, 5),
                PartPose.offset(0, 16, 0));
        body.addOrReplaceChild("left", CubeListBuilder.create().texOffs(20, 0)
                .addBox(0, -1, -3, 9, 1, 6), PartPose.offset(2, 0, 0));
        body.addOrReplaceChild("right", CubeListBuilder.create().texOffs(20, 0)
                .mirror().addBox(-9, -1, -3, 9, 1, 6), PartPose.offset(-2, 0, 0));
        return LayerDefinition.create(mesh, 64, 32);
    }
    @Override public void setupAnim(DarkRavenEntity raven, float limbSwing, float limbAmount,
                                    float age, float yaw, float pitch) {
        int phase = raven.chargePhase();
        float flap = (float)Math.sin(age * (phase == 1 ? 0.9 : 0.5)) * 0.65f;
        if (phase == 2) flap = 0.12f; // folded wings during the dive
        left.zRot = flap;
        right.zRot = -flap;
        left.yRot = phase == 2 ? 0.45f : 0;
        right.yRot = phase == 2 ? -0.45f : 0;
        body.xRot = phase == 2 ? 0.55f : phase == 1 ? -0.2f : 0;
    }
    @Override public void renderToBuffer(com.mojang.blaze3d.vertex.PoseStack pose,
            com.mojang.blaze3d.vertex.VertexConsumer vertices, int light, int overlay, int color) {
        body.render(pose, vertices, light, overlay, color);
    }
}
