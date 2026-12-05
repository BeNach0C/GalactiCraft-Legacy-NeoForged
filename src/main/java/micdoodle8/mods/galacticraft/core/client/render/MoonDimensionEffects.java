/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.render;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.math.Axis;
import micdoodle8.mods.galacticraft.core.Constants;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.DimensionSpecialEffects;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

/**
 * Airless lunar sky renderer showing black space, stars, rotating Sun, and tidally locked Earth.
 */
public class MoonDimensionEffects extends DimensionSpecialEffects {
    private static final ResourceLocation SUN_TEXTURE = ResourceLocation.withDefaultNamespace("textures/environment/sun.png");
    private static final ResourceLocation EARTH_TEXTURE = Constants.rl("textures/gui/celestialbodies/earth.png");
    private static final float[] STAR_VERTS = generateStars();

    public MoonDimensionEffects() {
        super(Float.NaN, true, SkyType.NORMAL, false, false);
    }

    @Override
    public Vec3 getBrightnessDependentFogColor(Vec3 fogColor, float brightness) {
        return Vec3.ZERO;
    }

    @Override
    public boolean isFoggyAt(int x, int y) {
        return false;
    }

    @Override
    public float @Nullable [] getSunriseColor(float timeOfDay, float partialTicks) {
        return null;
    }

    @Override
    public boolean renderSky(
            ClientLevel level,
            int ticks,
            float partialTick,
            Matrix4f modelViewMatrix,
            Camera camera,
            Matrix4f projectionMatrix,
            boolean isFoggy,
            Runnable setupFog) {
        RenderSystem.depthMask(false);
        RenderSystem.disableBlend();
        FogRenderer.setupNoFog();

        PoseStack poseStack = new PoseStack();
        poseStack.mulPose(modelViewMatrix);

        float skyAngle = level.getTimeOfDay(partialTick) * 360.0F;
        renderStarfieldAndSun(poseStack, skyAngle);

        // Tidally locked Earth high in the lunar sky
        RenderSystem.enableBlend();
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(32.0F));
        poseStack.mulPose(Axis.XP.rotationDegrees(46.0F));
        Matrix4f earthMatrix = poseStack.last().pose();
        RenderSystem.setShaderTexture(0, EARTH_TEXTURE);
        BufferBuilder earthBuilder = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        float earthDist = 100.0F;
        float earthSize = 10.0F;
        earthBuilder.addVertex(earthMatrix, -earthSize, earthDist, -earthSize).setUv(0.0F, 0.0F);
        earthBuilder.addVertex(earthMatrix, earthSize, earthDist, -earthSize).setUv(1.0F, 0.0F);
        earthBuilder.addVertex(earthMatrix, earthSize, earthDist, earthSize).setUv(1.0F, 1.0F);
        earthBuilder.addVertex(earthMatrix, -earthSize, earthDist, earthSize).setUv(0.0F, 1.0F);
        BufferUploader.drawWithShader(earthBuilder.buildOrThrow());
        poseStack.popPose();

        RenderSystem.disableBlend();
        RenderSystem.depthMask(true);
        return true;
    }

    public static void renderStarfieldAndSun(PoseStack poseStack, float skyAngle) {
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(-90.0F));
        poseStack.mulPose(Axis.XP.rotationDegrees(skyAngle));
        Matrix4f starMatrix = poseStack.last().pose();

        RenderSystem.disableBlend();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder starBuilder = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        for (int i = 0; i < STAR_VERTS.length; i += 4) {
            float sx = STAR_VERTS[i];
            float sy = STAR_VERTS[i + 1];
            float sz = STAR_VERTS[i + 2];
            float size = STAR_VERTS[i + 3];
            starBuilder.addVertex(starMatrix, sx - size, sy, sz - size).setColor(255, 255, 255, 255);
            starBuilder.addVertex(starMatrix, sx - size, sy, sz + size).setColor(255, 255, 255, 255);
            starBuilder.addVertex(starMatrix, sx + size, sy, sz + size).setColor(255, 255, 255, 255);
            starBuilder.addVertex(starMatrix, sx + size, sy, sz - size).setColor(255, 255, 255, 255);
        }
        var starMesh = starBuilder.build();
        if (starMesh != null) {
            BufferUploader.drawWithShader(starMesh);
        }

        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate(
                GlStateManager.SourceFactor.SRC_ALPHA,
                GlStateManager.DestFactor.ONE,
                GlStateManager.SourceFactor.ONE,
                GlStateManager.DestFactor.ZERO);
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderTexture(0, SUN_TEXTURE);
        BufferBuilder sunBuilder = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        float sunDist = 100.0F;
        float sunSize = 18.0F;
        sunBuilder.addVertex(starMatrix, -sunSize, sunDist, -sunSize).setUv(0.0F, 0.0F);
        sunBuilder.addVertex(starMatrix, sunSize, sunDist, -sunSize).setUv(1.0F, 0.0F);
        sunBuilder.addVertex(starMatrix, sunSize, sunDist, sunSize).setUv(1.0F, 1.0F);
        sunBuilder.addVertex(starMatrix, -sunSize, sunDist, sunSize).setUv(0.0F, 1.0F);
        BufferUploader.drawWithShader(sunBuilder.buildOrThrow());
        RenderSystem.defaultBlendFunc();
        poseStack.popPose();
    }

    private static float[] generateStars() {
        RandomSource rng = RandomSource.create(10842L);
        int count = 450;
        float[] out = new float[count * 4];
        int idx = 0;
        for (int i = 0; i < count; i++) {
            double x = rng.nextFloat() * 2.0F - 1.0F;
            double y = rng.nextFloat() * 2.0F - 1.0F;
            double z = rng.nextFloat() * 2.0F - 1.0F;
            double lenSq = x * x + y * y + z * z;
            if (lenSq >= 1.0 || lenSq < 0.01) {
                i--;
                continue;
            }
            double inv = 95.0 / Math.sqrt(lenSq);
            out[idx++] = (float) (x * inv);
            out[idx++] = (float) (y * inv);
            out[idx++] = (float) (z * inv);
            out[idx++] = 0.14F + rng.nextFloat() * 0.14F;
        }
        return out;
    }
}
