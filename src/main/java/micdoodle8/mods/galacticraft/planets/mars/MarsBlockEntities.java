/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.planets.mars.tile.LaunchControllerBlockEntity;
import micdoodle8.mods.galacticraft.planets.mars.tile.MarsDungeonSpawnerBlockEntity;
import micdoodle8.mods.galacticraft.planets.mars.tile.MarsMachineBlockEntity;
import micdoodle8.mods.galacticraft.planets.mars.tile.Tier2TreasureChestBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class MarsBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, Constants.MOD_ID_PLANETS);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<Tier2TreasureChestBlockEntity>> TREASURE_CHEST_T2 =
            BLOCK_ENTITIES.register("treasure_chest_t2", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new Tier2TreasureChestBlockEntity(MarsBlockEntities.TREASURE_CHEST_T2.get(), pos, state),
                    MarsBlocks.TREASURE_CHEST_T2.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MarsDungeonSpawnerBlockEntity>> MARS_DUNGEON_SPAWNER =
            BLOCK_ENTITIES.register("mars_dungeon_spawner", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new MarsDungeonSpawnerBlockEntity(MarsBlockEntities.MARS_DUNGEON_SPAWNER.get(), pos, state),
                    MarsBlocks.MARS_DUNGEON_SPAWNER.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LaunchControllerBlockEntity>> LAUNCH_CONTROLLER =
            BLOCK_ENTITIES.register("launch_controller", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new LaunchControllerBlockEntity(MarsBlockEntities.LAUNCH_CONTROLLER.get(), pos, state),
                    MarsBlocks.LAUNCH_CONTROLLER.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MarsMachineBlockEntity>> MARS_MACHINE =
            BLOCK_ENTITIES.register("mars_machine", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new MarsMachineBlockEntity(MarsBlockEntities.MARS_MACHINE.get(), pos, state),
                    MarsBlocks.TERRAFORMER.get(),
                    MarsBlocks.GAS_LIQUEFIER.get(),
                    MarsBlocks.METHANE_SYNTHESIZER.get(),
                    MarsBlocks.WATER_ELECTROLYZER.get()).build(null));

    private MarsBlockEntities() {
    }

    public static void register(IEventBus modEventBus) {
        BLOCK_ENTITIES.register(modEventBus);
    }
}
