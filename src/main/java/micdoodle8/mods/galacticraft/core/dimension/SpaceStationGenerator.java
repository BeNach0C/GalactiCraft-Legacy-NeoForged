/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.dimension;

import micdoodle8.mods.galacticraft.core.GCBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Generates the initial Galacticraft orbital arrival platform at a Space Station's allocated center.
 */
public final class SpaceStationGenerator {
    private SpaceStationGenerator() {
    }

    public static void generateIfNeeded(ServerLevel orbitLevel, SpaceStationData data, SpaceStationData.StationEntry entry) {
        if (entry.isGenerated()) {
            return;
        }
        BlockPos center = entry.center();
        BlockState floor = GCBlocks.DECO_BLOCK_0.get().defaultBlockState();
        BlockState trim = GCBlocks.DECO_BLOCK_1.get().defaultBlockState();
        BlockState glass = GCBlocks.SPACE_GLASS_CLEAR.get().defaultBlockState();
        BlockState air = Blocks.AIR.defaultBlockState();

        // 9x9 floor, perimeter wall with viewport windows, open roof center
        for (int dx = -4; dx <= 4; dx++) {
            for (int dz = -4; dz <= 4; dz++) {
                orbitLevel.setBlock(center.offset(dx, -1, dz), floor, Block.UPDATE_ALL);
                for (int dy = 0; dy <= 3; dy++) {
                    boolean isEdge = Math.abs(dx) == 4 || Math.abs(dz) == 4;
                    boolean isCorner = Math.abs(dx) == 4 && Math.abs(dz) == 4;
                    if (!isEdge) {
                        orbitLevel.setBlock(center.offset(dx, dy, dz), air, Block.UPDATE_ALL);
                    } else if (dy == 3) {
                        orbitLevel.setBlock(center.offset(dx, dy, dz), trim, Block.UPDATE_ALL);
                    } else if (isCorner || (Math.abs(dx) <= 1 && Math.abs(dz) == 4) || (Math.abs(dz) <= 1 && Math.abs(dx) == 4)) {
                        orbitLevel.setBlock(center.offset(dx, dy, dz), dy == 1 ? glass : trim, Block.UPDATE_ALL);
                    } else {
                        orbitLevel.setBlock(center.offset(dx, dy, dz), trim, Block.UPDATE_ALL);
                    }
                }
            }
        }

        // Glowstone corner lights and central Space Station Base block
        orbitLevel.setBlock(center.offset(-3, 0, -3), GCBlocks.GLOWSTONE_TORCH.get().defaultBlockState(), Block.UPDATE_ALL);
        orbitLevel.setBlock(center.offset(3, 0, -3), GCBlocks.GLOWSTONE_TORCH.get().defaultBlockState(), Block.UPDATE_ALL);
        orbitLevel.setBlock(center.offset(-3, 0, 3), GCBlocks.GLOWSTONE_TORCH.get().defaultBlockState(), Block.UPDATE_ALL);
        orbitLevel.setBlock(center.offset(3, 0, 3), GCBlocks.GLOWSTONE_TORCH.get().defaultBlockState(), Block.UPDATE_ALL);
        orbitLevel.setBlock(center, GCBlocks.SPACE_STATION_BASE.get().defaultBlockState(), Block.UPDATE_ALL);

        entry.setGenerated(true);
        data.setDirty();
    }
}
