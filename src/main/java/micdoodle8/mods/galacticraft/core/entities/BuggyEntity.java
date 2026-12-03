/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.entities;

import micdoodle8.mods.galacticraft.core.GCDataComponents;
import micdoodle8.mods.galacticraft.core.GCItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Legacy Moon Buggy vehicle: 1000 mB fuel tank, maxSpeed 0.5F, drives across lunar terrain.
 */
public class BuggyEntity extends Entity implements IFuelableVehicle {
    public static final int MAX_FUEL = 1000;
    public static final float MAX_SPEED = 0.5F;

    private static final EntityDataAccessor<Integer> DATA_FUEL =
            SynchedEntityData.defineId(BuggyEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_CHEST_COUNT =
            SynchedEntityData.defineId(BuggyEntity.class, EntityDataSerializers.INT);

    private int fuelTickCounter = 0;

    public BuggyEntity(EntityType<?> type, Level level) {
        super(type, level);
        this.blocksBuilding = true;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DATA_FUEL, 0);
        builder.define(DATA_CHEST_COUNT, 0);
    }

    @Override
    public int fillFuel(int maxFill, boolean simulate) {
        int current = this.getFuelStored();
        int accepted = Math.min(MAX_FUEL - current, Math.max(0, maxFill));
        if (!simulate && accepted > 0) {
            this.setFuelStored(current + accepted);
        }
        return accepted;
    }

    @Override
    public int getFuelStored() {
        return this.entityData.get(DATA_FUEL);
    }

    public void setFuelStored(int fuel) {
        this.entityData.set(DATA_FUEL, Mth.clamp(fuel, 0, MAX_FUEL));
    }

    @Override
    public int getMaxFuelCapacity() {
        return MAX_FUEL;
    }

    public int getChestCount() {
        return this.entityData.get(DATA_CHEST_COUNT);
    }

    public void setChestCount(int count) {
        this.entityData.set(DATA_CHEST_COUNT, Mth.clamp(count, 0, 3));
    }

    @Override
    public float maxUpStep() {
        return 1.0F;
    }

    @Override
    public boolean isPickable() {
        return true;
    }

    @Override
    public Vec3 getPassengerRidingPosition(Entity passenger) {
        return this.position().add(0.0, 0.55, 0.0);
    }

    @Override
    public void tick() {
        super.tick();

        double vy = this.onGround() ? 0.0 : Math.max(-1.0, this.getDeltaMovement().y - 0.08);
        Vec3 motion = this.getDeltaMovement();
        double vx = motion.x * 0.8;
        double vz = motion.z * 0.8;

        if (this.getFirstPassenger() instanceof Player driver
                && (this.getFuelStored() > 0 || driver.isCreative())) {
            float turn = driver.xxa;
            if (Math.abs(turn) > 0.01F) {
                this.setYRot(this.getYRot() - turn * 3.5F);
            }
            float forward = driver.zza;
            if (Math.abs(forward) > 0.01F) {
                float rad = this.getYRot() * Mth.DEG_TO_RAD;
                vx = -Mth.sin(rad) * forward * MAX_SPEED;
                vz = Mth.cos(rad) * forward * MAX_SPEED;

                if (!this.level().isClientSide && !driver.isCreative()) {
                    this.fuelTickCounter++;
                    if (this.fuelTickCounter >= 10) {
                        this.fuelTickCounter = 0;
                        this.setFuelStored(this.getFuelStored() - 1);
                    }
                }
            }
        }

        this.setDeltaMovement(vx, vy, vz);
        this.move(MoverType.SELF, this.getDeltaMovement());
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
            ItemStack drop = new ItemStack(GCItems.BUGGY.get());
            drop.set(GCDataComponents.FUEL.get(), this.getFuelStored());
            drop.set(GCDataComponents.CHEST_COUNT.get(), this.getChestCount());
            this.spawnAtLocation(drop);
            this.discard();
            return true;
        }
        return false;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        this.setFuelStored(tag.getInt("Fuel"));
        this.setChestCount(tag.getInt("ChestCount"));
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putInt("Fuel", this.getFuelStored());
        tag.putInt("ChestCount", this.getChestCount());
    }
}
