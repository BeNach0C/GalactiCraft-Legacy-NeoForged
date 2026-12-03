/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids.client;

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
 * Pitch-black deep space skybox with stars and distant Sun for the Asteroid belt.
 */
public class AsteroidsDimensionEffects extends DimensionSpecialEffects {
    public AsteroidsDimensionEffects() {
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
        PoseStack poseStack = new PoseStack();
        poseStack.mulPose(modelViewMatrix);
        float skyAngle = level.getTimeOfDay(partialTick) * 360.0F;
        MoonDimensionEffects.renderStarfieldAndSun(poseStack, skyAngle);
        RenderSystem.depthMask(true);
        return true;
    }
}
