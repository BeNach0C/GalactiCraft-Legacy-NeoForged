/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.planets.venus.tile.CrashedProbeBlockEntity;
import micdoodle8.mods.galacticraft.planets.venus.tile.GeothermalGeneratorBlockEntity;
import micdoodle8.mods.galacticraft.planets.venus.tile.LaserTurretBlockEntity;
import micdoodle8.mods.galacticraft.planets.venus.tile.SolarArrayControllerBlockEntity;
import micdoodle8.mods.galacticraft.planets.venus.tile.SpoutBlockEntity;
import micdoodle8.mods.galacticraft.planets.venus.tile.Tier3TreasureChestBlockEntity;
import micdoodle8.mods.galacticraft.planets.venus.tile.VenusDungeonSpawnerBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class VenusBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, Constants.MOD_ID_PLANETS);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SpoutBlockEntity>> SPOUT =
            BLOCK_ENTITIES.register("spout", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new SpoutBlockEntity(VenusBlockEntities.SPOUT.get(), pos, state),
                    VenusBlocks.SPOUT.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CrashedProbeBlockEntity>> CRASHED_PROBE =
            BLOCK_ENTITIES.register("crashed_probe", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new CrashedProbeBlockEntity(VenusBlockEntities.CRASHED_PROBE.get(), pos, state),
                    VenusBlocks.CRASHED_PROBE.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GeothermalGeneratorBlockEntity>> GEOTHERMAL_GENERATOR =
            BLOCK_ENTITIES.register("geothermal_generator", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new GeothermalGeneratorBlockEntity(VenusBlockEntities.GEOTHERMAL_GENERATOR.get(), pos, state),
                    VenusBlocks.GEOTHERMAL_GENERATOR.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SolarArrayControllerBlockEntity>> SOLAR_ARRAY_CONTROLLER =
            BLOCK_ENTITIES.register("solar_array_controller", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new SolarArrayControllerBlockEntity(VenusBlockEntities.SOLAR_ARRAY_CONTROLLER.get(), pos, state),
                    VenusBlocks.SOLAR_ARRAY_CONTROLLER.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LaserTurretBlockEntity>> LASER_TURRET =
            BLOCK_ENTITIES.register("laser_turret", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new LaserTurretBlockEntity(VenusBlockEntities.LASER_TURRET.get(), pos, state),
                    VenusBlocks.LASER_TURRET.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<Tier3TreasureChestBlockEntity>> TREASURE_CHEST_T3 =
            BLOCK_ENTITIES.register("treasure_chest_t3", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new Tier3TreasureChestBlockEntity(VenusBlockEntities.TREASURE_CHEST_T3.get(), pos, state),
                    VenusBlocks.TREASURE_CHEST_T3.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<VenusDungeonSpawnerBlockEntity>> VENUS_DUNGEON_SPAWNER =
            BLOCK_ENTITIES.register("venus_dungeon_spawner", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new VenusDungeonSpawnerBlockEntity(VenusBlockEntities.VENUS_DUNGEON_SPAWNER.get(), pos, state),
                    VenusBlocks.VENUS_DUNGEON_SPAWNER.get()).build(null));

    private VenusBlockEntities() {
    }

    public static void register(IEventBus modEventBus) {
        BLOCK_ENTITIES.register(modEventBus);
    }
}
