/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.entities.SkeletonBossEntity;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.SkeletonRenderer;
import net.minecraft.resources.ResourceLocation;

public class SkeletonBossRenderer extends SkeletonRenderer<SkeletonBossEntity> {
    private static final ResourceLocation TEXTURE = Constants.rl("textures/model/skeletonboss.png");

    public SkeletonBossRenderer(EntityRendererProvider.Context context) {
        super(context, GCModelLayers.EVOLVED_SKELETON, ModelLayers.SKELETON_INNER_ARMOR, ModelLayers.SKELETON_OUTER_ARMOR);
        this.shadowRadius = 1.0F;
    }

    @Override
    protected void scale(SkeletonBossEntity entity, PoseStack poseStack, float partialTick) {
        poseStack.scale(2.0F, 2.0F, 2.0F);
    }

    @Override
    public ResourceLocation getTextureLocation(SkeletonBossEntity entity) {
        return TEXTURE;
    }
}
