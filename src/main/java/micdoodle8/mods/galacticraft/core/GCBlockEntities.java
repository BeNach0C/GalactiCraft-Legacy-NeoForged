/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core;

import micdoodle8.mods.galacticraft.core.tile.AirLockControllerBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.AluminumWireBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.CircuitFabricatorBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.CoalGeneratorBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.DungeonSpawnerBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.ElectricCompressorBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.ElectricFurnaceBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.EnergyStorageModuleBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.FuelLoaderBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.IngotCompressorBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.LandingPadBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.NasaWorkbenchBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.OxygenCollectorBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.OxygenCompressorBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.OxygenDecompressorBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.OxygenDetectorBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.OxygenDistributorBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.OxygenPipeBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.OxygenSealerBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.OxygenStorageModuleBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.RefineryBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.SolarPanelBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.SpaceStationBaseBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.TreasureChestBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class GCBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, Constants.MOD_ID_CORE);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AluminumWireBlockEntity>> ALUMINUM_WIRE =
            BLOCK_ENTITIES.register("aluminum_wire", () -> BlockEntityType.Builder.of(
                    AluminumWireBlockEntity::new,
                    GCBlocks.ALUMINUM_WIRE.get(),
                    GCBlocks.ALUMINUM_WIRE_HEAVY.get(),
                    GCBlocks.ALUMINUM_WIRE_SWITCH.get(),
                    GCBlocks.ALUMINUM_WIRE_SWITCH_HEAVY.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OxygenPipeBlockEntity>> OXYGEN_PIPE =
            BLOCK_ENTITIES.register("oxygen_pipe", () -> BlockEntityType.Builder.of(
                    OxygenPipeBlockEntity::new,
                    GCBlocks.OXYGEN_PIPE.get(),
                    GCBlocks.OXYGEN_PIPE_PULL.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CoalGeneratorBlockEntity>> COAL_GENERATOR =
            BLOCK_ENTITIES.register("coal_generator", () -> BlockEntityType.Builder.of(
                    CoalGeneratorBlockEntity::new, GCBlocks.COAL_GENERATOR.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<IngotCompressorBlockEntity>> COMPRESSOR =
            BLOCK_ENTITIES.register("compressor", () -> BlockEntityType.Builder.of(
                    IngotCompressorBlockEntity::new, GCBlocks.COMPRESSOR.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ElectricCompressorBlockEntity>> ELECTRIC_COMPRESSOR =
            BLOCK_ENTITIES.register("electric_compressor", () -> BlockEntityType.Builder.of(
                    ElectricCompressorBlockEntity::new, GCBlocks.ELECTRIC_COMPRESSOR.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SolarPanelBlockEntity>> SOLAR_PANEL =
            BLOCK_ENTITIES.register("solar_panel", () -> BlockEntityType.Builder.of(
                    SolarPanelBlockEntity::new,
                    GCBlocks.SOLAR_BASIC.get(),
                    GCBlocks.SOLAR_ADVANCED.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<EnergyStorageModuleBlockEntity>> ENERGY_STORAGE_MODULE =
            BLOCK_ENTITIES.register("energy_storage_module", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new EnergyStorageModuleBlockEntity(
                            GCBlockEntities.ENERGY_STORAGE_MODULE.get(), pos, state, GCMenus.ENERGY_STORAGE, 1),
                    GCBlocks.ENERGY_STORAGE_MODULE.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<EnergyStorageModuleBlockEntity>> ENERGY_STORAGE_CLUSTER =
            BLOCK_ENTITIES.register("energy_storage_cluster", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new EnergyStorageModuleBlockEntity(
                            GCBlockEntities.ENERGY_STORAGE_CLUSTER.get(), pos, state, GCMenus.ENERGY_STORAGE, 2),
                    GCBlocks.ENERGY_STORAGE_CLUSTER.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ElectricFurnaceBlockEntity>> ELECTRIC_FURNACE =
            BLOCK_ENTITIES.register("electric_furnace", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new ElectricFurnaceBlockEntity(
                            GCBlockEntities.ELECTRIC_FURNACE.get(), pos, state, GCMenus.ELECTRIC_FURNACE, false),
                    GCBlocks.ELECTRIC_FURNACE.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ElectricFurnaceBlockEntity>> ELECTRIC_ARC_FURNACE =
            BLOCK_ENTITIES.register("electric_arc_furnace", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new ElectricFurnaceBlockEntity(
                            GCBlockEntities.ELECTRIC_ARC_FURNACE.get(), pos, state, GCMenus.ELECTRIC_FURNACE, true),
                    GCBlocks.ELECTRIC_ARC_FURNACE.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CircuitFabricatorBlockEntity>> CIRCUIT_FABRICATOR =
            BLOCK_ENTITIES.register("circuit_fabricator", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new CircuitFabricatorBlockEntity(
                            GCBlockEntities.CIRCUIT_FABRICATOR.get(), pos, state, GCMenus.CIRCUIT_FABRICATOR),
                    GCBlocks.CIRCUIT_FABRICATOR.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<RefineryBlockEntity>> REFINERY =
            BLOCK_ENTITIES.register("refinery", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new RefineryBlockEntity(
                            GCBlockEntities.REFINERY.get(), pos, state, GCMenus.REFINERY),
                    GCBlocks.REFINERY.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FuelLoaderBlockEntity>> FUEL_LOADER =
            BLOCK_ENTITIES.register("fuel_loader", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new FuelLoaderBlockEntity(
                            GCBlockEntities.FUEL_LOADER.get(), pos, state, GCMenus.FUEL_LOADER),
                    GCBlocks.FUEL_LOADER.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OxygenCollectorBlockEntity>> OXYGEN_COLLECTOR =
            BLOCK_ENTITIES.register("oxygen_collector", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new OxygenCollectorBlockEntity(
                            GCBlockEntities.OXYGEN_COLLECTOR.get(), pos, state, GCMenus.OXYGEN_COLLECTOR),
                    GCBlocks.OXYGEN_COLLECTOR.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OxygenStorageModuleBlockEntity>> OXYGEN_STORAGE_MODULE =
            BLOCK_ENTITIES.register("oxygen_storage_module", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new OxygenStorageModuleBlockEntity(
                            GCBlockEntities.OXYGEN_STORAGE_MODULE.get(), pos, state, GCMenus.OXYGEN_STORAGE_MODULE),
                    GCBlocks.OXYGEN_STORAGE_MODULE.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OxygenCompressorBlockEntity>> OXYGEN_COMPRESSOR =
            BLOCK_ENTITIES.register("oxygen_compressor", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new OxygenCompressorBlockEntity(
                            GCBlockEntities.OXYGEN_COMPRESSOR.get(), pos, state, GCMenus.OXYGEN_COMPRESSOR),
                    GCBlocks.OXYGEN_COMPRESSOR.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OxygenDecompressorBlockEntity>> OXYGEN_DECOMPRESSOR =
            BLOCK_ENTITIES.register("oxygen_decompressor", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new OxygenDecompressorBlockEntity(
                            GCBlockEntities.OXYGEN_DECOMPRESSOR.get(), pos, state, GCMenus.OXYGEN_DECOMPRESSOR),
                    GCBlocks.OXYGEN_DECOMPRESSOR.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OxygenDistributorBlockEntity>> OXYGEN_DISTRIBUTOR =
            BLOCK_ENTITIES.register("oxygen_distributor", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new OxygenDistributorBlockEntity(
                            GCBlockEntities.OXYGEN_DISTRIBUTOR.get(), pos, state, GCMenus.OXYGEN_DISTRIBUTOR),
                    GCBlocks.OXYGEN_DISTRIBUTOR.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OxygenSealerBlockEntity>> OXYGEN_SEALER =
            BLOCK_ENTITIES.register("oxygen_sealer", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new OxygenSealerBlockEntity(
                            GCBlockEntities.OXYGEN_SEALER.get(), pos, state, GCMenus.OXYGEN_SEALER, GCItems.AMBIENT_THERMAL_CONTROLLER),
                    GCBlocks.OXYGEN_SEALER.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OxygenDetectorBlockEntity>> OXYGEN_DETECTOR =
            BLOCK_ENTITIES.register("oxygen_detector", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new OxygenDetectorBlockEntity(GCBlockEntities.OXYGEN_DETECTOR.get(), pos, state),
                    GCBlocks.OXYGEN_DETECTOR.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AirLockControllerBlockEntity>> AIR_LOCK_CONTROLLER =
            BLOCK_ENTITIES.register("air_lock_controller", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new AirLockControllerBlockEntity(
                            GCBlockEntities.AIR_LOCK_CONTROLLER.get(), pos, state,
                            GCBlocks.AIR_LOCK_FRAME, GCBlocks.AIR_LOCK_SEAL),
                    GCBlocks.AIR_LOCK_CONTROLLER.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LandingPadBlockEntity>> LANDING_PAD =
            BLOCK_ENTITIES.register("landing_pad", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new LandingPadBlockEntity(GCBlockEntities.LANDING_PAD.get(), pos, state),
                    GCBlocks.LANDING_PAD.get(),
                    GCBlocks.BUGGY_PAD.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<NasaWorkbenchBlockEntity>> NASA_WORKBENCH =
            BLOCK_ENTITIES.register("nasa_workbench", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new NasaWorkbenchBlockEntity(GCBlockEntities.NASA_WORKBENCH.get(), pos, state),
                    GCBlocks.NASA_WORKBENCH.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SpaceStationBaseBlockEntity>> SPACE_STATION_BASE =
            BLOCK_ENTITIES.register("space_station_base", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new SpaceStationBaseBlockEntity(GCBlockEntities.SPACE_STATION_BASE.get(), pos, state),
                    GCBlocks.SPACE_STATION_BASE.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<TreasureChestBlockEntity>> TREASURE_CHEST_T1 =
            BLOCK_ENTITIES.register("treasure_chest_t1", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new TreasureChestBlockEntity(GCBlockEntities.TREASURE_CHEST_T1.get(), pos, state),
                    GCBlocks.TREASURE_CHEST_T1.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<DungeonSpawnerBlockEntity>> DUNGEON_SPAWNER =
            BLOCK_ENTITIES.register("dungeon_spawner", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new DungeonSpawnerBlockEntity(GCBlockEntities.DUNGEON_SPAWNER.get(), pos, state),
                    GCBlocks.DUNGEON_SPAWNER.get()).build(null));

    private GCBlockEntities() {
    }

    public static void register(IEventBus modEventBus) {
        BLOCK_ENTITIES.register(modEventBus);
    }
}
