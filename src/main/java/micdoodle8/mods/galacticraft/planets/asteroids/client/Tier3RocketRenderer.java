/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.client.render.ObjMeshLoader;
import micdoodle8.mods.galacticraft.core.entities.Tier1RocketEntity;
import micdoodle8.mods.galacticraft.planets.asteroids.entities.Tier3RocketEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class Tier3RocketRenderer extends EntityRenderer<Tier3RocketEntity> {
    private static final ResourceLocation TEXTURE = Constants.rl(Constants.MOD_ID_PLANETS, "textures/block/tier3rocket.png");
    private static final ResourceLocation MODEL = Constants.rl(Constants.MOD_ID_PLANETS, "models/tier3rocket.obj");

    public Tier3RocketRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.shadowRadius = 0.9F;
    }

    @Override
    public void render(
            Tier3RocketEntity entity,
            float entityYaw,
            float partialTick,
            PoseStack poseStack,
            MultiBufferSource bufferSource,
            int packedLight) {
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - entityYaw));
        if (entity.getLaunchPhase() == Tier1RocketEntity.PHASE_IGNITED) {
            float shake = (float) Math.sin((entity.tickCount + partialTick) * 1.8F) * 1.5F;
            poseStack.mulPose(Axis.XP.rotationDegrees(shake));
            poseStack.mulPose(Axis.ZP.rotationDegrees(shake * 0.7F));
        }
        poseStack.scale(0.55F, 0.55F, 0.55F);

        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        ObjMeshLoader.render(MODEL, poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(Tier3RocketEntity entity) {
        return TEXTURE;
    }
}
