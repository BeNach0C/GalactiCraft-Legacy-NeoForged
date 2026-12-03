/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.math.Axis;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.client.render.MoonDimensionEffects;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.DimensionSpecialEffects;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

/**
 * Dusty Martian atmosphere renderer with Sun, stars, and twin moons Phobos/Deimos.
 */
public class MarsDimensionEffects extends DimensionSpecialEffects {
    private static final ResourceLocation MOON_TEXTURE = Constants.rl("textures/gui/celestialbodies/moon.png");

    public MarsDimensionEffects() {
        super(Float.NaN, true, SkyType.NORMAL, false, false);
    }

    @Override
    public Vec3 getBrightnessDependentFogColor(Vec3 fogColor, float brightness) {
        return new Vec3(0.76 * Math.max(0.15, brightness), 0.35 * Math.max(0.12, brightness), 0.24 * Math.max(0.1, brightness));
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
        PoseStack poseStack = new PoseStack();
        poseStack.mulPose(modelViewMatrix);

        float skyAngle = level.getTimeOfDay(partialTick) * 360.0F;
        MoonDimensionEffects.renderStarfieldAndSun(poseStack, skyAngle);

        // Phobos & Deimos moons orbiting Mars
        RenderSystem.enableBlend();
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderTexture(0, MOON_TEXTURE);
        drawMoon(poseStack, skyAngle * 1.4F, 28.0F, 5.0F);
        drawMoon(poseStack, -skyAngle * 0.8F + 110.0F, -22.0F, 3.2F);

        RenderSystem.disableBlend();
        RenderSystem.depthMask(true);
        return true;
    }

    private static void drawMoon(PoseStack poseStack, float angleX, float angleY, float size) {
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(angleY));
        poseStack.mulPose(Axis.XP.rotationDegrees(angleX));
        Matrix4f mat = poseStack.last().pose();
        BufferBuilder builder = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        float dist = 100.0F;
        builder.addVertex(mat, -size, dist, -size).setUv(0.0F, 0.0F);
        builder.addVertex(mat, size, dist, -size).setUv(1.0F, 0.0F);
        builder.addVertex(mat, size, dist, size).setUv(1.0F, 1.0F);
        builder.addVertex(mat, -size, dist, size).setUv(0.0F, 1.0F);
        BufferUploader.drawWithShader(builder.buildOrThrow());
        poseStack.popPose();
    }
}
