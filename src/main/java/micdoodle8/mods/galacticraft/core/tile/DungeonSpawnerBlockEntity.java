/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.tile;

import micdoodle8.mods.galacticraft.core.GCEntities;
import micdoodle8.mods.galacticraft.core.entities.SkeletonBossEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class DungeonSpawnerBlockEntity extends BlockEntity {
    private int checkTicks = 0;

    public DungeonSpawnerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, DungeonSpawnerBlockEntity be) {
        if (++be.checkTicks < 20 || !(level instanceof ServerLevel sl)) {
            return;
        }
        be.checkTicks = 0;
        Player nearest = sl.getNearestPlayer(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 14.0, e -> !e.isSpectator());
        if (nearest != null) {
            SkeletonBossEntity boss = GCEntities.SKELETON_BOSS.get().create(sl);
            if (boss != null) {
                boss.moveTo(pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5, 0.0F, 0.0F);
                DifficultyInstance diff = sl.getCurrentDifficultyAt(pos);
                boss.finalizeSpawn(sl, diff, MobSpawnType.SPAWNER, null);
                sl.addFreshEntity(boss);
            }
            sl.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
        }
    }
}
