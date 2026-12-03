/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.entities;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Moon landing module: descends onto lunar terrain and decelerates when the rider holds Space.
 */
public class LanderEntity extends Entity {
    private static final EntityDataAccessor<Boolean> DATA_BRAKING =
            SynchedEntityData.defineId(LanderEntity.class, EntityDataSerializers.BOOLEAN);

    private double preImpactVelocityY = 0.0;

    public LanderEntity(EntityType<?> type, Level level) {
        super(type, level);
        this.blocksBuilding = true;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DATA_BRAKING, false);
    }

    public boolean isBraking() {
        return this.entityData.get(DATA_BRAKING);
    }

    public void setBraking(boolean braking) {
        this.entityData.set(DATA_BRAKING, braking);
    }

    @Override
    public boolean isPickable() {
        return true;
    }

    @Override
    public Vec3 getPassengerRidingPosition(Entity passenger) {
        return this.position().add(0.0, 0.9, 0.0);
    }

    @Override
    public void tick() {
        super.tick();

        if (!this.onGround()) {
            double vy = this.getDeltaMovement().y - 0.03;
            if (this.isBraking() && this.isVehicle()) {
                vy = Math.min(-0.08, vy + 0.065);
                if (this.level().isClientSide) {
                    for (int i = 0; i < 2; i++) {
                        double ox = (this.random.nextDouble() - 0.5) * 0.4;
                        double oz = (this.random.nextDouble() - 0.5) * 0.4;
                        this.level().addParticle(ParticleTypes.FLAME, this.getX() + ox, this.getY() - 0.1, this.getZ() + oz, 0.0, -0.2, 0.0);
                        this.level().addParticle(ParticleTypes.LARGE_SMOKE, this.getX() + ox, this.getY() - 0.2, this.getZ() + oz, 0.0, -0.1, 0.0);
                    }
                }
            }
            vy = Math.max(-2.5, vy);
            this.preImpactVelocityY = vy;
            this.setDeltaMovement(0.0, vy, 0.0);
            this.move(MoverType.SELF, this.getDeltaMovement());

            if (this.onGround()) {
                this.setBraking(false);
                if (!this.level().isClientSide && this.preImpactVelocityY < -0.75) {
                    Entity rider = this.getFirstPassenger();
                    this.ejectPassengers();
                    if (rider != null) {
                        rider.hurt(this.damageSources().fall(), 14.0F);
                    }
                    this.level().explode(this, this.getX(), this.getY(), this.getZ(), 2.0F, Level.ExplosionInteraction.NONE);
                    this.discard();
                } else {
                    this.setDeltaMovement(Vec3.ZERO);
                }
            }
        } else {
            this.setDeltaMovement(Vec3.ZERO);
            this.preImpactVelocityY = 0.0;
        }
    }

    @Override
    public InteractionResult interact(Player player, InteractionHand hand) {
        if (!this.level().isClientSide && !this.isVehicle()) {
            player.startRiding(this);
        }
        return InteractionResult.sidedSuccess(this.level().isClientSide);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (!this.level().isClientSide && !this.isRemoved()) {
            this.ejectPassengers();
            this.discard();
            return true;
        }
        return false;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        this.setBraking(tag.getBoolean("Braking"));
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putBoolean("Braking", this.isBraking());
    }
}
