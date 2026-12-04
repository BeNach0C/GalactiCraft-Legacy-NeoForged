/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.render;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.entities.EvolvedSkeletonEntity;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.SkeletonRenderer;
import net.minecraft.resources.ResourceLocation;

public class EvolvedSkeletonRenderer extends SkeletonRenderer<EvolvedSkeletonEntity> {
    private static final ResourceLocation TEXTURE = Constants.rl("textures/model/skeleton.png");

    public EvolvedSkeletonRenderer(EntityRendererProvider.Context context) {
        super(context, GCModelLayers.EVOLVED_SKELETON, ModelLayers.SKELETON_INNER_ARMOR, ModelLayers.SKELETON_OUTER_ARMOR);
    }

    @Override
    public ResourceLocation getTextureLocation(EvolvedSkeletonEntity entity) {
        return TEXTURE;
    }
}
