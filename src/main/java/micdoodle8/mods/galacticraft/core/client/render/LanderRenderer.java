/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.entities.LanderEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class LanderRenderer extends EntityRenderer<LanderEntity> {
    private static final ResourceLocation TEXTURE = Constants.rl("textures/model/lander.png");

    public LanderRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.shadowRadius = 1.0F;
    }

    @Override
    public void render(
            LanderEntity entity,
            float entityYaw,
            float partialTick,
            PoseStack poseStack,
            MultiBufferSource bufferSource,
            int packedLight) {
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - entityYaw));
        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        PoseStack.Pose pose = poseStack.last();

        // Main capsule body + lower descent stage
        addBox(pose, consumer, -0.75F, 0.35F, -0.75F, 0.75F, 1.85F, 0.75F, packedLight);
        addBox(pose, consumer, -0.95F, 0.0F, -0.95F, -0.65F, 0.45F, -0.65F, packedLight);
        addBox(pose, consumer, 0.65F, 0.0F, -0.95F, 0.95F, 0.45F, -0.65F, packedLight);
        addBox(pose, consumer, -0.95F, 0.0F, 0.65F, -0.65F, 0.45F, 0.95F, packedLight);
        addBox(pose, consumer, 0.65F, 0.0F, 0.65F, 0.95F, 0.45F, 0.95F, packedLight);

        poseStack.popPose();
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }

    private static void addBox(
            PoseStack.Pose pose, VertexConsumer vc,
            float x0, float y0, float z0,
            float x1, float y1, float z1, int light) {
        quad(pose, vc, x0, y0, z1, x1, y0, z1, x1, y1, z1, x0, y1, z1, 0, 0, 1, light);
        quad(pose, vc, x1, y0, z0, x0, y0, z0, x0, y1, z0, x1, y1, z0, 0, 0, -1, light);
        quad(pose, vc, x0, y0, z0, x0, y0, z1, x0, y1, z1, x0, y1, z0, -1, 0, 0, light);
        quad(pose, vc, x1, y0, z1, x1, y0, z0, x1, y1, z0, x1, y1, z1, 1, 0, 0, light);
        quad(pose, vc, x0, y1, z1, x1, y1, z1, x1, y1, z0, x0, y1, z0, 0, 1, 0, light);
        quad(pose, vc, x0, y0, z0, x1, y0, z0, x1, y0, z1, x0, y0, z1, 0, -1, 0, light);
    }

    private static void quad(
            PoseStack.Pose pose, VertexConsumer vc,
            float x0, float y0, float z0,
            float x1, float y1, float z1,
            float x2, float y2, float z2,
            float x3, float y3, float z3,
            float nx, float ny, float nz, int light) {
        vertex(pose, vc, x0, y0, z0, 0.0F, 1.0F, nx, ny, nz, light);
        vertex(pose, vc, x1, y1, z1, 1.0F, 1.0F, nx, ny, nz, light);
        vertex(pose, vc, x2, y2, z2, 1.0F, 0.0F, nx, ny, nz, light);
        vertex(pose, vc, x3, y3, z3, 0.0F, 0.0F, nx, ny, nz, light);
    }

    private static void vertex(
            PoseStack.Pose pose, VertexConsumer vc,
            float x, float y, float z, float u, float v,
            float nx, float ny, float nz, int light) {
        vc.addVertex(pose, x, y, z)
                .setColor(255, 255, 255, 255)
                .setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(light)
                .setNormal(pose, nx, ny, nz);
    }

    @Override
    public ResourceLocation getTextureLocation(LanderEntity entity) {
        return TEXTURE;
    }
}
