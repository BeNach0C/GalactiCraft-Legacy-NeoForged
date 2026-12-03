/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.datagen;

import java.util.concurrent.CompletableFuture;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.GCFluids;
import micdoodle8.mods.galacticraft.core.GCTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.FluidTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

public class GCFluidTagsProvider extends FluidTagsProvider {
    public GCFluidTagsProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> lookupProvider,
            @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, Constants.MOD_ID_CORE, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(GCTags.Fluids.OIL).add(GCFluids.OIL_STILL.get(), GCFluids.OIL_FLOWING.get());
        tag(GCTags.Fluids.FUEL).add(GCFluids.FUEL_STILL.get(), GCFluids.FUEL_FLOWING.get());
        tag(GCTags.Fluids.OXYGEN).add(GCFluids.OXYGEN_GAS.get());
    }
}
