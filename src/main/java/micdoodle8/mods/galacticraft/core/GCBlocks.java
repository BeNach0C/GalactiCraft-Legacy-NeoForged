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
import micdoodle8.mods.galacticraft.core.blocks.AirLockControllerBlock;
import micdoodle8.mods.galacticraft.core.blocks.AirLockSealBlock;
import micdoodle8.mods.galacticraft.core.blocks.AluminumWireBlock;
import micdoodle8.mods.galacticraft.core.blocks.DungeonSpawnerBlock;
import micdoodle8.mods.galacticraft.core.blocks.LandingPadBlock;
import micdoodle8.mods.galacticraft.core.blocks.NasaWorkbenchBlock;
import micdoodle8.mods.galacticraft.core.blocks.OxygenDetectorBlock;
import micdoodle8.mods.galacticraft.core.blocks.OxygenPipeBlock;
import micdoodle8.mods.galacticraft.core.blocks.SpaceStationBaseBlock;
import micdoodle8.mods.galacticraft.core.blocks.SpinThrusterBlock;
import micdoodle8.mods.galacticraft.core.blocks.TreasureChestBlock;
import micdoodle8.mods.galacticraft.core.blocks.machines.AbstractMachineBlock;
import micdoodle8.mods.galacticraft.core.tile.CircuitFabricatorBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.CoalGeneratorBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.ElectricCompressorBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.ElectricFurnaceBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.EnergyStorageModuleBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.FuelLoaderBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.IngotCompressorBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.OxygenCollectorBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.OxygenCompressorBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.OxygenDecompressorBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.OxygenDistributorBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.OxygenSealerBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.OxygenStorageModuleBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.RefineryBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.SolarPanelBlockEntity;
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

    // Aluminum Wires
    public static final DeferredBlock<AluminumWireBlock> ALUMINUM_WIRE = registerBlock("aluminum_wire",
            () -> new AluminumWireBlock(200, false, wireProps()));
    public static final DeferredBlock<AluminumWireBlock> ALUMINUM_WIRE_HEAVY = registerBlock("aluminum_wire_heavy",
            () -> new AluminumWireBlock(400, false, wireProps()));
    public static final DeferredBlock<AluminumWireBlock> ALUMINUM_WIRE_SWITCH = registerBlock("aluminum_wire_switch",
            () -> new AluminumWireBlock(200, true, wireProps()));
    public static final DeferredBlock<AluminumWireBlock> ALUMINUM_WIRE_SWITCH_HEAVY = registerBlock("aluminum_wire_switch_heavy",
            () -> new AluminumWireBlock(400, true, wireProps()));

    // Oxygen Pipes
    public static final DeferredBlock<OxygenPipeBlock> OXYGEN_PIPE = registerBlock("oxygen_pipe",
            () -> new OxygenPipeBlock(OxygenPipeBlock.DEFAULT_TRANSFER, false, wireProps()));
    public static final DeferredBlock<OxygenPipeBlock> OXYGEN_PIPE_PULL = registerBlock("oxygen_pipe_pull",
            () -> new OxygenPipeBlock(OxygenPipeBlock.DEFAULT_TRANSFER, true, wireProps()));

    // Core Machines (Golden References + Phase 2)
    public static final DeferredBlock<AbstractMachineBlock<CoalGeneratorBlockEntity>> COAL_GENERATOR =
            registerBlock("coal_generator", () -> new AbstractMachineBlock<>(
                    machineProps(), CoalGeneratorBlockEntity::new, GCBlockEntities.COAL_GENERATOR));
    public static final DeferredBlock<AbstractMachineBlock<IngotCompressorBlockEntity>> COMPRESSOR =
            registerBlock("compressor", () -> new AbstractMachineBlock<>(
                    machineProps(), IngotCompressorBlockEntity::new, GCBlockEntities.COMPRESSOR));
    public static final DeferredBlock<AbstractMachineBlock<ElectricCompressorBlockEntity>> ELECTRIC_COMPRESSOR =
            registerBlock("electric_compressor", () -> new AbstractMachineBlock<>(
                    machineProps(), ElectricCompressorBlockEntity::new, GCBlockEntities.ELECTRIC_COMPRESSOR));
    public static final DeferredBlock<AbstractMachineBlock<SolarPanelBlockEntity>> SOLAR_BASIC =
            registerBlock("solar_basic", () -> new AbstractMachineBlock<>(
                    machineProps(), (pos, state) -> new SolarPanelBlockEntity(pos, state, false), GCBlockEntities.SOLAR_PANEL));
    public static final DeferredBlock<AbstractMachineBlock<SolarPanelBlockEntity>> SOLAR_ADVANCED =
            registerBlock("solar_advanced", () -> new AbstractMachineBlock<>(
                    machineProps(), (pos, state) -> new SolarPanelBlockEntity(pos, state, true), GCBlockEntities.SOLAR_PANEL));
    public static final DeferredBlock<AbstractMachineBlock<EnergyStorageModuleBlockEntity>> ENERGY_STORAGE_MODULE =
            registerBlock("energy_storage_module", () -> new AbstractMachineBlock<>(
                    machineProps(),
                    (pos, state) -> new EnergyStorageModuleBlockEntity(
                            GCBlockEntities.ENERGY_STORAGE_MODULE.get(), pos, state, GCMenus.ENERGY_STORAGE, 1),
                    GCBlockEntities.ENERGY_STORAGE_MODULE));
    public static final DeferredBlock<AbstractMachineBlock<EnergyStorageModuleBlockEntity>> ENERGY_STORAGE_CLUSTER =
            registerBlock("energy_storage_cluster", () -> new AbstractMachineBlock<>(
                    machineProps(),
                    (pos, state) -> new EnergyStorageModuleBlockEntity(
                            GCBlockEntities.ENERGY_STORAGE_CLUSTER.get(), pos, state, GCMenus.ENERGY_STORAGE, 2),
                    GCBlockEntities.ENERGY_STORAGE_CLUSTER));
    public static final DeferredBlock<AbstractMachineBlock<ElectricFurnaceBlockEntity>> ELECTRIC_FURNACE =
            registerBlock("electric_furnace", () -> new AbstractMachineBlock<>(
                    machineProps(),
                    (pos, state) -> new ElectricFurnaceBlockEntity(
                            GCBlockEntities.ELECTRIC_FURNACE.get(), pos, state, GCMenus.ELECTRIC_FURNACE, false),
                    GCBlockEntities.ELECTRIC_FURNACE));
    public static final DeferredBlock<AbstractMachineBlock<ElectricFurnaceBlockEntity>> ELECTRIC_ARC_FURNACE =
            registerBlock("electric_arc_furnace", () -> new AbstractMachineBlock<>(
                    machineProps(),
                    (pos, state) -> new ElectricFurnaceBlockEntity(
                            GCBlockEntities.ELECTRIC_ARC_FURNACE.get(), pos, state, GCMenus.ELECTRIC_FURNACE, true),
                    GCBlockEntities.ELECTRIC_ARC_FURNACE));
    public static final DeferredBlock<AbstractMachineBlock<CircuitFabricatorBlockEntity>> CIRCUIT_FABRICATOR =
            registerBlock("circuit_fabricator", () -> new AbstractMachineBlock<>(
                    machineProps(),
                    (pos, state) -> new CircuitFabricatorBlockEntity(
                            GCBlockEntities.CIRCUIT_FABRICATOR.get(), pos, state, GCMenus.CIRCUIT_FABRICATOR),
                    GCBlockEntities.CIRCUIT_FABRICATOR));
    public static final DeferredBlock<AbstractMachineBlock<RefineryBlockEntity>> REFINERY =
            registerBlock("refinery", () -> new AbstractMachineBlock<>(
                    machineProps(),
                    (pos, state) -> new RefineryBlockEntity(
                            GCBlockEntities.REFINERY.get(), pos, state, GCMenus.REFINERY),
                    GCBlockEntities.REFINERY));
    public static final DeferredBlock<AbstractMachineBlock<FuelLoaderBlockEntity>> FUEL_LOADER =
            registerBlock("fuel_loader", () -> new AbstractMachineBlock<>(
                    machineProps(),
                    (pos, state) -> new FuelLoaderBlockEntity(
                            GCBlockEntities.FUEL_LOADER.get(), pos, state, GCMenus.FUEL_LOADER),
                    GCBlockEntities.FUEL_LOADER));

    // Phase 3 Oxygen Machines
    public static final DeferredBlock<AbstractMachineBlock<OxygenCollectorBlockEntity>> OXYGEN_COLLECTOR =
            registerBlock("oxygen_collector", () -> new AbstractMachineBlock<>(
                    machineProps(),
                    (pos, state) -> new OxygenCollectorBlockEntity(
                            GCBlockEntities.OXYGEN_COLLECTOR.get(), pos, state, GCMenus.OXYGEN_COLLECTOR),
                    GCBlockEntities.OXYGEN_COLLECTOR));
    public static final DeferredBlock<AbstractMachineBlock<OxygenStorageModuleBlockEntity>> OXYGEN_STORAGE_MODULE =
            registerBlock("oxygen_storage_module", () -> new AbstractMachineBlock<>(
                    machineProps(),
                    (pos, state) -> new OxygenStorageModuleBlockEntity(
                            GCBlockEntities.OXYGEN_STORAGE_MODULE.get(), pos, state, GCMenus.OXYGEN_STORAGE_MODULE),
                    GCBlockEntities.OXYGEN_STORAGE_MODULE));
    public static final DeferredBlock<AbstractMachineBlock<OxygenCompressorBlockEntity>> OXYGEN_COMPRESSOR =
            registerBlock("oxygen_compressor", () -> new AbstractMachineBlock<>(
                    machineProps(),
                    (pos, state) -> new OxygenCompressorBlockEntity(
                            GCBlockEntities.OXYGEN_COMPRESSOR.get(), pos, state, GCMenus.OXYGEN_COMPRESSOR),
                    GCBlockEntities.OXYGEN_COMPRESSOR));
    public static final DeferredBlock<AbstractMachineBlock<OxygenDecompressorBlockEntity>> OXYGEN_DECOMPRESSOR =
            registerBlock("oxygen_decompressor", () -> new AbstractMachineBlock<>(
                    machineProps(),
                    (pos, state) -> new OxygenDecompressorBlockEntity(
                            GCBlockEntities.OXYGEN_DECOMPRESSOR.get(), pos, state, GCMenus.OXYGEN_DECOMPRESSOR),
                    GCBlockEntities.OXYGEN_DECOMPRESSOR));
    public static final DeferredBlock<AbstractMachineBlock<OxygenDistributorBlockEntity>> OXYGEN_DISTRIBUTOR =
            registerBlock("oxygen_distributor", () -> new AbstractMachineBlock<>(
                    machineProps(),
                    (pos, state) -> new OxygenDistributorBlockEntity(
                            GCBlockEntities.OXYGEN_DISTRIBUTOR.get(), pos, state, GCMenus.OXYGEN_DISTRIBUTOR),
                    GCBlockEntities.OXYGEN_DISTRIBUTOR));
    public static final DeferredBlock<AbstractMachineBlock<OxygenSealerBlockEntity>> OXYGEN_SEALER =
            registerBlock("oxygen_sealer", () -> new AbstractMachineBlock<>(
                    machineProps(),
                    (pos, state) -> new OxygenSealerBlockEntity(
                            GCBlockEntities.OXYGEN_SEALER.get(), pos, state, GCMenus.OXYGEN_SEALER, GCItems.AMBIENT_THERMAL_CONTROLLER),
                    GCBlockEntities.OXYGEN_SEALER));

    // Oxygen Detector & Air Locks
    public static final DeferredBlock<OxygenDetectorBlock> OXYGEN_DETECTOR =
            registerBlock("oxygen_detector", () -> new OxygenDetectorBlock(
                    machineProps(), GCBlockEntities.OXYGEN_DETECTOR));
    public static final DeferredBlock<Block> AIR_LOCK_FRAME =
            registerBlock("air_lock_frame", () -> new Block(metalDecoProps()));
    public static final DeferredBlock<AirLockSealBlock> AIR_LOCK_SEAL =
            BLOCKS.register("air_lock_seal", () -> new AirLockSealBlock(glassProps(0.5F, 5.0F, false)));
    public static final DeferredBlock<AirLockControllerBlock> AIR_LOCK_CONTROLLER =
            registerBlock("air_lock_controller", () -> new AirLockControllerBlock(
                    machineProps(),
                    GCBlockEntities.AIR_LOCK_CONTROLLER,
                    GCBlocks.AIR_LOCK_FRAME,
                    GCBlocks.AIR_LOCK_SEAL));

    // Phase 4 Moon Terrain, Ores & Structures
    public static final DeferredBlock<Block> MOON_TURF = registerBlock("moon_turf",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_GRAY)
                    .sound(SoundType.GRAVEL)
                    .strength(0.5F)));
    public static final DeferredBlock<Block> MOON_DIRT = registerBlock("moon_dirt",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_GRAY)
                    .sound(SoundType.GRAVEL)
                    .strength(0.5F)));
    public static final DeferredBlock<Block> MOON_STONE = registerBlock("moon_stone",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .sound(SoundType.STONE)
                    .strength(1.5F, 6.0F)
                    .requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> MOON_DUNGEON_BRICK = registerBlock("moon_dungeon_brick",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GREEN)
                    .sound(SoundType.STONE)
                    .strength(4.0F, 12.0F)
                    .requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> ORE_COPPER_MOON = registerBlock("ore_copper_moon",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .sound(SoundType.STONE)
                    .strength(3.0F, 6.0F)
                    .requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> ORE_TIN_MOON = registerBlock("ore_tin_moon",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .sound(SoundType.STONE)
                    .strength(3.0F, 6.0F)
                    .requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> ORE_CHEESE_MOON = registerBlock("ore_cheese_moon",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_YELLOW)
                    .sound(SoundType.STONE)
                    .strength(3.0F, 6.0F)
                    .requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> ORE_SAPPHIRE_MOON = registerBlock("ore_sapphire_moon",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLUE)
                    .sound(SoundType.STONE)
                    .strength(3.0F, 6.0F)
                    .requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> PARACHEST = registerBlock("parachest",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .sound(SoundType.WOOD)
                    .strength(2.5F)));

    public static final DeferredBlock<LandingPadBlock> LANDING_PAD = registerBlock("landing_pad",
            () -> new LandingPadBlock(metalDecoProps().noOcclusion(),
                    LandingPadBlock.PadType.ROCKET, GCBlockEntities.LANDING_PAD));
    public static final DeferredBlock<LandingPadBlock> BUGGY_PAD = registerBlock("buggy_pad",
            () -> new LandingPadBlock(metalDecoProps().noOcclusion(),
                    LandingPadBlock.PadType.BUGGY, GCBlockEntities.LANDING_PAD));
    public static final DeferredBlock<NasaWorkbenchBlock> NASA_WORKBENCH = registerBlock("nasa_workbench",
            () -> new NasaWorkbenchBlock(machineProps(), GCBlockEntities.NASA_WORKBENCH));

    // Phase 5 Space Station Blocks
    public static final DeferredBlock<SpaceStationBaseBlock> SPACE_STATION_BASE = registerBlock("space_station_base",
            () -> new SpaceStationBaseBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .sound(SoundType.METAL)
                    .strength(50.0F, 2000.0F)
                    .requiresCorrectToolForDrops(),
                    GCBlockEntities.SPACE_STATION_BASE));
    public static final DeferredBlock<SpinThrusterBlock> SPIN_THRUSTER = registerBlock("spin_thruster",
            () -> new SpinThrusterBlock(machineProps()));

    // Phase 6 Moon Dungeon Blocks
    public static final DeferredBlock<TreasureChestBlock> TREASURE_CHEST_T1 = registerBlock("treasure_chest_t1",
            () -> new TreasureChestBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.GOLD)
                    .sound(SoundType.METAL)
                    .strength(4.0F, 12.0F)
                    .noOcclusion()
                    .requiresCorrectToolForDrops(),
                    GCBlockEntities.TREASURE_CHEST_T1));
    public static final DeferredBlock<DungeonSpawnerBlock> DUNGEON_SPAWNER = registerBlock("dungeon_spawner",
            () -> new DungeonSpawnerBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GREEN)
                    .sound(SoundType.STONE)
                    .strength(-1.0F, 3600000.0F),
                    GCBlockEntities.DUNGEON_SPAWNER));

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

    private static BlockBehaviour.Properties wireProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .sound(SoundType.METAL)
                .strength(0.3F, 1.5F)
                .noOcclusion();
    }

    public static BlockBehaviour.Properties machineProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .sound(SoundType.METAL)
                .strength(5.0F, 10.0F)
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
