/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import micdoodle8.mods.galacticraft.core.tile.OxygenDistributorBlockEntity;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import org.joml.Matrix4f;

/**
 * Renders the translucent cyan oxygen bubble sphere around active {@link OxygenDistributorBlockEntity} blocks.
 */
public class OxygenDistributorRenderer implements BlockEntityRenderer<OxygenDistributorBlockEntity> {
    private static final ResourceLocation WHITE_TEXTURE = ResourceLocation.withDefaultNamespace("textures/misc/white.png");
    private static final int LAT_BANDS = 16;
    private static final int LON_SEGMENTS = 24;

    public OxygenDistributorRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public boolean shouldRenderOffScreen(OxygenDistributorBlockEntity blockEntity) {
        return true;
    }

    @Override
    public AABB getRenderBoundingBox(OxygenDistributorBlockEntity blockEntity) {
        return new AABB(blockEntity.getBlockPos()).inflate(OxygenDistributorBlockEntity.MAX_RADIUS + 1.0);
    }

    @Override
    public void render(
            OxygenDistributorBlockEntity blockEntity,
            float partialTick,
            PoseStack poseStack,
            MultiBufferSource bufferSource,
            int packedLight,
            int packedOverlay) {
        float radius = blockEntity.getBubbleRadius();
        if (radius <= 0.05F) {
            return;
        }

        poseStack.pushPose();
        poseStack.translate(0.5D, 0.5D, 0.5D);

        Matrix4f pose = poseStack.last().pose();
        VertexConsumer vc = bufferSource.getBuffer(RenderType.entityTranslucent(WHITE_TEXTURE));
        float r = 0.35F;
        float g = 0.85F;
        float b = 1.0F;
        float a = 0.22F;

        for (int lat = 0; lat < LAT_BANDS; lat++) {
            float theta0 = Mth.PI * lat / LAT_BANDS;
            float theta1 = Mth.PI * (lat + 1) / LAT_BANDS;
            float y0 = Mth.cos(theta0) * radius;
            float y1 = Mth.cos(theta1) * radius;
            float r0 = Mth.sin(theta0) * radius;
            float r1 = Mth.sin(theta1) * radius;

            for (int lon = 0; lon < LON_SEGMENTS; lon++) {
                float phi0 = Mth.TWO_PI * lon / LON_SEGMENTS;
                float phi1 = Mth.TWO_PI * (lon + 1) / LON_SEGMENTS;

                float x00 = Mth.cos(phi0) * r0;
                float z00 = Mth.sin(phi0) * r0;
                float x01 = Mth.cos(phi1) * r0;
                float z01 = Mth.sin(phi1) * r0;
                float x10 = Mth.cos(phi0) * r1;
                float z10 = Mth.sin(phi0) * r1;
                float x11 = Mth.cos(phi1) * r1;
                float z11 = Mth.sin(phi1) * r1;

                // Outer face
                vertex(vc, pose, x00, y0, z00, r, g, b, a);
                vertex(vc, pose, x10, y1, z10, r, g, b, a);
                vertex(vc, pose, x11, y1, z11, r, g, b, a);
                vertex(vc, pose, x01, y0, z01, r, g, b, a);

                // Inner face (visible when standing inside the bubble)
                vertex(vc, pose, x01, y0, z01, r, g, b, a);
                vertex(vc, pose, x11, y1, z11, r, g, b, a);
                vertex(vc, pose, x10, y1, z10, r, g, b, a);
                vertex(vc, pose, x00, y0, z00, r, g, b, a);
            }
        }

        poseStack.popPose();
    }

    private static void vertex(VertexConsumer vc, Matrix4f pose, float x, float y, float z, float r, float g, float b, float a) {
        vc.addVertex(pose, x, y, z)
                .setColor(r, g, b, a)
                .setUv(0.0F, 0.0F)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(LightTexture.FULL_BRIGHT)
                .setNormal(0.0F, 1.0F, 0.0F);
    }
}
