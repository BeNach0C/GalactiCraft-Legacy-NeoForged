/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus.tile;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

/**
 * Sulfuric thermal vent spout: vents acidic vapor clouds and powers Geothermal Generators placed above.
 */
public class SpoutBlockEntity extends BlockEntity {
    private int ventTicks = 0;

    public SpoutBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, SpoutBlockEntity be) {
        be.ventTicks++;
        if (level.isClientSide) {
            if (be.ventTicks % 4 == 0 && level.getBlockState(pos.above()).isAir()) {
                level.addParticle(
                        ParticleTypes.CAMPFIRE_COSY_SMOKE,
                        pos.getX() + 0.5 + (level.random.nextDouble() - 0.5) * 0.3,
                        pos.getY() + 1.05,
                        pos.getZ() + 0.5 + (level.random.nextDouble() - 0.5) * 0.3,
                        0.0,
                        0.07,
                        0.0);
            }
            return;
        }
        if (be.ventTicks % 20 == 0 && level.getBlockState(pos.above()).isAir()) {
            AABB ventZone = new AABB(pos.above()).inflate(0.2, 0.8, 0.2);
            for (LivingEntity target : level.getEntitiesOfClass(LivingEntity.class, ventZone)) {
                target.hurt(level.damageSources().inFire(), 1.5F);
            }
        }
    }
}
