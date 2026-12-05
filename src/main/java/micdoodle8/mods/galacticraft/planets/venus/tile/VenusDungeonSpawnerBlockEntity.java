/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus.tile;

import micdoodle8.mods.galacticraft.core.Constants;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class VenusDungeonSpawnerBlockEntity extends BlockEntity {
    private int checkTicks = 0;

    public VenusDungeonSpawnerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, VenusDungeonSpawnerBlockEntity be) {
        if (++be.checkTicks < 20 || !(level instanceof ServerLevel sl)) {
            return;
        }
        be.checkTicks = 0;
        Player nearest = sl.getNearestPlayer(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 14.0, e -> !e.isSpectator());
        if (nearest != null) {
            EntityType<?> bossType = BuiltInRegistries.ENTITY_TYPE
                    .getOptional(Constants.rl(Constants.MOD_ID_PLANETS, "spider_queen"))
                    .orElse(null);
            if (bossType != null) {
                Entity entity = bossType.create(sl);
                if (entity != null) {
                    entity.moveTo(pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5, 0.0F, 0.0F);
                    if (entity instanceof Mob mob) {
                        mob.finalizeSpawn(sl, sl.getCurrentDifficultyAt(pos), MobSpawnType.SPAWNER, null);
                    }
                    sl.addFreshEntity(entity);
                }
            }
            sl.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
        }
    }
}
