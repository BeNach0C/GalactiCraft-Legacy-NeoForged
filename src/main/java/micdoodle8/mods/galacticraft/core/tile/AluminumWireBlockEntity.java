/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.tile;

import micdoodle8.mods.galacticraft.core.GCBlockEntities;
import micdoodle8.mods.galacticraft.core.energy.WireNetwork;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class AluminumWireBlockEntity extends BlockEntity {
    public AluminumWireBlockEntity(BlockPos pos, BlockState state) {
        super(GCBlockEntities.ALUMINUM_WIRE.get(), pos, state);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, AluminumWireBlockEntity be) {
        if (level instanceof ServerLevel serverLevel) {
            WireNetwork.tickWire(serverLevel, pos, state);
        }
    }
}
