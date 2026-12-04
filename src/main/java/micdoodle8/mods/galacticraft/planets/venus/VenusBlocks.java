/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.planets.venus.blocks.CrashedProbeBlock;
import micdoodle8.mods.galacticraft.planets.venus.blocks.GeothermalGeneratorBlock;
import micdoodle8.mods.galacticraft.planets.venus.blocks.LaserTurretBlock;
import micdoodle8.mods.galacticraft.planets.venus.blocks.ScorchedRockBlock;
import micdoodle8.mods.galacticraft.planets.venus.blocks.SolarArrayControllerBlock;
import micdoodle8.mods.galacticraft.planets.venus.blocks.SolarArrayModuleBlock;
import micdoodle8.mods.galacticraft.planets.venus.blocks.SpoutBlock;
import micdoodle8.mods.galacticraft.planets.venus.blocks.Tier3TreasureChestBlock;
import micdoodle8.mods.galacticraft.planets.venus.blocks.VenusDungeonSpawnerBlock;
import micdoodle8.mods.galacticraft.planets.venus.blocks.WebTorchBlock;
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

public final class VenusBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Constants.MOD_ID_PLANETS);
    private static final List<DeferredItem<? extends Item>> TAB_ITEMS = new ArrayList<>();

    // Venus Terrain, Volcanic Rock, Dungeon Bricks & Ores (Legacy BlockBasicVenus 0..13)
    public static final DeferredBlock<Block> VENUS_ROCK_0 = registerBlock("venus_rock_0",
            () -> new Block(stoneProps(MapColor.TERRACOTTA_YELLOW, 1.5F, 5.0F)));
    public static final DeferredBlock<Block> VENUS_ROCK_1 = registerBlock("venus_rock_1",
            () -> new Block(stoneProps(MapColor.TERRACOTTA_ORANGE, 1.8F, 5.5F)));
    public static final DeferredBlock<Block> VENUS_ROCK_2 = registerBlock("venus_rock_2",
            () -> new Block(stoneProps(MapColor.COLOR_BROWN, 2.2F, 6.0F)));
    public static final DeferredBlock<Block> VENUS_ROCK_3 = registerBlock("venus_rock_3",
            () -> new Block(stoneProps(MapColor.COLOR_BLACK, 2.5F, 6.5F)));
    public static final DeferredBlock<ScorchedRockBlock> VENUS_ROCK_SCORCHED = registerBlock("venus_rock_scorched",
            () -> new ScorchedRockBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .sound(SoundType.STONE)
                    .strength(2.0F, 6.0F)
                    .lightLevel(s -> 5)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> DUNGEON_BRICK_VENUS_1 = registerBlock("dungeon_brick_venus_1",
            () -> new Block(stoneProps(MapColor.COLOR_BLACK, 4.5F, 14.0F)));
    public static final DeferredBlock<Block> DUNGEON_BRICK_VENUS_2 = registerBlock("dungeon_brick_venus_2",
            () -> new Block(stoneProps(MapColor.COLOR_GRAY, 4.5F, 14.0F)));

    public static final DeferredBlock<Block> ORE_ALUMINUM_VENUS = registerBlock("ore_aluminum_venus",
            () -> new Block(oreProps(MapColor.COLOR_LIGHT_GRAY)));
    public static final DeferredBlock<Block> ORE_COPPER_VENUS = registerBlock("ore_copper_venus",
            () -> new Block(oreProps(MapColor.COLOR_ORANGE)));
    public static final DeferredBlock<Block> ORE_GALENA = registerBlock("ore_galena",
            () -> new Block(oreProps(MapColor.COLOR_PURPLE)));
    public static final DeferredBlock<Block> ORE_QUARTZ_VENUS = registerBlock("ore_quartz_venus",
            () -> new Block(oreProps(MapColor.QUARTZ)));
    public static final DeferredBlock<Block> ORE_SILICON_VENUS = registerBlock("ore_silicon_venus",
            () -> new Block(oreProps(MapColor.COLOR_CYAN)));
    public static final DeferredBlock<Block> ORE_TIN_VENUS = registerBlock("ore_tin_venus",
            () -> new Block(oreProps(MapColor.COLOR_LIGHT_GRAY)));
    public static final DeferredBlock<Block> ORE_SOLAR = registerBlock("ore_solar",
            () -> new Block(oreProps(MapColor.GOLD).lightLevel(s -> 4)));
    public static final DeferredBlock<Block> BLOCK_LEAD = registerBlock("block_lead",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GRAY)
                    .sound(SoundType.METAL)
                    .strength(5.0F, 10.0F)
                    .requiresCorrectToolForDrops()));

    // Special Blocks, Generators & Dungeon Devices
    public static final DeferredBlock<SpoutBlock> SPOUT = registerBlock("spout",
            () -> new SpoutBlock(stoneProps(MapColor.COLOR_YELLOW, 2.5F, 6.0F), VenusBlockEntities.SPOUT));
    public static final DeferredBlock<WebTorchBlock> WEB_TORCH = registerBlock("web_torch",
            () -> new WebTorchBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOL)
                    .sound(SoundType.WOOD)
                    .strength(0.2F)
                    .noCollission()
                    .noOcclusion()
                    .lightLevel(s -> 14)));
    public static final DeferredBlock<CrashedProbeBlock> CRASHED_PROBE = registerBlock("crashed_probe",
            () -> new CrashedProbeBlock(machineProps(), VenusBlockEntities.CRASHED_PROBE));
    public static final DeferredBlock<GeothermalGeneratorBlock> GEOTHERMAL_GENERATOR = registerBlock("geothermal_generator",
            () -> new GeothermalGeneratorBlock(machineProps(), VenusBlockEntities.GEOTHERMAL_GENERATOR));
    public static final DeferredBlock<SolarArrayModuleBlock> SOLAR_ARRAY_MODULE = registerBlock("solar_array_module",
            () -> new SolarArrayModuleBlock(machineProps()));
    public static final DeferredBlock<SolarArrayControllerBlock> SOLAR_ARRAY_CONTROLLER = registerBlock("solar_array_controller",
            () -> new SolarArrayControllerBlock(machineProps(), VenusBlockEntities.SOLAR_ARRAY_CONTROLLER));
    public static final DeferredBlock<LaserTurretBlock> LASER_TURRET = registerBlock("laser_turret",
            () -> new LaserTurretBlock(machineProps(), VenusBlockEntities.LASER_TURRET));
    public static final DeferredBlock<Tier3TreasureChestBlock> TREASURE_CHEST_T3 = registerBlock("treasure_chest_t3",
            () -> new Tier3TreasureChestBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.GOLD)
                    .sound(SoundType.METAL)
                    .strength(4.5F, 14.0F)
                    .noOcclusion()
                    .requiresCorrectToolForDrops(),
                    VenusBlockEntities.TREASURE_CHEST_T3));
    public static final DeferredBlock<VenusDungeonSpawnerBlock> VENUS_DUNGEON_SPAWNER = registerBlock("venus_dungeon_spawner",
            () -> new VenusDungeonSpawnerBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .sound(SoundType.STONE)
                    .strength(-1.0F, 3600000.0F),
                    VenusBlockEntities.VENUS_DUNGEON_SPAWNER));

    public static final DeferredBlock<LiquidBlock> SULPHURIC_ACID_BLOCK = BLOCKS.register("sulphuric_acid",
            () -> new LiquidBlock(VenusFluids.SULPHURIC_ACID_STILL.get(), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_YELLOW)
                    .replaceable()
                    .noCollission()
                    .strength(100.0F)
                    .pushReaction(PushReaction.DESTROY)
                    .noLootTable()
                    .liquid()
                    .sound(SoundType.EMPTY)));

    private VenusBlocks() {
    }

    private static BlockBehaviour.Properties stoneProps(MapColor color, float hardness, float resistance) {
        return BlockBehaviour.Properties.of()
                .mapColor(color)
                .sound(SoundType.STONE)
                .strength(hardness, resistance)
                .requiresCorrectToolForDrops();
    }

    private static BlockBehaviour.Properties oreProps(MapColor color) {
        return stoneProps(color, 3.0F, 6.0F);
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
        DeferredItem<BlockItem> item = VenusItems.ITEMS.registerSimpleBlockItem(block);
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
