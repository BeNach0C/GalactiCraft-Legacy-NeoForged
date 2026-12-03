/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.planets.mars.blocks.CavernousVineBlock;
import micdoodle8.mods.galacticraft.planets.mars.blocks.CryogenicChamberBlock;
import micdoodle8.mods.galacticraft.planets.mars.blocks.LaunchControllerBlock;
import micdoodle8.mods.galacticraft.planets.mars.blocks.MarsDungeonSpawnerBlock;
import micdoodle8.mods.galacticraft.planets.mars.blocks.MarsMachineBlock;
import micdoodle8.mods.galacticraft.planets.mars.blocks.Tier2TreasureChestBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class MarsBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Constants.MOD_ID_PLANETS);
    private static final List<DeferredItem<? extends Item>> TAB_ITEMS = new ArrayList<>();

    public static final DeferredBlock<Block> MARS_SURFACE_ROCK = registerBlock("mars_surface_rock",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_RED)
                    .sound(SoundType.STONE)
                    .strength(1.2F, 4.0F)
                    .requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> MARS_SUBSURFACE_ROCK = registerBlock("mars_subsurface_rock",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .sound(SoundType.STONE)
                    .strength(1.4F, 5.0F)
                    .requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> MARS_STONE = registerBlock("mars_stone",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .sound(SoundType.STONE)
                    .strength(1.8F, 6.0F)
                    .requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> MARS_COBBLESTONE = registerBlock("mars_cobblestone",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .sound(SoundType.STONE)
                    .strength(2.0F, 6.0F)
                    .requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> MARS_DUNGEON_BRICK = registerBlock("mars_dungeon_brick",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .sound(SoundType.STONE)
                    .strength(4.0F, 12.0F)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> ORE_COPPER_MARS = registerBlock("ore_copper_mars",
            () -> new Block(oreProps(MapColor.COLOR_ORANGE)));
    public static final DeferredBlock<Block> ORE_TIN_MARS = registerBlock("ore_tin_mars",
            () -> new Block(oreProps(MapColor.COLOR_LIGHT_GRAY)));
    public static final DeferredBlock<Block> ORE_IRON_MARS = registerBlock("ore_iron_mars",
            () -> new Block(oreProps(MapColor.RAW_IRON)));
    public static final DeferredBlock<Block> ORE_DESH_MARS = registerBlock("ore_desh_mars",
            () -> new Block(oreProps(MapColor.COLOR_GRAY)));

    public static final DeferredBlock<Block> BLOCK_DESH = registerBlock("block_desh",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GRAY)
                    .sound(SoundType.METAL)
                    .strength(5.0F, 10.0F)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> MARS_COBBLESTONE_STAIRS = registerBlock("mars_cobblestone_stairs",
            () -> new StairBlock(MARS_COBBLESTONE.get().defaultBlockState(), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .sound(SoundType.STONE)
                    .strength(2.0F, 6.0F)
                    .requiresCorrectToolForDrops()));
    public static final DeferredBlock<StairBlock> MARS_BRICK_STAIRS = registerBlock("mars_brick_stairs",
            () -> new StairBlock(MARS_DUNGEON_BRICK.get().defaultBlockState(), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .sound(SoundType.STONE)
                    .strength(4.0F, 12.0F)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<CavernousVineBlock> CAVERNOUS_VINE = registerBlock("cavernous_vine",
            () -> new CavernousVineBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .sound(SoundType.VINE)
                    .strength(0.2F)
                    .noCollission()
                    .noOcclusion()));
    public static final DeferredBlock<Block> CREEPER_EGG = registerBlock("creeper_egg",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GREEN)
                    .sound(SoundType.STONE)
                    .strength(1.5F, 4.0F)
                    .noOcclusion()));

    public static final DeferredBlock<Tier2TreasureChestBlock> TREASURE_CHEST_T2 = registerBlock("treasure_chest_t2",
            () -> new Tier2TreasureChestBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.GOLD)
                    .sound(SoundType.METAL)
                    .strength(4.0F, 12.0F)
                    .noOcclusion()
                    .requiresCorrectToolForDrops(),
                    MarsBlockEntities.TREASURE_CHEST_T2));
    public static final DeferredBlock<MarsDungeonSpawnerBlock> MARS_DUNGEON_SPAWNER = registerBlock("mars_dungeon_spawner",
            () -> new MarsDungeonSpawnerBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .sound(SoundType.STONE)
                    .strength(-1.0F, 3600000.0F),
                    MarsBlockEntities.MARS_DUNGEON_SPAWNER));

    // Mars Machines
    public static final DeferredBlock<MarsMachineBlock> TERRAFORMER = registerBlock("terraformer",
            () -> new MarsMachineBlock(machineProps(), MarsMachineBlock.MachineKind.TERRAFORMER, MarsBlockEntities.MARS_MACHINE));
    public static final DeferredBlock<CryogenicChamberBlock> CRYOGENIC_CHAMBER = registerBlock("cryogenic_chamber",
            () -> new CryogenicChamberBlock(machineProps()));
    public static final DeferredBlock<LaunchControllerBlock> LAUNCH_CONTROLLER = registerBlock("launch_controller",
            () -> new LaunchControllerBlock(machineProps(), MarsBlockEntities.LAUNCH_CONTROLLER));
    public static final DeferredBlock<MarsMachineBlock> GAS_LIQUEFIER = registerBlock("gas_liquefier",
            () -> new MarsMachineBlock(machineProps(), MarsMachineBlock.MachineKind.GAS_LIQUEFIER, MarsBlockEntities.MARS_MACHINE));
    public static final DeferredBlock<MarsMachineBlock> METHANE_SYNTHESIZER = registerBlock("methane_synthesizer",
            () -> new MarsMachineBlock(machineProps(), MarsMachineBlock.MachineKind.METHANE_SYNTHESIZER, MarsBlockEntities.MARS_MACHINE));
    public static final DeferredBlock<MarsMachineBlock> WATER_ELECTROLYZER = registerBlock("water_electrolyzer",
            () -> new MarsMachineBlock(machineProps(), MarsMachineBlock.MachineKind.WATER_ELECTROLYZER, MarsBlockEntities.MARS_MACHINE));

    public static final DeferredBlock<LiquidBlock> SLUDGE_BLOCK = BLOCKS.register("sludge",
            () -> new LiquidBlock(MarsFluids.SLUDGE_STILL.get(), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GREEN)
                    .replaceable()
                    .noCollission()
                    .strength(100.0F)
                    .pushReaction(PushReaction.DESTROY)
                    .noLootTable()
                    .liquid()
                    .sound(SoundType.EMPTY)));

    private MarsBlocks() {
    }

    private static BlockBehaviour.Properties oreProps(MapColor color) {
        return BlockBehaviour.Properties.of()
                .mapColor(color)
                .sound(SoundType.STONE)
                .strength(3.0F, 6.0F)
                .requiresCorrectToolForDrops();
    }

    private static BlockBehaviour.Properties machineProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .sound(SoundType.METAL)
                .strength(5.0F, 10.0F)
                .requiresCorrectToolForDrops();
    }

    public static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> supplier) {
        DeferredBlock<T> block = BLOCKS.register(name, supplier);
        DeferredItem<BlockItem> item = MarsItems.ITEMS.registerSimpleBlockItem(name, block);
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
