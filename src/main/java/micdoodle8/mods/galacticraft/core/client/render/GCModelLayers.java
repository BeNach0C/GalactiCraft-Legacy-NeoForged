/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.render;

import micdoodle8.mods.galacticraft.core.Constants;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/**
 * Custom {@link ModelLayerLocation}s for Galacticraft Legacy entities whose textures use 128x64 or 64x64 sheets.
 */
public final class GCModelLayers {
    public static final ModelLayerLocation EVOLVED_CREEPER =
            new ModelLayerLocation(Constants.rl("evolved_creeper"), "main");
    public static final ModelLayerLocation EVOLVED_SKELETON =
            new ModelLayerLocation(Constants.rl("evolved_skeleton"), "main");
    public static final ModelLayerLocation SKELETON_BOSS =
            new ModelLayerLocation(Constants.rl("skeleton_boss"), "main");
    public static final ModelLayerLocation EVOLVED_SPIDER =
            new ModelLayerLocation(Constants.rl("evolved_spider"), "main");
    public static final ModelLayerLocation EVOLVED_ZOMBIE =
            new ModelLayerLocation(Constants.rl("evolved_zombie"), "main");
    public static final ModelLayerLocation SPIDER_QUEEN =
            new ModelLayerLocation(Constants.rl("spider_queen"), "main");

    private GCModelLayers() {
    }

    public static LayerDefinition createEvolvedCreeperLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F), PartPose.offset(0.0F, 6.0F, 0.0F));
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(16, 16).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F), PartPose.offset(0.0F, 6.0F, 0.0F));
        CubeListBuilder leg = CubeListBuilder.create().texOffs(0, 16).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F);
        root.addOrReplaceChild("right_hind_leg", leg, PartPose.offset(-2.0F, 18.0F, 4.0F));
        root.addOrReplaceChild("left_hind_leg", leg, PartPose.offset(2.0F, 18.0F, 4.0F));
        root.addOrReplaceChild("right_front_leg", leg, PartPose.offset(-2.0F, 18.0F, -4.0F));
        root.addOrReplaceChild("left_front_leg", leg, PartPose.offset(2.0F, 18.0F, -4.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    private static MeshDefinition createSkeletonMesh() {
        MeshDefinition mesh = HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F);
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(40, 16).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 12.0F, 2.0F), PartPose.offset(-5.0F, 2.0F, 0.0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(40, 16).mirror().addBox(-1.0F, -2.0F, -1.0F, 2.0F, 12.0F, 2.0F), PartPose.offset(5.0F, 2.0F, 0.0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 16).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F), PartPose.offset(-2.0F, 12.0F, 0.0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 16).mirror().addBox(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F), PartPose.offset(2.0F, 12.0F, 0.0F));
        return mesh;
    }

    public static LayerDefinition createEvolvedSkeletonLayer() {
        return LayerDefinition.create(createSkeletonMesh(), 128, 64);
    }

    public static LayerDefinition createSkeletonBossLayer() {
        return LayerDefinition.create(createSkeletonMesh(), 128, 128);
    }

    private static MeshDefinition createSpiderMesh() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(32, 4).addBox(-4.0F, -4.0F, -8.0F, 8.0F, 8.0F, 8.0F), PartPose.offset(0.0F, 15.0F, -3.0F));
        root.addOrReplaceChild("neck", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F), PartPose.offset(0.0F, 15.0F, 0.0F));
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 12).addBox(-5.0F, -4.0F, -6.0F, 10.0F, 8.0F, 12.0F), PartPose.offset(0.0F, 15.0F, 9.0F));
        CubeListBuilder rightLeg = CubeListBuilder.create().texOffs(18, 0).addBox(-15.0F, -1.0F, -1.0F, 16.0F, 2.0F, 2.0F);
        CubeListBuilder leftLeg = CubeListBuilder.create().texOffs(18, 0).mirror().addBox(-1.0F, -1.0F, -1.0F, 16.0F, 2.0F, 2.0F);
        root.addOrReplaceChild("right_hind_leg", rightLeg, PartPose.offset(-4.0F, 15.0F, 2.0F));
        root.addOrReplaceChild("left_hind_leg", leftLeg, PartPose.offset(4.0F, 15.0F, 2.0F));
        root.addOrReplaceChild("right_middle_hind_leg", rightLeg, PartPose.offset(-4.0F, 15.0F, 1.0F));
        root.addOrReplaceChild("left_middle_hind_leg", leftLeg, PartPose.offset(4.0F, 15.0F, 1.0F));
        root.addOrReplaceChild("right_middle_front_leg", rightLeg, PartPose.offset(-4.0F, 15.0F, 0.0F));
        root.addOrReplaceChild("left_middle_front_leg", leftLeg, PartPose.offset(4.0F, 15.0F, 0.0F));
        root.addOrReplaceChild("right_front_leg", rightLeg, PartPose.offset(-4.0F, 15.0F, -1.0F));
        root.addOrReplaceChild("left_front_leg", leftLeg, PartPose.offset(4.0F, 15.0F, -1.0F));
        return mesh;
    }

    public static LayerDefinition createEvolvedSpiderLayer() {
        return LayerDefinition.create(createSpiderMesh(), 128, 64);
    }

    public static LayerDefinition createEvolvedZombieLayer() {
        MeshDefinition mesh = HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F);
        return LayerDefinition.create(mesh, 128, 64);
    }

    public static LayerDefinition createSpiderQueenLayer() {
        return LayerDefinition.create(createSpiderMesh(), 64, 64);
    }
}
