/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.render;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.entities.EvolvedSpiderEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.SpiderRenderer;
import net.minecraft.resources.ResourceLocation;

public class EvolvedSpiderRenderer extends SpiderRenderer<EvolvedSpiderEntity> {
    private static final ResourceLocation TEXTURE = Constants.rl("textures/model/spider.png");

    public EvolvedSpiderRenderer(EntityRendererProvider.Context context) {
        super(context, GCModelLayers.EVOLVED_SPIDER);
    }

    @Override
    public ResourceLocation getTextureLocation(EvolvedSpiderEntity entity) {
        return TEXTURE;
    }
}
