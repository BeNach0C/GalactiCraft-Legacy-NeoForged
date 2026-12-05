/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import micdoodle8.mods.galacticraft.core.client.render.MoonDimensionEffects;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.DimensionSpecialEffects;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

/**
 * Dense sulfuric yellow-amber cloud atmosphere renderer for Venus.
 */
public class VenusDimensionEffects extends DimensionSpecialEffects {
    public VenusDimensionEffects() {
        super(96.0F, true, SkyType.NORMAL, false, false);
    }

    @Override
    public Vec3 getBrightnessDependentFogColor(Vec3 fogColor, float brightness) {
        double b = Math.max(0.25, brightness);
        return new Vec3(0.85 * b, 0.68 * b, 0.28 * b);
    }

    @Override
    public boolean isFoggyAt(int x, int y) {
        return true;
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
        RenderSystem.disableBlend();
        RenderSystem.depthMask(true);
        return true;
    }
}
