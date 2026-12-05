/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.render;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.entities.AlienVillagerEntity;
import net.minecraft.client.model.VillagerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class AlienVillagerRenderer extends MobRenderer<AlienVillagerEntity, VillagerModel<AlienVillagerEntity>> {
    private static final ResourceLocation TEXTURE = Constants.rl("textures/model/villager.png");

    public AlienVillagerRenderer(EntityRendererProvider.Context context) {
        super(context, new VillagerModel<>(context.bakeLayer(ModelLayers.VILLAGER)), 0.5F);
        if (this.model.getHead().hasChild("hat")) {
            this.model.getHead().getChild("hat").visible = false;
        }
    }

    @Override
    public ResourceLocation getTextureLocation(AlienVillagerEntity entity) {
        return TEXTURE;
    }
}
