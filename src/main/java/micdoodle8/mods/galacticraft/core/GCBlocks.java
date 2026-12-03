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
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.TorchBlock;
import net.minecraft.world.level.block.TransparentBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.WallTorchBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class GCBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Constants.MOD_ID_CORE);
    private static final List<DeferredItem<? extends Item>> TAB_ITEMS = new ArrayList<>();

    // BlockBasic flattened variants (Legacy meta 3..13)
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

    public static final DeferredBlock<Block> ORE_TIN = registerBlock("ore_tin_gc",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .sound(SoundType.STONE)
                    .strength(5.0F, 15.0F)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> ORE_ALUMINUM = registerBlock("ore_aluminum_gc",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .sound(SoundType.STONE)
                    .strength(6.0F, 15.0F)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> ORE_SILICON = registerBlock("ore_silicon",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .sound(SoundType.STONE)
                    .strength(3.0F, 15.0F)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> BLOCK_COPPER = registerBlock("block_copper_gc",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .sound(SoundType.METAL)
                    .strength(5.0F, 6.0F)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> BLOCK_TIN = registerBlock("block_tin_gc",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .sound(SoundType.METAL)
                    .strength(5.0F, 6.0F)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> BLOCK_ALUMINUM = registerBlock("block_aluminum_gc",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .sound(SoundType.METAL)
                    .strength(5.0F, 6.0F)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> BLOCK_METEORIC_IRON = registerBlock("block_meteoric_iron_gc",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .sound(SoundType.METAL)
                    .strength(5.0F, 8.0F)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> BLOCK_SILICON = registerBlock("block_silicon_gc",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .sound(SoundType.METAL)
                    .strength(5.0F, 6.0F)
                    .requiresCorrectToolForDrops()));

    // Tin decorative stairs, slabs, walls
    public static final DeferredBlock<StairBlock> TIN_STAIRS_1 = registerBlock("tin_stairs_1",
            () -> new StairBlock(DECO_BLOCK_0.get().defaultBlockState(), metalDecoProps()));

    public static final DeferredBlock<StairBlock> TIN_STAIRS_2 = registerBlock("tin_stairs_2",
            () -> new StairBlock(DECO_BLOCK_1.get().defaultBlockState(), metalDecoProps()));

    public static final DeferredBlock<SlabBlock> TIN_SLAB_1 = registerBlock("tin_slab_1",
            () -> new SlabBlock(metalDecoProps()));

    public static final DeferredBlock<SlabBlock> TIN_SLAB_2 = registerBlock("tin_slab_2",
            () -> new SlabBlock(metalDecoProps()));

    public static final DeferredBlock<WallBlock> TIN_WALL_1 = registerBlock("tin_wall_1",
            () -> new WallBlock(metalDecoProps()));

    public static final DeferredBlock<WallBlock> TIN_WALL_2 = registerBlock("tin_wall_2",
            () -> new WallBlock(metalDecoProps()));

    // Vacuum / Space glass
    public static final DeferredBlock<TransparentBlock> SPACE_GLASS_CLEAR = registerBlock("space_glass_clear",
            () -> new TransparentBlock(glassProps(0.3F, 1.5F, false)));

    public static final DeferredBlock<TransparentBlock> SPACE_GLASS_VANILLA = registerBlock("space_glass_vanilla",
            () -> new TransparentBlock(glassProps(0.3F, 1.5F, false)));

    public static final DeferredBlock<TransparentBlock> SPACE_GLASS_STRONG = registerBlock("space_glass_strong",
            () -> new TransparentBlock(glassProps(4.0F, 15.0F, true)));

    public static final DeferredBlock<TransparentBlock> SPACE_GLASS_CLEAR_TIN = registerBlock("space_glass_clear_tin",
            () -> new TransparentBlock(glassProps(0.3F, 1.5F, false)));

    public static final DeferredBlock<TransparentBlock> SPACE_GLASS_VANILLA_TIN = registerBlock("space_glass_vanilla_tin",
            () -> new TransparentBlock(glassProps(0.3F, 1.5F, false)));

    public static final DeferredBlock<TransparentBlock> SPACE_GLASS_STRONG_TIN = registerBlock("space_glass_strong_tin",
            () -> new TransparentBlock(glassProps(4.0F, 15.0F, true)));

    // Glowstone torch (standing + wall + item)
    public static final DeferredBlock<TorchBlock> GLOWSTONE_TORCH = BLOCKS.register("glowstone_torch",
            () -> new TorchBlock(ParticleTypes.FLAME, BlockBehaviour.Properties.of()
                    .noCollission()
                    .instabreak()
                    .lightLevel(state -> 14)
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<WallTorchBlock> GLOWSTONE_WALL_TORCH = BLOCKS.register("glowstone_wall_torch",
            () -> new WallTorchBlock(ParticleTypes.FLAME, BlockBehaviour.Properties.of()
                    .noCollission()
                    .instabreak()
                    .lightLevel(state -> 14)
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.DESTROY)
                    .lootFrom(GLOWSTONE_TORCH)));

    public static final DeferredItem<StandingAndWallBlockItem> GLOWSTONE_TORCH_ITEM = registerTabBlockItem("glowstone_torch",
            () -> new StandingAndWallBlockItem(
                    GLOWSTONE_TORCH.get(),
                    GLOWSTONE_WALL_TORCH.get(),
                    new Item.Properties(),
                    Direction.DOWN));

    // Misc solid material blocks
    public static final DeferredBlock<Block> CHEESE_BLOCK = registerBlock("cheese_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_YELLOW)
                    .sound(SoundType.WOOL)
                    .strength(0.5F)));

    public static final DeferredBlock<Block> FALLEN_METEOR = registerBlock("fallen_meteor",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .sound(SoundType.STONE)
                    .strength(3.0F, 10.0F)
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

    private static BlockBehaviour.Properties metalDecoProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .sound(SoundType.METAL)
                .strength(2.0F, 6.0F)
                .requiresCorrectToolForDrops();
    }

    private static BlockBehaviour.Properties glassProps(float hardness, float resistance, boolean requiresTool) {
        BlockBehaviour.Properties props = BlockBehaviour.Properties.of()
                .sound(SoundType.GLASS)
                .strength(hardness, resistance)
                .noOcclusion();
        return requiresTool ? props.requiresCorrectToolForDrops() : props;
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

    private static <T extends Item> DeferredItem<T> registerTabBlockItem(String name, Supplier<T> itemSupplier) {
        DeferredItem<T> item = GCItems.ITEMS.register(name, itemSupplier);
        TAB_ITEMS.add(item);
        return item;
    }

    public static List<DeferredItem<? extends Item>> getTabItems() {
        return Collections.unmodifiableList(TAB_ITEMS);
    }

    public static void register(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
    }
}
