/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus.client;

import com.mojang.blaze3d.vertex.PoseStack;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.client.render.GCModelLayers;
import micdoodle8.mods.galacticraft.planets.venus.entities.SpiderQueenEntity;
import net.minecraft.client.model.SpiderModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class SpiderQueenRenderer extends MobRenderer<SpiderQueenEntity, SpiderModel<SpiderQueenEntity>> {
    private static final ResourceLocation TEXTURE = Constants.rl(Constants.MOD_ID_PLANETS, "textures/model/spider_queen.png");

    public SpiderQueenRenderer(EntityRendererProvider.Context context) {
        super(context, new SpiderModel<>(context.bakeLayer(GCModelLayers.SPIDER_QUEEN)), 1.4F);
    }

    @Override
    protected void scale(SpiderQueenEntity entity, PoseStack poseStack, float partialTick) {
        poseStack.scale(1.8F, 1.8F, 1.8F);
    }

    @Override
    public ResourceLocation getTextureLocation(SpiderQueenEntity entity) {
        return TEXTURE;
    }
}
