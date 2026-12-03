/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.planets.asteroids.blocks.BeamReceiverBlock;
import micdoodle8.mods.galacticraft.planets.asteroids.blocks.BeamReflectorBlock;
import micdoodle8.mods.galacticraft.planets.asteroids.blocks.MinerBaseBlock;
import micdoodle8.mods.galacticraft.planets.asteroids.blocks.ShortRangeTelepadBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class AsteroidsBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Constants.MOD_ID_PLANETS);
    private static final List<DeferredItem<? extends Item>> TAB_ITEMS = new ArrayList<>();

    public static final DeferredBlock<Block> ASTEROID_ROCK_0 = registerBlock("asteroid_rock_0",
            () -> new Block(stoneProps(MapColor.COLOR_GRAY, 1.8F, 6.0F)));
    public static final DeferredBlock<Block> ASTEROID_ROCK_1 = registerBlock("asteroid_rock_1",
            () -> new Block(stoneProps(MapColor.STONE, 2.0F, 6.0F)));
    public static final DeferredBlock<Block> ASTEROID_ROCK_2 = registerBlock("asteroid_rock_2",
            () -> new Block(stoneProps(MapColor.DEEPSLATE, 2.5F, 8.0F)));

    public static final DeferredBlock<Block> ORE_ALUMINUM_ASTEROIDS = registerBlock("ore_aluminum_asteroids",
            () -> new Block(stoneProps(MapColor.COLOR_LIGHT_GRAY, 3.0F, 6.0F)));
    public static final DeferredBlock<Block> ORE_ILMENITE = registerBlock("ore_ilmenite",
            () -> new Block(stoneProps(MapColor.COLOR_BLACK, 4.0F, 8.0F)));
    public static final DeferredBlock<Block> ORE_IRON_ASTEROIDS = registerBlock("ore_iron_asteroids",
            () -> new Block(stoneProps(MapColor.RAW_IRON, 3.0F, 6.0F)));

    public static final DeferredBlock<Block> BLOCK_TITANIUM = registerBlock("block_titanium",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .sound(SoundType.METAL)
                    .strength(6.0F, 12.0F)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> DENSE_ICE = registerBlock("dense_ice",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.ICE)
                    .sound(SoundType.GLASS)
                    .strength(2.5F, 4.0F)
                    .friction(0.98F)));

    public static final DeferredBlock<Block> WALKWAY = registerBlock("walkway",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .sound(SoundType.METAL)
                    .strength(2.0F, 6.0F)
                    .requiresCorrectToolForDrops()
                    .noOcclusion()));

    public static final DeferredBlock<BeamReflectorBlock> BEAM_REFLECTOR = registerBlock("beam_reflector",
            () -> new BeamReflectorBlock(machineProps(), AsteroidsBlockEntities.BEAM_REFLECTOR));
    public static final DeferredBlock<BeamReceiverBlock> BEAM_RECEIVER = registerBlock("beam_receiver",
            () -> new BeamReceiverBlock(machineProps(), AsteroidsBlockEntities.BEAM_RECEIVER));
    public static final DeferredBlock<ShortRangeTelepadBlock> SHORT_RANGE_TELEPAD = registerBlock("short_range_telepad",
            () -> new ShortRangeTelepadBlock(machineProps(), AsteroidsBlockEntities.SHORT_RANGE_TELEPAD));
    public static final DeferredBlock<MinerBaseBlock> MINER_BASE = registerBlock("miner_base",
            () -> new MinerBaseBlock(machineProps(), AsteroidsBlockEntities.MINER_BASE));

    private AsteroidsBlocks() {
    }

    private static BlockBehaviour.Properties stoneProps(MapColor color, float hardness, float resistance) {
        return BlockBehaviour.Properties.of()
                .mapColor(color)
                .sound(SoundType.STONE)
                .strength(hardness, resistance)
                .requiresCorrectToolForDrops();
    }

    private static BlockBehaviour.Properties machineProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .sound(SoundType.METAL)
                .strength(3.5F, 8.0F)
                .requiresCorrectToolForDrops()
                .noOcclusion();
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> blockSupplier) {
        DeferredBlock<T> block = BLOCKS.register(name, blockSupplier);
        DeferredItem<BlockItem> item = AsteroidsItems.ITEMS.registerSimpleBlockItem(block);
        TAB_ITEMS.add(item);
        return block;
    }

    public static List<DeferredItem<? extends Item>> getTabItems() {
        return Collections.unmodifiableList(TAB_ITEMS);
    }

    public static void register(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
    }
}
