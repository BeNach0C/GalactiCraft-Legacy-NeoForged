/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.datagen;

import java.util.Set;
import java.util.stream.Collectors;
import micdoodle8.mods.galacticraft.core.GCBlocks;
import micdoodle8.mods.galacticraft.core.GCItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.neoforged.neoforge.registries.DeferredHolder;

public class GCBlockLootSubProvider extends BlockLootSubProvider {
    public GCBlockLootSubProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        dropSelf(GCBlocks.DECO_BLOCK_0.get());
        dropSelf(GCBlocks.DECO_BLOCK_1.get());

        dropSelf(GCBlocks.ORE_COPPER.get());
        dropSelf(GCBlocks.ORE_TIN.get());
        dropSelf(GCBlocks.ORE_ALUMINUM.get());
        add(GCBlocks.ORE_SILICON.get(), block -> createOreDrop(block, GCItems.RAW_SILICON.get()));

        dropSelf(GCBlocks.BLOCK_COPPER.get());
        dropSelf(GCBlocks.BLOCK_TIN.get());
        dropSelf(GCBlocks.BLOCK_ALUMINUM.get());
        dropSelf(GCBlocks.BLOCK_METEORIC_IRON.get());
        dropSelf(GCBlocks.BLOCK_SILICON.get());

        dropSelf(GCBlocks.TIN_STAIRS_1.get());
        dropSelf(GCBlocks.TIN_STAIRS_2.get());
        add(GCBlocks.TIN_SLAB_1.get(), this::createSlabItemTable);
        add(GCBlocks.TIN_SLAB_2.get(), this::createSlabItemTable);
        dropSelf(GCBlocks.TIN_WALL_1.get());
        dropSelf(GCBlocks.TIN_WALL_2.get());

        dropSelf(GCBlocks.SPACE_GLASS_CLEAR.get());
        dropSelf(GCBlocks.SPACE_GLASS_VANILLA.get());
        dropSelf(GCBlocks.SPACE_GLASS_STRONG.get());
        dropSelf(GCBlocks.SPACE_GLASS_CLEAR_TIN.get());
        dropSelf(GCBlocks.SPACE_GLASS_VANILLA_TIN.get());
        dropSelf(GCBlocks.SPACE_GLASS_STRONG_TIN.get());

        dropSelf(GCBlocks.GLOWSTONE_TORCH.get());
        dropSelf(GCBlocks.CHEESE_BLOCK.get());
        add(GCBlocks.FALLEN_METEOR.get(), block -> createOreDrop(block, GCItems.METEORIC_IRON_RAW.get()));

        dropSelf(GCBlocks.ALUMINUM_WIRE.get());
        dropSelf(GCBlocks.ALUMINUM_WIRE_HEAVY.get());
        dropSelf(GCBlocks.ALUMINUM_WIRE_SWITCH.get());
        dropSelf(GCBlocks.ALUMINUM_WIRE_SWITCH_HEAVY.get());
        dropSelf(GCBlocks.COAL_GENERATOR.get());
        dropSelf(GCBlocks.COMPRESSOR.get());
        dropSelf(GCBlocks.ELECTRIC_COMPRESSOR.get());
        dropSelf(GCBlocks.SOLAR_BASIC.get());
        dropSelf(GCBlocks.SOLAR_ADVANCED.get());
        dropSelf(GCBlocks.ENERGY_STORAGE_MODULE.get());
        dropSelf(GCBlocks.ENERGY_STORAGE_CLUSTER.get());
        dropSelf(GCBlocks.ELECTRIC_FURNACE.get());
        dropSelf(GCBlocks.ELECTRIC_ARC_FURNACE.get());
        dropSelf(GCBlocks.CIRCUIT_FABRICATOR.get());
        dropSelf(GCBlocks.REFINERY.get());
        dropSelf(GCBlocks.FUEL_LOADER.get());

        dropSelf(GCBlocks.OXYGEN_PIPE.get());
        dropSelf(GCBlocks.OXYGEN_PIPE_PULL.get());
        dropSelf(GCBlocks.OXYGEN_COLLECTOR.get());
        dropSelf(GCBlocks.OXYGEN_STORAGE_MODULE.get());
        dropSelf(GCBlocks.OXYGEN_COMPRESSOR.get());
        dropSelf(GCBlocks.OXYGEN_DECOMPRESSOR.get());
        dropSelf(GCBlocks.OXYGEN_DISTRIBUTOR.get());
        dropSelf(GCBlocks.OXYGEN_SEALER.get());
        dropSelf(GCBlocks.OXYGEN_DETECTOR.get());
        dropSelf(GCBlocks.AIR_LOCK_FRAME.get());
        dropSelf(GCBlocks.AIR_LOCK_CONTROLLER.get());

        // Phase 4 Moon Terrain, Ores, Parachest, Pads & NASA Workbench
        dropSelf(GCBlocks.MOON_TURF.get());
        dropSelf(GCBlocks.MOON_DIRT.get());
        dropSelf(GCBlocks.MOON_STONE.get());
        dropSelf(GCBlocks.MOON_DUNGEON_BRICK.get());
        dropSelf(GCBlocks.ORE_COPPER_MOON.get());
        dropSelf(GCBlocks.ORE_TIN_MOON.get());
        add(GCBlocks.ORE_CHEESE_MOON.get(), block -> createOreDrop(block, GCItems.CHEESE_CURD.get()));
        dropSelf(GCBlocks.ORE_SAPPHIRE_MOON.get());
        dropSelf(GCBlocks.PARACHEST.get());
        dropSelf(GCBlocks.LANDING_PAD.get());
        dropSelf(GCBlocks.BUGGY_PAD.get());
        dropSelf(GCBlocks.NASA_WORKBENCH.get());

        // Phase 5 Space Station Blocks
        dropSelf(GCBlocks.SPACE_STATION_BASE.get());
        dropSelf(GCBlocks.SPIN_THRUSTER.get());

        // Phase 6 Moon Dungeon Blocks
        dropSelf(GCBlocks.TREASURE_CHEST_T1.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return GCBlocks.BLOCKS.getEntries().stream()
                .map(DeferredHolder::get)
                .filter(block -> !(block instanceof LiquidBlock)
                        && block != GCBlocks.GLOWSTONE_WALL_TORCH.get()
                        && block != GCBlocks.AIR_LOCK_SEAL.get()
                        && block != GCBlocks.DUNGEON_SPAWNER.get())
                .collect(Collectors.toList());
    }
}
