/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.entities;

import micdoodle8.mods.galacticraft.core.GCBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Lunar meteorite projectile: explodes on impact and deposits a Fallen Meteor block.
 */
public class MeteorEntity extends Entity {
    private static final EntityDataAccessor<Integer> DATA_SIZE =
            SynchedEntityData.defineId(MeteorEntity.class, EntityDataSerializers.INT);

    public MeteorEntity(EntityType<?> type, Level level) {
        super(type, level);
    }

    public static float explosionRadiusForSize(int size) {
        return 1.5F + Mth.clamp(size, 1, 4) * 0.75F;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DATA_SIZE, 1);
    }

    public int getMeteorSize() {
        return this.entityData.get(DATA_SIZE);
    }

    public void setMeteorSize(int size) {
        this.entityData.set(DATA_SIZE, Mth.clamp(size, 1, 4));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            this.level().addParticle(ParticleTypes.FLAME, this.getX(), this.getY() + 0.5, this.getZ(), 0.0, 0.05, 0.0);
            this.level().addParticle(ParticleTypes.LARGE_SMOKE, this.getX(), this.getY() + 0.6, this.getZ(), 0.0, 0.08, 0.0);
        }

        this.setDeltaMovement(this.getDeltaMovement().add(0.0, -0.04, 0.0));
        this.move(MoverType.SELF, this.getDeltaMovement());

        if (!this.level().isClientSide && (this.onGround() || this.horizontalCollision || this.tickCount > 600)) {
            if (this.onGround() || this.horizontalCollision) {
                float radius = explosionRadiusForSize(this.getMeteorSize());
                this.level().explode(this, this.getX(), this.getY(), this.getZ(), radius, Level.ExplosionInteraction.TNT);
                BlockPos impact = this.blockPosition();
                BlockState state = this.level().getBlockState(impact);
                if (state.isAir() || state.canBeReplaced()) {
                    this.level().setBlockAndUpdate(impact, GCBlocks.FALLEN_METEOR.get().defaultBlockState());
                }
            }
            this.discard();
        }
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        this.setMeteorSize(tag.getInt("Size"));
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putInt("Size", this.getMeteorSize());
    }
}
