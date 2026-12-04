/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.tile;

import micdoodle8.mods.galacticraft.core.blocks.machines.AbstractMachineBlock;
import micdoodle8.mods.galacticraft.core.energy.GCEnergyStorage;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;

public abstract class AbstractMachineBlockEntity extends BlockEntity implements MenuProvider {
    protected final GCEnergyStorage energyStorage;
    protected final ItemStackHandler inventory;
    protected int processTicks;
    protected int maxProcessTicks;
    private int syncedMaxEnergy;

    protected final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            int energy = energyStorage.getEnergyStored();
            int maxEnergy = syncedMaxEnergy;
            return switch (index) {
                case 0 -> energy & 0xFFFF;
                case 1 -> (energy >>> 16) & 0xFFFF;
                case 2 -> maxEnergy & 0xFFFF;
                case 3 -> (maxEnergy >>> 16) & 0xFFFF;
                case 4 -> processTicks;
                case 5 -> maxProcessTicks;
                default -> getExtraData(index - 6);
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> energyStorage.setEnergy((energyStorage.getEnergyStored() & 0xFFFF0000) | (value & 0xFFFF));
                case 1 -> energyStorage.setEnergy((energyStorage.getEnergyStored() & 0x0000FFFF) | ((value & 0xFFFF) << 16));
                case 2 -> syncedMaxEnergy = (syncedMaxEnergy & 0xFFFF0000) | (value & 0xFFFF);
                case 3 -> syncedMaxEnergy = (syncedMaxEnergy & 0x0000FFFF) | ((value & 0xFFFF) << 16);
                case 4 -> processTicks = value;
                case 5 -> maxProcessTicks = value;
                default -> setExtraData(index - 6, value);
            }
        }

        @Override
        public int getCount() {
            return 6 + getExtraDataCount();
        }
    };

    protected AbstractMachineBlockEntity(
            BlockEntityType<?> type,
            BlockPos pos,
            BlockState state,
            int inventorySize,
            int energyCapacity,
            int maxReceive,
            int maxExtract) {
        super(type, pos, state);
        this.syncedMaxEnergy = energyCapacity;
        this.energyStorage = new GCEnergyStorage(energyCapacity, maxReceive, maxExtract, this::setChanged);
        this.inventory = new ItemStackHandler(inventorySize) {
            @Override
            protected void onContentsChanged(int slot) {
                setChanged();
            }

            @Override
            public boolean isItemValid(int slot, ItemStack stack) {
                return AbstractMachineBlockEntity.this.isItemValid(slot, stack);
            }
        };
    }

    public abstract void serverTick();

    protected boolean isItemValid(int slot, ItemStack stack) {
        return true;
    }

    protected int getExtraDataCount() {
        return 0;
    }

    protected int getExtraData(int extraIndex) {
        return 0;
    }

    protected void setExtraData(int extraIndex, int value) {
    }

    public GCEnergyStorage getEnergyStorage() {
        return energyStorage;
    }

    public ItemStackHandler getInventory() {
        return inventory;
    }

    public ContainerData getContainerData() {
        return data;
    }

    protected void setLit(boolean lit) {
        if (level != null && !level.isClientSide && getBlockState().hasProperty(AbstractMachineBlock.LIT)) {
            if (getBlockState().getValue(AbstractMachineBlock.LIT) != lit) {
                level.setBlock(worldPosition, getBlockState().setValue(AbstractMachineBlock.LIT, lit), Block.UPDATE_CLIENTS);
            }
        }
    }

    protected void dischargeBatterySlot(int slot, int maxPerTick) {
        ItemStack stack = inventory.getStackInSlot(slot);
        if (stack.isEmpty() || energyStorage.getEnergyStored() >= energyStorage.getMaxEnergyStored()) {
            return;
        }
        IEnergyStorage itemEnergy = stack.getCapability(Capabilities.EnergyStorage.ITEM);
        if (itemEnergy != null && itemEnergy.canExtract()) {
            int space = energyStorage.getMaxEnergyStored() - energyStorage.getEnergyStored();
            int extracted = itemEnergy.extractEnergy(Math.min(maxPerTick, space), false);
            if (extracted > 0) {
                energyStorage.receiveInternal(extracted, false);
            }
        }
    }

    protected void chargeBatterySlot(int slot, int maxPerTick) {
        ItemStack stack = inventory.getStackInSlot(slot);
        if (stack.isEmpty() || energyStorage.getEnergyStored() <= 0) {
            return;
        }
        IEnergyStorage itemEnergy = stack.getCapability(Capabilities.EnergyStorage.ITEM);
        if (itemEnergy != null && itemEnergy.canReceive()) {
            int available = Math.min(maxPerTick, energyStorage.getEnergyStored());
            int accepted = itemEnergy.receiveEnergy(available, false);
            if (accepted > 0) {
                energyStorage.extractInternal(accepted, false);
            }
        }
    }

    protected void pushEnergyToNeighbors(int maxPerTick) {
        if (level == null || level.isClientSide || energyStorage.getEnergyStored() <= 0) {
            return;
        }
        for (Direction dir : Direction.values()) {
            if (energyStorage.getEnergyStored() <= 0) {
                break;
            }
            BlockPos neighborPos = worldPosition.relative(dir);
            BlockEntity neighborBe = level.getBlockEntity(neighborPos);
            if (neighborBe instanceof AluminumWireBlockEntity || neighborBe instanceof AbstractMachineBlockEntity) {
                continue;
            }
            IEnergyStorage neighbor = level.getCapability(Capabilities.EnergyStorage.BLOCK, neighborPos, dir.getOpposite());
            if (neighbor != null && neighbor.canReceive()) {
                int toSend = Math.min(maxPerTick, energyStorage.getEnergyStored());
                int accepted = neighbor.receiveEnergy(toSend, false);
                if (accepted > 0) {
                    energyStorage.extractInternal(accepted, false);
                }
            }
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        energyStorage.save(tag);
        tag.put("Inventory", inventory.serializeNBT(registries));
        tag.putInt("ProcessTicks", processTicks);
        tag.putInt("MaxProcessTicks", maxProcessTicks);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        energyStorage.load(tag);
        if (tag.contains("Inventory")) {
            inventory.deserializeNBT(registries, tag.getCompound("Inventory"));
        }
        processTicks = tag.getInt("ProcessTicks");
        maxProcessTicks = tag.getInt("MaxProcessTicks");
    }

    @Override
    public Component getDisplayName() {
        return getBlockState().getBlock().getName();
    }

    protected static boolean isEnergyItem(@Nullable ItemStack stack) {
        return stack != null && !stack.isEmpty() && stack.getCapability(Capabilities.EnergyStorage.ITEM) != null;
    }
}
