/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.entities;

import micdoodle8.mods.galacticraft.core.GCDataComponents;
import micdoodle8.mods.galacticraft.core.entities.IFuelableVehicle;
import micdoodle8.mods.galacticraft.core.entities.Tier1RocketEntity;
import micdoodle8.mods.galacticraft.planets.mars.MarsItems;
import net.minecraft.core.NonNullList;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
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

/**
 * Uncrewed Automatic Cargo Rocket: 27-slot cargo hold, 1500 mB fuel, redstone or sneak-launchable.
 */
public class CargoRocketEntity extends Entity implements IFuelableVehicle {
    public static final int MAX_FUEL = 1500;

    private static final EntityDataAccessor<Integer> DATA_FUEL =
            SynchedEntityData.defineId(CargoRocketEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_LAUNCH_PHASE =
            SynchedEntityData.defineId(CargoRocketEntity.class, EntityDataSerializers.INT);

    private final SimpleContainer cargo = new SimpleContainer(27);

    public CargoRocketEntity(EntityType<?> type, Level level) {
        super(type, level);
        this.blocksBuilding = true;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DATA_FUEL, 0);
        builder.define(DATA_LAUNCH_PHASE, Tier1RocketEntity.PHASE_IDLE);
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

    @Override
    public boolean triggerLaunch() {
        if (this.entityData.get(DATA_LAUNCH_PHASE) == Tier1RocketEntity.PHASE_IDLE && this.getFuelStored() > 0) {
            this.entityData.set(DATA_LAUNCH_PHASE, Tier1RocketEntity.PHASE_LAUNCHED);
            return true;
        }
        return false;
    }

    @Override
    public boolean isPickable() {
        return true;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.entityData.get(DATA_LAUNCH_PHASE) == Tier1RocketEntity.PHASE_LAUNCHED) {
            double vy = Math.min(2.0, this.getDeltaMovement().y + 0.05);
            this.setDeltaMovement(0.0, vy, 0.0);
            this.move(MoverType.SELF, this.getDeltaMovement());
            if (this.level().isClientSide) {
                this.level().addParticle(ParticleTypes.FLAME, this.getX(), this.getY() - 0.2, this.getZ(), 0.0, -0.3, 0.0);
            } else if (this.getY() >= Tier1RocketEntity.SPACE_Y) {
                this.discard();
            }
        } else if (!this.onGround()) {
            this.move(MoverType.SELF, new Vec3(0.0, -0.08, 0.0));
        }
    }

    @Override
    public InteractionResult interact(Player player, InteractionHand hand) {
        if (!this.level().isClientSide) {
            if (player.isShiftKeyDown()) {
                if (!this.triggerLaunch()) {
                    player.displayClientMessage(Component.literal("Cargo Rocket needs fuel to launch."), true);
                }
            } else {
                player.openMenu(new SimpleMenuProvider(
                        (id, inv, p) -> ChestMenu.threeRows(id, inv, this.cargo),
                        Component.translatable("entity.galacticraftplanets.cargo_rocket")));
            }
        }
        return InteractionResult.sidedSuccess(this.level().isClientSide);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (!this.level().isClientSide && !this.isRemoved()) {
            Containers.dropContents(this.level(), this.blockPosition(), this.cargo);
            ItemStack drop = new ItemStack(MarsItems.CARGO_ROCKET.get());
            drop.set(GCDataComponents.FUEL.get(), this.getFuelStored());
            this.spawnAtLocation(drop);
            this.discard();
            return true;
        }
        return false;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        this.setFuelStored(tag.getInt("Fuel"));
        this.entityData.set(DATA_LAUNCH_PHASE, tag.getInt("LaunchPhase"));
        NonNullList<ItemStack> items = NonNullList.withSize(this.cargo.getContainerSize(), ItemStack.EMPTY);
        ContainerHelper.loadAllItems(tag, items, this.registryAccess());
        for (int i = 0; i < items.size(); i++) {
            this.cargo.setItem(i, items.get(i));
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putInt("Fuel", this.getFuelStored());
        tag.putInt("LaunchPhase", this.entityData.get(DATA_LAUNCH_PHASE));
        NonNullList<ItemStack> items = NonNullList.withSize(this.cargo.getContainerSize(), ItemStack.EMPTY);
        for (int i = 0; i < items.size(); i++) {
            items.set(i, this.cargo.getItem(i));
        }
        ContainerHelper.saveAllItems(tag, items, this.registryAccess());
    }
}
