/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.datagen;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.GCItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredItem;

public class GCItemModelProvider extends ItemModelProvider {
    public GCItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Constants.MOD_ID_CORE, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        generatedItem(GCItems.RAW_SILICON, "basic_item.raw_silicon");
        generatedItem(GCItems.INGOT_COPPER, "basic_item.ingot_copper");
        generatedItem(GCItems.BUCKET_OIL, "bucket_oil");
        generatedItem(GCItems.BUCKET_FUEL, "bucket_fuel");
    }

    protected void generatedItem(DeferredItem<? extends Item> item, String textureName) {
        singleTexture(
                item.getId().getPath(),
                mcLoc("item/generated"),
                "layer0",
                Constants.rl("item/" + textureName));
    }
}
