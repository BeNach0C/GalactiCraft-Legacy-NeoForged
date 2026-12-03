/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.render;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.math.Axis;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.client.ClientOrbitState;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.DimensionSpecialEffects;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

/**
 * Overworld Orbit sky renderer: black starfield, Sun, and large Earth below rotating with station spin.
 */
public class OrbitDimensionEffects extends DimensionSpecialEffects {
    private static final ResourceLocation EARTH_TEXTURE = Constants.rl("textures/gui/celestialbodies/earth.png");

    public OrbitDimensionEffects() {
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

        float spinDeg = ClientOrbitState.spinAngle
                + ClientOrbitState.angularVelocity * partialTick * Mth.RAD_TO_DEG;
        float skyAngle = level.getTimeOfDay(partialTick) * 360.0F;

        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(-spinDeg));
        MoonDimensionEffects.renderStarfieldAndSun(poseStack, skyAngle);
        poseStack.popPose();

        // Large Earth below the station horizon rotating cleanly with the station spin
        RenderSystem.enableBlend();
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(-spinDeg));
        poseStack.mulPose(Axis.XP.rotationDegrees(165.0F));
        Matrix4f earthMatrix = poseStack.last().pose();
        RenderSystem.setShaderTexture(0, EARTH_TEXTURE);
        BufferBuilder earthBuilder = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        float earthDist = 90.0F;
        float earthSize = 44.0F;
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
}
