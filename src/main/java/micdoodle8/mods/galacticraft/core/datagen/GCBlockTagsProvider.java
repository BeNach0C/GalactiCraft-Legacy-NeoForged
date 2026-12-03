/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.datagen;

import java.util.concurrent.CompletableFuture;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.GCBlocks;
import micdoodle8.mods.galacticraft.core.GCTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

public class GCBlockTagsProvider extends BlockTagsProvider {
    public GCBlockTagsProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> lookupProvider,
            @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, Constants.MOD_ID_CORE, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                GCBlocks.DECO_BLOCK_0.get(),
                GCBlocks.DECO_BLOCK_1.get(),
                GCBlocks.ORE_COPPER.get(),
                GCBlocks.ORE_TIN.get(),
                GCBlocks.ORE_ALUMINUM.get(),
                GCBlocks.ORE_SILICON.get(),
                GCBlocks.BLOCK_COPPER.get(),
                GCBlocks.BLOCK_TIN.get(),
                GCBlocks.BLOCK_ALUMINUM.get(),
                GCBlocks.BLOCK_METEORIC_IRON.get(),
                GCBlocks.BLOCK_SILICON.get(),
                GCBlocks.TIN_STAIRS_1.get(),
                GCBlocks.TIN_STAIRS_2.get(),
                GCBlocks.TIN_SLAB_1.get(),
                GCBlocks.TIN_SLAB_2.get(),
                GCBlocks.TIN_WALL_1.get(),
                GCBlocks.TIN_WALL_2.get(),
                GCBlocks.SPACE_GLASS_STRONG.get(),
                GCBlocks.SPACE_GLASS_STRONG_TIN.get(),
                GCBlocks.FALLEN_METEOR.get(),
                GCBlocks.ALUMINUM_WIRE.get(),
                GCBlocks.ALUMINUM_WIRE_HEAVY.get(),
                GCBlocks.ALUMINUM_WIRE_SWITCH.get(),
                GCBlocks.ALUMINUM_WIRE_SWITCH_HEAVY.get(),
                GCBlocks.COAL_GENERATOR.get(),
                GCBlocks.COMPRESSOR.get(),
                GCBlocks.ELECTRIC_COMPRESSOR.get(),
                GCBlocks.SOLAR_BASIC.get(),
                GCBlocks.SOLAR_ADVANCED.get(),
                GCBlocks.ENERGY_STORAGE_MODULE.get(),
                GCBlocks.ENERGY_STORAGE_CLUSTER.get(),
                GCBlocks.ELECTRIC_FURNACE.get(),
                GCBlocks.ELECTRIC_ARC_FURNACE.get(),
                GCBlocks.CIRCUIT_FABRICATOR.get(),
                GCBlocks.REFINERY.get(),
                GCBlocks.FUEL_LOADER.get(),
                GCBlocks.OXYGEN_PIPE.get(),
                GCBlocks.OXYGEN_PIPE_PULL.get(),
                GCBlocks.OXYGEN_COLLECTOR.get(),
                GCBlocks.OXYGEN_STORAGE_MODULE.get(),
                GCBlocks.OXYGEN_COMPRESSOR.get(),
                GCBlocks.OXYGEN_DECOMPRESSOR.get(),
                GCBlocks.OXYGEN_DISTRIBUTOR.get(),
                GCBlocks.OXYGEN_SEALER.get(),
                GCBlocks.OXYGEN_DETECTOR.get(),
                GCBlocks.AIR_LOCK_FRAME.get(),
                GCBlocks.AIR_LOCK_CONTROLLER.get(),
                GCBlocks.MOON_STONE.get(),
                GCBlocks.MOON_DUNGEON_BRICK.get(),
                GCBlocks.ORE_COPPER_MOON.get(),
                GCBlocks.ORE_TIN_MOON.get(),
                GCBlocks.ORE_CHEESE_MOON.get(),
                GCBlocks.ORE_SAPPHIRE_MOON.get(),
                GCBlocks.LANDING_PAD.get(),
                GCBlocks.BUGGY_PAD.get(),
                GCBlocks.NASA_WORKBENCH.get(),
                GCBlocks.SPACE_STATION_BASE.get(),
                GCBlocks.SPIN_THRUSTER.get(),
                GCBlocks.TREASURE_CHEST_T1.get());

        tag(BlockTags.MINEABLE_WITH_SHOVEL).add(
                GCBlocks.MOON_TURF.get(),
                GCBlocks.MOON_DIRT.get());

        tag(BlockTags.MINEABLE_WITH_AXE).add(
                GCBlocks.PARACHEST.get());

        tag(BlockTags.NEEDS_STONE_TOOL).add(
                GCBlocks.ORE_COPPER.get(),
                GCBlocks.ORE_TIN.get(),
                GCBlocks.ORE_ALUMINUM.get(),
                GCBlocks.ORE_SILICON.get(),
                GCBlocks.BLOCK_COPPER.get(),
                GCBlocks.BLOCK_TIN.get(),
                GCBlocks.BLOCK_ALUMINUM.get(),
                GCBlocks.BLOCK_SILICON.get(),
                GCBlocks.TIN_STAIRS_1.get(),
                GCBlocks.TIN_STAIRS_2.get(),
                GCBlocks.TIN_SLAB_1.get(),
                GCBlocks.TIN_SLAB_2.get(),
                GCBlocks.TIN_WALL_1.get(),
                GCBlocks.TIN_WALL_2.get(),
                GCBlocks.SPACE_GLASS_STRONG.get(),
                GCBlocks.SPACE_GLASS_STRONG_TIN.get(),
                GCBlocks.COAL_GENERATOR.get(),
                GCBlocks.COMPRESSOR.get(),
                GCBlocks.ELECTRIC_COMPRESSOR.get(),
                GCBlocks.SOLAR_BASIC.get(),
                GCBlocks.SOLAR_ADVANCED.get(),
                GCBlocks.ENERGY_STORAGE_MODULE.get(),
                GCBlocks.ENERGY_STORAGE_CLUSTER.get(),
                GCBlocks.ELECTRIC_FURNACE.get(),
                GCBlocks.ELECTRIC_ARC_FURNACE.get(),
                GCBlocks.CIRCUIT_FABRICATOR.get(),
                GCBlocks.REFINERY.get(),
                GCBlocks.FUEL_LOADER.get(),
                GCBlocks.OXYGEN_COLLECTOR.get(),
                GCBlocks.OXYGEN_STORAGE_MODULE.get(),
                GCBlocks.OXYGEN_COMPRESSOR.get(),
                GCBlocks.OXYGEN_DECOMPRESSOR.get(),
                GCBlocks.OXYGEN_DISTRIBUTOR.get(),
                GCBlocks.OXYGEN_SEALER.get(),
                GCBlocks.OXYGEN_DETECTOR.get(),
                GCBlocks.AIR_LOCK_FRAME.get(),
                GCBlocks.AIR_LOCK_CONTROLLER.get(),
                GCBlocks.ORE_COPPER_MOON.get(),
                GCBlocks.ORE_TIN_MOON.get(),
                GCBlocks.ORE_CHEESE_MOON.get(),
                GCBlocks.ORE_SAPPHIRE_MOON.get(),
                GCBlocks.LANDING_PAD.get(),
                GCBlocks.BUGGY_PAD.get(),
                GCBlocks.NASA_WORKBENCH.get(),
                GCBlocks.SPACE_STATION_BASE.get(),
                GCBlocks.SPIN_THRUSTER.get(),
                GCBlocks.TREASURE_CHEST_T1.get());

        tag(BlockTags.NEEDS_IRON_TOOL).add(GCBlocks.FALLEN_METEOR.get());
        tag(BlockTags.NEEDS_DIAMOND_TOOL).add(GCBlocks.BLOCK_METEORIC_IRON.get());

        tag(BlockTags.STAIRS).add(GCBlocks.TIN_STAIRS_1.get(), GCBlocks.TIN_STAIRS_2.get());
        tag(BlockTags.SLABS).add(GCBlocks.TIN_SLAB_1.get(), GCBlocks.TIN_SLAB_2.get());
        tag(BlockTags.WALLS).add(GCBlocks.TIN_WALL_1.get(), GCBlocks.TIN_WALL_2.get());

        tag(GCTags.Blocks.ORES_COPPER).add(GCBlocks.ORE_COPPER.get(), GCBlocks.ORE_COPPER_MOON.get());
        tag(GCTags.Blocks.ORES_TIN).add(GCBlocks.ORE_TIN.get(), GCBlocks.ORE_TIN_MOON.get());
        tag(GCTags.Blocks.ORES_ALUMINUM).add(GCBlocks.ORE_ALUMINUM.get());
        tag(GCTags.Blocks.ORES_SILICON).add(GCBlocks.ORE_SILICON.get());
        tag(Tags.Blocks.ORES).add(
                GCBlocks.ORE_COPPER.get(),
                GCBlocks.ORE_TIN.get(),
                GCBlocks.ORE_ALUMINUM.get(),
                GCBlocks.ORE_SILICON.get(),
                GCBlocks.ORE_COPPER_MOON.get(),
                GCBlocks.ORE_TIN_MOON.get(),
                GCBlocks.ORE_CHEESE_MOON.get(),
                GCBlocks.ORE_SAPPHIRE_MOON.get());

        tag(GCTags.Blocks.STORAGE_BLOCKS_COPPER).add(GCBlocks.BLOCK_COPPER.get());
        tag(GCTags.Blocks.STORAGE_BLOCKS_TIN).add(GCBlocks.BLOCK_TIN.get());
        tag(GCTags.Blocks.STORAGE_BLOCKS_ALUMINUM).add(GCBlocks.BLOCK_ALUMINUM.get());
        tag(GCTags.Blocks.STORAGE_BLOCKS_METEORIC_IRON).add(GCBlocks.BLOCK_METEORIC_IRON.get());
        tag(GCTags.Blocks.STORAGE_BLOCKS_SILICON).add(GCBlocks.BLOCK_SILICON.get());
        tag(Tags.Blocks.STORAGE_BLOCKS).add(
                GCBlocks.BLOCK_COPPER.get(),
                GCBlocks.BLOCK_TIN.get(),
                GCBlocks.BLOCK_ALUMINUM.get(),
                GCBlocks.BLOCK_METEORIC_IRON.get(),
                GCBlocks.BLOCK_SILICON.get());

        tag(GCTags.Blocks.AIRTIGHT_SEALABLE).add(
                GCBlocks.SPACE_GLASS_CLEAR.get(),
                GCBlocks.SPACE_GLASS_VANILLA.get(),
                GCBlocks.SPACE_GLASS_STRONG.get(),
                GCBlocks.SPACE_GLASS_CLEAR_TIN.get(),
                GCBlocks.SPACE_GLASS_VANILLA_TIN.get(),
                GCBlocks.SPACE_GLASS_STRONG_TIN.get(),
                GCBlocks.AIR_LOCK_FRAME.get(),
                GCBlocks.AIR_LOCK_CONTROLLER.get(),
                GCBlocks.AIR_LOCK_SEAL.get());
    }
}
