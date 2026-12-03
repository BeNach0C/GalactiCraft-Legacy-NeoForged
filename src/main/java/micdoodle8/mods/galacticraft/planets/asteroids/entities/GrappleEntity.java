/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids.entities;

import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Grapple hook projectile that pulls its owner toward any impacted block.
 */
public class GrappleEntity extends ThrowableProjectile {
    public GrappleEntity(EntityType<? extends GrappleEntity> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
    }

    @Override
    protected double getDefaultGravity() {
        return 0.02;
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);
        if (!this.level().isClientSide) {
            Entity owner = this.getOwner();
            if (owner instanceof Player player) {
                Vec3 pull = result.getLocation().subtract(player.position());
                double dist = pull.length();
                if (dist > 0.25) {
                    double speed = Math.min(2.2, 0.7 + dist * 0.08);
                    player.setDeltaMovement(pull.normalize().scale(speed).add(0.0, 0.35, 0.0));
                    player.hurtMarked = true;
                    player.resetFallDistance();
                    player.playSound(SoundEvents.FISHING_BOBBER_RETRIEVE, 0.8F, 1.0F);
                }
            }
            this.discard();
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (!this.level().isClientSide) {
            this.discard();
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide && this.tickCount > 100) {
            this.discard();
        }
    }
}
