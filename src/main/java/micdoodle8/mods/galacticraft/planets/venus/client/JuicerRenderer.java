/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus.client;

import com.mojang.blaze3d.vertex.PoseStack;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.planets.venus.entities.JuicerEntity;
import net.minecraft.client.model.SpiderModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class JuicerRenderer extends MobRenderer<JuicerEntity, SpiderModel<JuicerEntity>> {
    private static final ResourceLocation TEXTURE = Constants.rl(Constants.MOD_ID_PLANETS, "textures/model/juicer.png");

    public JuicerRenderer(EntityRendererProvider.Context context) {
        super(context, new SpiderModel<>(context.bakeLayer(ModelLayers.CAVE_SPIDER)), 0.5F);
    }

    @Override
    protected void scale(JuicerEntity entity, PoseStack poseStack, float partialTick) {
        poseStack.scale(0.65F, 0.65F, 0.65F);
    }

    @Override
    public ResourceLocation getTextureLocation(JuicerEntity entity) {
        return TEXTURE;
    }
}
