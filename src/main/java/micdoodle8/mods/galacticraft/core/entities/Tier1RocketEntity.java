/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.entities;

import micdoodle8.mods.galacticraft.core.GCAttachments;
import micdoodle8.mods.galacticraft.core.GCDataComponents;
import micdoodle8.mods.galacticraft.core.GCItems;
import micdoodle8.mods.galacticraft.core.advancement.GCTriggers;
import micdoodle8.mods.galacticraft.core.network.GCNetwork;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

/**
 * Legacy Tier 1 Rocket: 1000 mB fuel tank, 400-tick countdown, ascends to Y>=320 to open Celestial Selection.
 */
public class Tier1RocketEntity extends Entity implements IFuelableVehicle {
    public static final int MAX_FUEL = 1000;
    public static final int COUNTDOWN_TICKS = 400;
    public static final int PHASE_IDLE = 0;
    public static final int PHASE_IGNITED = 1;
    public static final int PHASE_LAUNCHED = 2;
    public static final double SPACE_Y = 320.0;

    private static final EntityDataAccessor<Integer> DATA_FUEL =
            SynchedEntityData.defineId(Tier1RocketEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_LAUNCH_PHASE =
            SynchedEntityData.defineId(Tier1RocketEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_COUNTDOWN =
            SynchedEntityData.defineId(Tier1RocketEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_CHEST_COUNT =
            SynchedEntityData.defineId(Tier1RocketEntity.class, EntityDataSerializers.INT);

    private final SimpleContainer cargo = new SimpleContainer(27);
    private int fuelTickCounter = 0;

    public Tier1RocketEntity(EntityType<?> type, Level level) {
        super(type, level);
        this.blocksBuilding = true;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DATA_FUEL, 0);
        builder.define(DATA_LAUNCH_PHASE, PHASE_IDLE);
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
    public boolean isPickable() {
        return true;
    }

    @Override
    public Vec3 getPassengerRidingPosition(Entity passenger) {
        return this.position().add(0.0, 1.25, 0.0);
    }

    public void startLaunchCountdown() {
        if (this.getLaunchPhase() != PHASE_IDLE) {
            return;
        }
        boolean creativeRider = this.getFirstPassenger() instanceof Player player && player.isCreative();
        if (this.getFuelStored() <= 0 && !creativeRider) {
            if (this.getFirstPassenger() instanceof Player player) {
                player.displayClientMessage(
                        Component.literal("§cCannot launch: Rocket has no fuel! Fill it with a Fuel Loader."), true);
            }
            return;
        }
        if (this.getFirstPassenger() instanceof Player player && !creativeRider) {
            if (!player.getData(GCAttachments.PLAYER_GEAR.get()).hasMaskAndGear()) {
                player.displayClientMessage(
                        Component.literal("§eWarning: No Oxygen Mask/Gear equipped! Sneak to cancel takeoff."), false);
            }
        }
        this.setLaunchPhase(PHASE_IGNITED);
        this.setCountdown(COUNTDOWN_TICKS);
    }

    public void openInventory(ServerPlayer player) {
        player.openMenu(new SimpleMenuProvider(
                (id, inv, p) -> ChestMenu.threeRows(id, inv, cargo),
                Component.literal("Rocket Cargo (" + getFuelStored() + " / " + MAX_FUEL + " mB Fuel)")));
    }

    @Override
    public boolean canLaunch() {
        return this.getLaunchPhase() == PHASE_IDLE;
    }

    @Override
    public boolean triggerLaunch() {
        this.startLaunchCountdown();
        return this.getLaunchPhase() == PHASE_IGNITED;
    }

    @Override
    public void tick() {
        super.tick();

        int phase = this.getLaunchPhase();
        if (phase == PHASE_IDLE) {
            if (!this.onGround()) {
                this.move(MoverType.SELF, new Vec3(0.0, -0.08, 0.0));
            } else {
                this.setDeltaMovement(Vec3.ZERO);
            }
            return;
        }

        if (this.level().isClientSide) {
            for (int i = 0; i < 3; i++) {
                double ox = (this.random.nextDouble() - 0.5) * 0.5;
                double oz = (this.random.nextDouble() - 0.5) * 0.5;
                this.level().addParticle(ParticleTypes.FLAME, this.getX() + ox, this.getY() - 0.2, this.getZ() + oz, 0.0, -0.3, 0.0);
                this.level().addParticle(ParticleTypes.LARGE_SMOKE, this.getX() + ox, this.getY() - 0.4, this.getZ() + oz, 0.0, -0.15, 0.0);
            }
        }

        if (phase == PHASE_IGNITED) {
            if (!this.level().isClientSide) {
                if (!this.isVehicle()) {
                    // Dismounting during countdown cancels takeoff
                    this.setLaunchPhase(PHASE_IDLE);
                    this.setCountdown(COUNTDOWN_TICKS);
                    return;
                }
                int next = this.getCountdown() - 1;
                this.setCountdown(next);
                if (next <= 0) {
                    this.setLaunchPhase(PHASE_LAUNCHED);
                    if (this.getFirstPassenger() instanceof ServerPlayer serverPlayer) {
                        GCTriggers.LAUNCH_ROCKET.get().trigger(serverPlayer);
                    }
                }
            }
            return;
        }

        if (phase == PHASE_LAUNCHED) {
            double vy = Math.min(2.0, this.getDeltaMovement().y + 0.05);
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

                if (this.getY() >= SPACE_Y) {
                    if (this.getFirstPassenger() instanceof ServerPlayer serverPlayer) {
                        ItemStack stack = this.buildDropStack();
                        serverPlayer.stopRiding();
                        serverPlayer.getInventory().placeItemBackInInventory(stack);
                        GCNetwork.syncStationsToPlayer(serverPlayer);
                        PacketDistributor.sendToPlayer(serverPlayer, new GCNetwork.OpenCelestialScreenPayload(1));
                    }
                    this.discard();
                }
            }
        }
    }

    private ItemStack buildDropStack() {
        ItemStack stack = new ItemStack(GCItems.ROCKET_T1.get());
        stack.set(GCDataComponents.FUEL.get(), this.getFuelStored());
        stack.set(GCDataComponents.CHEST_COUNT.get(), this.getChestCount());
        return stack;
    }

    @Override
    public InteractionResult interact(Player player, InteractionHand hand) {
        if (!this.level().isClientSide && !this.isVehicle()
                && (this.getLaunchPhase() == PHASE_IDLE || this.getLaunchPhase() == PHASE_IGNITED)) {
            player.startRiding(this);
        }
        return InteractionResult.sidedSuccess(this.level().isClientSide);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (!this.level().isClientSide && !this.isRemoved() && this.getLaunchPhase() == PHASE_IDLE) {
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
        ContainerHelper.loadAllItems(tag, this.cargo.getItems(), this.registryAccess());
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putInt("Fuel", this.getFuelStored());
        tag.putInt("LaunchPhase", this.getLaunchPhase());
        tag.putInt("Countdown", this.getCountdown());
        tag.putInt("ChestCount", this.getChestCount());
        ContainerHelper.saveAllItems(tag, this.cargo.getItems(), this.registryAccess());
    }
}
