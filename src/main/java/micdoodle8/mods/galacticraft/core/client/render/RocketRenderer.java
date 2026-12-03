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
import micdoodle8.mods.galacticraft.core.entities.Tier1RocketEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class RocketRenderer extends EntityRenderer<Tier1RocketEntity> {
    private static final ResourceLocation TEXTURE = Constants.rl("textures/model/rocket_t1.png");
    private static final ResourceLocation MODEL = Constants.rl("models/rocket_t1.obj");

    public RocketRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.shadowRadius = 0.85F;
    }

    @Override
    public void render(
            Tier1RocketEntity entity,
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
    public ResourceLocation getTextureLocation(Tier1RocketEntity entity) {
        return TEXTURE;
    }
}
