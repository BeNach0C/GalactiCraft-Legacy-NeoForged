/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.tile;

import micdoodle8.mods.galacticraft.core.GCBlockEntities;
import micdoodle8.mods.galacticraft.core.oxygen.PipeNetwork;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class OxygenPipeBlockEntity extends BlockEntity {
    public OxygenPipeBlockEntity(BlockPos pos, BlockState state) {
        super(GCBlockEntities.OXYGEN_PIPE.get(), pos, state);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, OxygenPipeBlockEntity be) {
        if (level instanceof ServerLevel serverLevel) {
            PipeNetwork.tickPipe(serverLevel, pos, state);
        }
    }
}
