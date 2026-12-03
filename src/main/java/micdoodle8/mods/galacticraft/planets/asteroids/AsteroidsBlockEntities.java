/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.planets.asteroids.tile.BeamReceiverBlockEntity;
import micdoodle8.mods.galacticraft.planets.asteroids.tile.BeamReflectorBlockEntity;
import micdoodle8.mods.galacticraft.planets.asteroids.tile.MinerBaseBlockEntity;
import micdoodle8.mods.galacticraft.planets.asteroids.tile.ShortRangeTelepadBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class AsteroidsBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, Constants.MOD_ID_PLANETS);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BeamReflectorBlockEntity>> BEAM_REFLECTOR =
            BLOCK_ENTITIES.register("beam_reflector", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new BeamReflectorBlockEntity(AsteroidsBlockEntities.BEAM_REFLECTOR.get(), pos, state),
                    AsteroidsBlocks.BEAM_REFLECTOR.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BeamReceiverBlockEntity>> BEAM_RECEIVER =
            BLOCK_ENTITIES.register("beam_receiver", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new BeamReceiverBlockEntity(AsteroidsBlockEntities.BEAM_RECEIVER.get(), pos, state),
                    AsteroidsBlocks.BEAM_RECEIVER.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ShortRangeTelepadBlockEntity>> SHORT_RANGE_TELEPAD =
            BLOCK_ENTITIES.register("short_range_telepad", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new ShortRangeTelepadBlockEntity(AsteroidsBlockEntities.SHORT_RANGE_TELEPAD.get(), pos, state),
                    AsteroidsBlocks.SHORT_RANGE_TELEPAD.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MinerBaseBlockEntity>> MINER_BASE =
            BLOCK_ENTITIES.register("miner_base", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new MinerBaseBlockEntity(AsteroidsBlockEntities.MINER_BASE.get(), pos, state),
                    AsteroidsBlocks.MINER_BASE.get()).build(null));

    private AsteroidsBlockEntities() {
    }

    public static void register(IEventBus modEventBus) {
        BLOCK_ENTITIES.register(modEventBus);
    }
}
