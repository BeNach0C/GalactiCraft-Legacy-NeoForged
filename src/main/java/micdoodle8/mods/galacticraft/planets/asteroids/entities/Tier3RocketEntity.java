/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids.entities;

import micdoodle8.mods.galacticraft.core.GCDataComponents;
import micdoodle8.mods.galacticraft.core.entities.IFuelableVehicle;
import micdoodle8.mods.galacticraft.core.entities.Tier1RocketEntity;
import micdoodle8.mods.galacticraft.core.network.GCNetwork;
import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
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
import net.neoforged.neoforge.network.PacketDistributor;

/**
 * Legacy Tier 3 Rocket: 1500 mB fuel capacity, reaches Asteroids, Mars, Moon, and Overworld.
 */
public class Tier3RocketEntity extends Entity implements IFuelableVehicle {
    public static final int MAX_FUEL = 1500;
    public static final int COUNTDOWN_TICKS = Tier1RocketEntity.COUNTDOWN_TICKS;

    private static final EntityDataAccessor<Integer> DATA_FUEL =
            SynchedEntityData.defineId(Tier3RocketEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_LAUNCH_PHASE =
            SynchedEntityData.defineId(Tier3RocketEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_COUNTDOWN =
            SynchedEntityData.defineId(Tier3RocketEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_CHEST_COUNT =
            SynchedEntityData.defineId(Tier3RocketEntity.class, EntityDataSerializers.INT);

    private int fuelTickCounter = 0;

    public Tier3RocketEntity(EntityType<?> type, Level level) {
        super(type, level);
        this.blocksBuilding = true;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DATA_FUEL, 0);
        builder.define(DATA_LAUNCH_PHASE, Tier1RocketEntity.PHASE_IDLE);
        builder.define(DATA_COUNTDOWN, COUNTDOWN_TICKS);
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

    public int getLaunchPhase() {
        return this.entityData.get(DATA_LAUNCH_PHASE);
    }

    public void setLaunchPhase(int phase) {
        this.entityData.set(DATA_LAUNCH_PHASE, phase);
    }

    public int getCountdown() {
        return this.entityData.get(DATA_COUNTDOWN);
    }

    public void setCountdown(int ticks) {
        this.entityData.set(DATA_COUNTDOWN, Math.max(0, ticks));
    }

    public int getChestCount() {
        return this.entityData.get(DATA_CHEST_COUNT);
    }

    public void setChestCount(int count) {
        this.entityData.set(DATA_CHEST_COUNT, Mth.clamp(count, 0, 3));
    }

    @Override
    public boolean canLaunch() {
        return this.getLaunchPhase() == Tier1RocketEntity.PHASE_IDLE;
    }

    @Override
    public boolean triggerLaunch() {
        if (this.getLaunchPhase() != Tier1RocketEntity.PHASE_IDLE) {
            return false;
        }
        boolean creativeRider = this.getFirstPassenger() instanceof Player player && player.isCreative();
        if (this.getFuelStored() > 0 || creativeRider) {
            this.setLaunchPhase(Tier1RocketEntity.PHASE_IGNITED);
            this.setCountdown(COUNTDOWN_TICKS);
            return true;
        }
        return false;
    }

    @Override
    public boolean isPickable() {
        return true;
    }

    @Override
    public Vec3 getPassengerRidingPosition(Entity passenger) {
        return this.position().add(0.0, 1.65, 0.0);
    }

    @Override
    public void tick() {
        super.tick();

        int phase = this.getLaunchPhase();
        if (phase == Tier1RocketEntity.PHASE_IDLE) {
            if (!this.onGround()) {
                this.move(MoverType.SELF, new Vec3(0.0, -0.08, 0.0));
            } else {
                this.setDeltaMovement(Vec3.ZERO);
            }
            return;
        }

        if (this.level().isClientSide) {
            for (int i = 0; i < 4; i++) {
                double ox = (this.random.nextDouble() - 0.5) * 0.6;
                double oz = (this.random.nextDouble() - 0.5) * 0.6;
                this.level().addParticle(ParticleTypes.FLAME, this.getX() + ox, this.getY() - 0.2, this.getZ() + oz, 0.0, -0.35, 0.0);
                this.level().addParticle(ParticleTypes.LARGE_SMOKE, this.getX() + ox, this.getY() - 0.4, this.getZ() + oz, 0.0, -0.15, 0.0);
            }
        }

        if (phase == Tier1RocketEntity.PHASE_IGNITED) {
            if (!this.level().isClientSide) {
                int next = this.getCountdown() - 1;
                this.setCountdown(next);
                if (next <= 0) {
                    this.setLaunchPhase(Tier1RocketEntity.PHASE_LAUNCHED);
                }
            }
            return;
        }

        if (phase == Tier1RocketEntity.PHASE_LAUNCHED) {
            double vy = Math.min(2.4, this.getDeltaMovement().y + 0.06);
            this.setDeltaMovement(0.0, vy, 0.0);
            this.move(MoverType.SELF, this.getDeltaMovement());

            if (!this.level().isClientSide) {
                boolean creativeRider = this.getFirstPassenger() instanceof Player player && player.isCreative();
                if (!creativeRider && this.getFuelStored() > 0) {
                    this.fuelTickCounter++;
                    if (this.fuelTickCounter >= 4) {
                        this.fuelTickCounter = 0;
                        this.setFuelStored(this.getFuelStored() - 1);
                    }
                }

                if (this.getY() >= Tier1RocketEntity.SPACE_Y) {
                    if (this.getFirstPassenger() instanceof ServerPlayer sp) {
                        ItemStack stack = this.buildDropStack();
                        sp.stopRiding();
                        sp.getInventory().placeItemBackInInventory(stack);
                        GCNetwork.syncStationsToPlayer(sp);
                        PacketDistributor.sendToPlayer(sp, new GCNetwork.OpenCelestialScreenPayload(3));
                    }
                    this.discard();
                }
            }
        }
    }

    private ItemStack buildDropStack() {
        ItemStack stack = new ItemStack(AsteroidsItems.ROCKET_T3.get());
        stack.set(GCDataComponents.FUEL.get(), this.getFuelStored());
        stack.set(GCDataComponents.CHEST_COUNT.get(), this.getChestCount());
        return stack;
    }

    @Override
    public InteractionResult interact(Player player, InteractionHand hand) {
        if (!this.level().isClientSide && this.getLaunchPhase() == Tier1RocketEntity.PHASE_IDLE && !this.isVehicle()) {
            player.startRiding(this);
        }
        return InteractionResult.sidedSuccess(this.level().isClientSide);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (!this.level().isClientSide && !this.isRemoved() && this.getLaunchPhase() == Tier1RocketEntity.PHASE_IDLE) {
            this.ejectPassengers();
            this.spawnAtLocation(this.buildDropStack());
            this.discard();
            return true;
        }
        return false;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        this.setFuelStored(tag.getInt("Fuel"));
        this.setLaunchPhase(tag.getInt("LaunchPhase"));
        if (tag.contains("Countdown")) {
            this.setCountdown(tag.getInt("Countdown"));
        }
        this.setChestCount(tag.getInt("ChestCount"));
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putInt("Fuel", this.getFuelStored());
        tag.putInt("LaunchPhase", this.getLaunchPhase());
        tag.putInt("Countdown", this.getCountdown());
        tag.putInt("ChestCount", this.getChestCount());
    }
}
