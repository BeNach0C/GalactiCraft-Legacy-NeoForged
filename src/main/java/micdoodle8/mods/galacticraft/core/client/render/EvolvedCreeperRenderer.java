/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.render;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.entities.EvolvedCreeperEntity;
import net.minecraft.client.model.CreeperModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class EvolvedCreeperRenderer extends MobRenderer<EvolvedCreeperEntity, CreeperModel<EvolvedCreeperEntity>> {
    private static final ResourceLocation TEXTURE = Constants.rl("textures/model/creeper.png");

    public EvolvedCreeperRenderer(EntityRendererProvider.Context context) {
        super(context, new CreeperModel<>(context.bakeLayer(GCModelLayers.EVOLVED_CREEPER)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(EvolvedCreeperEntity entity) {
        return TEXTURE;
    }
}
