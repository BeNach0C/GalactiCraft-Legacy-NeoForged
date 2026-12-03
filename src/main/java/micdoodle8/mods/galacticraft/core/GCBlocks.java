/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class GCBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Constants.MOD_ID_CORE);
    private static final List<DeferredItem<BlockItem>> TAB_ITEMS = new ArrayList<>();

    // Flattened BlockBasic entries (seeded Golden References; remaining variants added in Ticket 1B)
    public static final DeferredBlock<Block> DECO_BLOCK_0 = registerBlock("deco_block_0",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .sound(SoundType.METAL)
                    .strength(1.0F, 2.0F)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> DECO_BLOCK_1 = registerBlock("deco_block_1",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .sound(SoundType.METAL)
                    .strength(1.0F, 2.0F)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> ORE_COPPER = registerBlock("ore_copper_gc",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .sound(SoundType.STONE)
                    .strength(5.0F, 15.0F)
                    .requiresCorrectToolForDrops()));

    // Fluid blocks (no BlockItem)
    public static final DeferredBlock<LiquidBlock> CRUDE_OIL = BLOCKS.register("oil",
            () -> new LiquidBlock(GCFluids.OIL_STILL.get(), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .replaceable()
                    .noCollission()
                    .strength(100.0F)
                    .pushReaction(PushReaction.DESTROY)
                    .noLootTable()
                    .liquid()
                    .sound(SoundType.EMPTY)));

    public static final DeferredBlock<LiquidBlock> FUEL = BLOCKS.register("fuel",
            () -> new LiquidBlock(GCFluids.FUEL_STILL.get(), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_YELLOW)
                    .replaceable()
                    .noCollission()
                    .strength(100.0F)
                    .pushReaction(PushReaction.DESTROY)
                    .noLootTable()
                    .liquid()
                    .sound(SoundType.EMPTY)));

    private GCBlocks() {
    }

    public static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> blockSupplier) {
        DeferredBlock<T> block = BLOCKS.register(name, blockSupplier);
        DeferredItem<BlockItem> item = GCItems.ITEMS.registerSimpleBlockItem(name, block);
        TAB_ITEMS.add(item);
        return block;
    }

    public static <T extends Block> DeferredBlock<T> registerBlockNoTab(String name, Supplier<T> blockSupplier) {
        DeferredBlock<T> block = BLOCKS.register(name, blockSupplier);
        GCItems.ITEMS.registerSimpleBlockItem(name, block);
        return block;
    }

    public static List<DeferredItem<BlockItem>> getTabItems() {
        return Collections.unmodifiableList(TAB_ITEMS);
    }

    public static void register(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
    }
}
