package com.goosemod;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class GooseModel extends EntityModel<GooseEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(GooseMod.MODID, "goose"), "main");

    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;

    public GooseModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition p = mesh.getRoot();

        p.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 0).addBox(-3F, -3F, -5F, 6F, 6F, 10F),
                PartPose.offset(0F, 17F, 0F));

        // neck + head + beak, rotating together
        p.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(32, 0).addBox(-1F, -7F, -1F, 2F, 7F, 2F)
                        .texOffs(40, 0).addBox(-1.5F, -10F, -2.5F, 3F, 3F, 3F)
                        .texOffs(40, 6).addBox(-1F, -9F, -5.5F, 2F, 1F, 3F),
                PartPose.offset(0F, 15F, -4F));

        p.addOrReplaceChild("tail",
                CubeListBuilder.create().texOffs(0, 16).addBox(-1.5F, -1F, 0F, 3F, 2F, 3F),
                PartPose.offset(0F, 15.5F, 5F));

        p.addOrReplaceChild("right_leg",
                CubeListBuilder.create()
                        .texOffs(12, 16).addBox(-1F, 0F, -1F, 2F, 4F, 2F)
                        .texOffs(20, 16).addBox(-1.5F, 3F, -2.5F, 3F, 1F, 3F),
                PartPose.offset(-1.5F, 20F, 1F));
        p.addOrReplaceChild("left_leg",
                CubeListBuilder.create()
                        .texOffs(12, 16).addBox(-1F, 0F, -1F, 2F, 4F, 2F)
                        .texOffs(20, 16).addBox(-1.5F, 3F, -2.5F, 3F, 1F, 3F),
                PartPose.offset(1.5F, 20F, 1F));

        p.addOrReplaceChild("right_wing",
                CubeListBuilder.create().texOffs(32, 10).addBox(-1F, 0F, -3F, 1F, 4F, 6F),
                PartPose.offset(-3F, 15F, 0F));
        p.addOrReplaceChild("left_wing",
                CubeListBuilder.create().texOffs(32, 10).addBox(0F, 0F, -3F, 1F, 4F, 6F),
                PartPose.offset(3F, 15F, 0F));

        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public void setupAnim(GooseEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        this.head.yRot = netHeadYaw * ((float) Math.PI / 180F);
        this.head.xRot = Mth.clamp(headPitch, -30F, 30F) * ((float) Math.PI / 180F);
        this.rightLeg.xRot = Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
        this.leftLeg.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.4F * limbSwingAmount;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer,
                               int packedLight, int packedOverlay, int color) {
        this.root.render(poseStack, buffer, packedLight, packedOverlay, color);
    }
}
