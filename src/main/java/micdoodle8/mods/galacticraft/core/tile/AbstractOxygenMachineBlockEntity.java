/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.tile;

import micdoodle8.mods.galacticraft.core.GCDataComponents;
import micdoodle8.mods.galacticraft.core.GCFluids;
import micdoodle8.mods.galacticraft.core.GCTags;
import micdoodle8.mods.galacticraft.core.items.InfiniteOxygenCanisterItem;
import micdoodle8.mods.galacticraft.core.items.OxygenTankItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;

/**
 * Shared base class for Oxygen machines storing gJ energy plus an Oxygen gas {@link FluidTank}
 * synced cleanly in 32-bit halves through {@link AbstractMachineBlockEntity}'s extra {@code ContainerData} slots.
 */
public abstract class AbstractOxygenMachineBlockEntity extends AbstractMachineBlockEntity {
    protected final FluidTank oxygenTank;
    private int syncedMaxOxygen;
    private int clientOxygen;

    protected AbstractOxygenMachineBlockEntity(
            BlockEntityType<?> type,
            BlockPos pos,
            BlockState state,
            int inventorySize,
            int energyCapacity,
            int maxEnergyReceive,
            int maxEnergyExtract,
            int oxygenCapacity) {
        super(type, pos, state, inventorySize, energyCapacity, maxEnergyReceive, maxEnergyExtract);
        this.syncedMaxOxygen = oxygenCapacity;
        this.oxygenTank = new FluidTank(oxygenCapacity, fs -> fs.is(GCTags.Fluids.OXYGEN)) {
            @Override
            protected void onContentsChanged() {
                setChanged();
            }
        };
    }

    public FluidTank getOxygenTank() {
        return oxygenTank;
    }

    public IFluidHandler getFluidHandler() {
        return oxygenTank;
    }

    @Override
    protected final int getExtraDataCount() {
        return 4 + getOxygenExtraDataCount();
    }

    @Override
    protected final int getExtraData(int extraIndex) {
        int stored = oxygenTank.getFluidAmount();
        return switch (extraIndex) {
            case 0 -> stored & 0xFFFF;
            case 1 -> (stored >>> 16) & 0xFFFF;
            case 2 -> syncedMaxOxygen & 0xFFFF;
            case 3 -> (syncedMaxOxygen >>> 16) & 0xFFFF;
            default -> getOxygenExtraData(extraIndex - 4);
        };
    }

    @Override
    protected final void setExtraData(int extraIndex, int value) {
        switch (extraIndex) {
            case 0 -> {
                clientOxygen = (clientOxygen & 0xFFFF0000) | (value & 0xFFFF);
                applyClientOxygen(clientOxygen);
            }
            case 1 -> {
                clientOxygen = (clientOxygen & 0x0000FFFF) | ((value & 0xFFFF) << 16);
                applyClientOxygen(clientOxygen);
            }
            case 2 -> syncedMaxOxygen = (syncedMaxOxygen & 0xFFFF0000) | (value & 0xFFFF);
            case 3 -> syncedMaxOxygen = (syncedMaxOxygen & 0x0000FFFF) | ((value & 0xFFFF) << 16);
            default -> setOxygenExtraData(extraIndex - 4, value);
        }
    }

    private void applyClientOxygen(int amount) {
        if (amount <= 0) {
            oxygenTank.setFluid(FluidStack.EMPTY);
        } else {
            oxygenTank.setFluid(new FluidStack(GCFluids.OXYGEN_GAS.get(), Math.min(amount, oxygenTank.getCapacity())));
        }
    }

    protected int getOxygenExtraDataCount() {
        return 0;
    }

    protected int getOxygenExtraData(int index) {
        return 0;
    }

    protected void setOxygenExtraData(int index, int value) {
    }

    protected int addOxygenInternal(int amount) {
        if (amount <= 0 || oxygenTank.getSpace() <= 0) {
            return 0;
        }
        return oxygenTank.fill(new FluidStack(GCFluids.OXYGEN_GAS.get(), amount), IFluidHandler.FluidAction.EXECUTE);
    }

    protected int drainOxygenInternal(int amount) {
        if (amount <= 0 || oxygenTank.getFluidAmount() <= 0) {
            return 0;
        }
        return oxygenTank.drain(amount, IFluidHandler.FluidAction.EXECUTE).getAmount();
    }

    protected void drainOxygenItemSlot(int slot, int maxPerTick) {
        if (oxygenTank.getSpace() <= 0) {
            return;
        }
        ItemStack stack = inventory.getStackInSlot(slot);
        if (stack.isEmpty()) {
            return;
        }
        int room = Math.min(maxPerTick, oxygenTank.getSpace());
        if (stack.getItem() instanceof InfiniteOxygenCanisterItem) {
            addOxygenInternal(room);
            return;
        }
        if (stack.getItem() instanceof OxygenTankItem tankItem) {
            int stored = tankItem.getOxygenStored(stack);
            int toDrain = Math.min(room, stored);
            if (toDrain > 0) {
                stack.set(GCDataComponents.OXYGEN.get(), stored - toDrain);
                addOxygenInternal(toDrain);
                setChanged();
            }
        }
    }

    protected void fillOxygenItemSlot(int slot, int maxPerTick) {
        if (oxygenTank.getFluidAmount() <= 0) {
            return;
        }
        ItemStack stack = inventory.getStackInSlot(slot);
        if (stack.isEmpty() || !(stack.getItem() instanceof OxygenTankItem tankItem)) {
            return;
        }
        int stored = tankItem.getOxygenStored(stack);
        int space = tankItem.getMaxOxygen() - stored;
        int toFill = Math.min(Math.min(maxPerTick, oxygenTank.getFluidAmount()), space);
        if (toFill > 0 && drainOxygenInternal(toFill) == toFill) {
            stack.set(GCDataComponents.OXYGEN.get(), stored + toFill);
            setChanged();
        }
    }

    protected void pushOxygenToNeighbors(int maxPerTick) {
        if (level == null || level.isClientSide || oxygenTank.getFluidAmount() <= 0) {
            return;
        }
        int remaining = Math.min(maxPerTick, oxygenTank.getFluidAmount());
        for (Direction dir : Direction.values()) {
            if (remaining <= 0) {
                break;
            }
            BlockPos neighborPos = worldPosition.relative(dir);
            var neighborBe = level.getBlockEntity(neighborPos);
            if (neighborBe instanceof OxygenPipeBlockEntity || neighborBe instanceof AbstractOxygenMachineBlockEntity) {
                continue;
            }
            IFluidHandler target = level.getCapability(Capabilities.FluidHandler.BLOCK, neighborPos, dir.getOpposite());
            if (target != null) {
                FluidStack offer = new FluidStack(GCFluids.OXYGEN_GAS.get(), remaining);
                int accepted = target.fill(offer, IFluidHandler.FluidAction.EXECUTE);
                if (accepted > 0) {
                    drainOxygenInternal(accepted);
                    remaining -= accepted;
                }
            }
        }
    }

    protected static boolean isOxygenSupplyItem(ItemStack stack) {
        return !stack.isEmpty() && (stack.getItem() instanceof OxygenTankItem || stack.getItem() instanceof InfiniteOxygenCanisterItem);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("OxygenTank", oxygenTank.writeToNBT(registries, new CompoundTag()));
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("OxygenTank")) {
            oxygenTank.readFromNBT(registries, tag.getCompound("OxygenTank"));
        }
    }
}
