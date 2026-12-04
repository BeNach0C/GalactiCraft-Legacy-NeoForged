/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.datagen;

import java.util.concurrent.CompletableFuture;
import micdoodle8.mods.galacticraft.core.Constants;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = Constants.MOD_ID_CORE)
public final class GCDataGenerators {
    private GCDataGenerators() {
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        generator.addProvider(event.includeClient(), new GCBlockStateProvider(packOutput, existingFileHelper));
        generator.addProvider(event.includeClient(), new GCItemModelProvider(packOutput, existingFileHelper));

        GCBlockTagsProvider blockTags = generator.addProvider(
                event.includeServer(), new GCBlockTagsProvider(packOutput, lookupProvider, existingFileHelper));
        generator.addProvider(
                event.includeServer(),
                new GCItemTagsProvider(packOutput, lookupProvider, blockTags.contentsGetter(), existingFileHelper));
        generator.addProvider(
                event.includeServer(), new GCFluidTagsProvider(packOutput, lookupProvider, existingFileHelper));
        generator.addProvider(event.includeServer(), new GCLootTableProvider(packOutput, lookupProvider));
        generator.addProvider(event.includeServer(), new GCRecipeProvider(packOutput, lookupProvider));
        generator.addProvider(event.includeServer(), new GCWorldgenProvider(packOutput, lookupProvider));
        generator.addProvider(
                event.includeServer(), new GCAdvancementProvider(packOutput, lookupProvider, existingFileHelper));
    }
}
