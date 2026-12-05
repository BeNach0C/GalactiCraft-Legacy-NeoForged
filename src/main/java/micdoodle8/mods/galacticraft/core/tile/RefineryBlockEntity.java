/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.tile;

import micdoodle8.mods.galacticraft.core.GCFluids;
import micdoodle8.mods.galacticraft.core.GCItems;
import micdoodle8.mods.galacticraft.core.GCTags;
import micdoodle8.mods.galacticraft.core.inventory.RefineryMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidActionResult;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidUtil;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;
import net.neoforged.neoforge.items.SlotItemHandler;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class RefineryBlockEntity extends AbstractMachineBlockEntity {
    private static final int CAPACITY = 30_000;
    private static final int ENERGY_PER_TICK = 60;
    private static final int TANK_CAPACITY = 24_000;

    private final Supplier<? extends MenuType<?>> menuTypeSupplier;
    private final FluidTank oilTank = new FluidTank(TANK_CAPACITY, fs -> fs.is(GCTags.Fluids.OIL)) {
        @Override
        protected void onContentsChanged() {
            setChanged();
        }
    };
    private final FluidTank fuelTank = new FluidTank(TANK_CAPACITY, fs -> fs.is(GCTags.Fluids.FUEL)) {
        @Override
        protected void onContentsChanged() {
            setChanged();
        }
    };
    private int clientOilAmount, clientFuelAmount;
    private final IFluidHandler fluidHandler = new CombinedFluidHandler();

    public RefineryBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, Supplier<? extends MenuType<?>> menuType) {
        super(type, pos, state, 3, CAPACITY, 150, 0);
        this.menuTypeSupplier = menuType;
    }

    public MenuType<?> getMenuType() {
        return menuTypeSupplier.get();
    }

    public IFluidHandler getFluidHandler() {
        return fluidHandler;
    }

    public FluidTank getOilTank() {
        return oilTank;
    }

    public FluidTank getFuelTank() {
        return fuelTank;
    }

    @Override
    protected boolean isItemValid(int slot, ItemStack stack) {
        switch (slot) {
            case 0:
                return isEnergyItem(stack);
            case 1:
                return stack.is(GCItems.OIL_CANISTER.get()) || stack.getCapability(Capabilities.FluidHandler.ITEM) != null;
            case 2:
                return stack.is(GCItems.EMPTY_LIQUID_CANISTER.get()) || stack.getCapability(Capabilities.FluidHandler.ITEM) != null;
            default:
                return false;
        }
    }

    @Override
    protected int getExtraDataCount() {
        return 2;
    }

    @Override
    protected int getExtraData(int extraIndex) {
        return switch (extraIndex) {
            case 0 -> getSyncedOilAmount();
            case 1 -> getSyncedFuelAmount();
            default -> 0;
        };
    }

    @Override
    protected void setExtraData(int extraIndex, int value) {
        switch (extraIndex) {
            case 0 -> clientOilAmount = value;
            case 1 -> clientFuelAmount = value;
        }
    }

    public int getSyncedOilAmount() {
        return level != null && level.isClientSide ? clientOilAmount : oilTank.getFluidAmount();
    }

    public int getSyncedFuelAmount() {
        return level != null && level.isClientSide ? clientFuelAmount : fuelTank.getFluidAmount();
    }

    private void processItemContainers() {
        // Slot 1 (oil input)
        ItemStack oilItem = inventory.getStackInSlot(1);
        if (!oilItem.isEmpty()) {
            if (oilItem.is(GCItems.OIL_CANISTER.get())) {
                if (oilTank.getSpace() >= 1000) {
                    int filled = oilTank.fill(new FluidStack(GCFluids.OIL_STILL.get(), 1000), IFluidHandler.FluidAction.EXECUTE);
                    if (filled == 1000) {
                        inventory.setStackInSlot(1, new ItemStack(GCItems.EMPTY_LIQUID_CANISTER.get()));
                    }
                }
            } else {
                FluidActionResult res = FluidUtil.tryEmptyContainer(oilItem, oilTank, oilTank.getSpace(), null, true);
                if (res.isSuccess()) {
                    inventory.setStackInSlot(1, res.getResult());
                }
            }
        }

        // Slot 2 (fuel output)
        ItemStack fuelItem = inventory.getStackInSlot(2);
        if (!fuelItem.isEmpty() && fuelTank.getFluidAmount() > 0) {
            if (fuelItem.is(GCItems.EMPTY_LIQUID_CANISTER.get())) {
                if (fuelTank.getFluidAmount() >= 1000) {
                    FluidStack drained = fuelTank.drain(1000, IFluidHandler.FluidAction.EXECUTE);
                    if (drained.getAmount() == 1000) {
                        fuelItem.shrink(1);
                        if (fuelItem.isEmpty()) {
                            inventory.setStackInSlot(2, new ItemStack(GCItems.FUEL_CANISTER.get()));
                        } else {
                            // If stacked, only convert when slot becomes free
                            fuelTank.fill(drained, IFluidHandler.FluidAction.EXECUTE);
                            fuelItem.grow(1);
                        }
                    }
                }
            } else {
                FluidActionResult res = FluidUtil.tryFillContainer(fuelItem, fuelTank, fuelTank.getFluidAmount(), null, true);
                if (res.isSuccess()) {
                    inventory.setStackInSlot(2, res.getResult());
                }
            }
        }
    }

    @Override
    public void serverTick() {
        if (level == null) return;
        dischargeBatterySlot(0, 150);
        processItemContainers();
        boolean canRefine = energyStorage.getEnergyStored() >= ENERGY_PER_TICK
                && oilTank.getFluidAmount() >= 1
                && fuelTank.getSpace() >= 1;
        if (canRefine) {
            energyStorage.extractInternal(ENERGY_PER_TICK, false);
            maxProcessTicks = 2;
            processTicks++;
            if (processTicks >= 2) {
                processTicks = 0;
                FluidStack drained = oilTank.drain(1, IFluidHandler.FluidAction.EXECUTE);
                if (!drained.isEmpty()) {
                    fuelTank.fill(new FluidStack(GCFluids.FUEL_STILL.get(), drained.getAmount()), IFluidHandler.FluidAction.EXECUTE);
                }
            }
            setLit(true);
        } else {
            processTicks = 0;
            maxProcessTicks = 0;
            setLit(false);
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("OilTank", oilTank.writeToNBT(registries, new CompoundTag()));
        tag.put("FuelTank", fuelTank.writeToNBT(registries, new CompoundTag()));
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        oilTank.readFromNBT(registries, tag.getCompound("OilTank"));
        fuelTank.readFromNBT(registries, tag.getCompound("FuelTank"));
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new RefineryMenu(containerId, playerInventory, this);
    }

    private class CombinedFluidHandler implements IFluidHandler {
        @Override
        public int getTanks() {
            return 2;
        }

        @Override
        public FluidStack getFluidInTank(int tank) {
            return switch (tank) {
                case 0 -> oilTank.getFluid();
                case 1 -> fuelTank.getFluid();
                default -> FluidStack.EMPTY;
            };
        }

        @Override
        public int getTankCapacity(int tank) {
            return switch (tank) {
                case 0 -> oilTank.getCapacity();
                case 1 -> fuelTank.getCapacity();
                default -> 0;
            };
        }

        @Override
        public boolean isFluidValid(int tank, FluidStack stack) {
            return switch (tank) {
                case 0 -> oilTank.isFluidValid(stack);
                case 1 -> fuelTank.isFluidValid(stack);
                default -> false;
            };
        }

        @Override
        public int fill(FluidStack resource, FluidAction action) {
            // Fill only oil tank if the fluid is oil
            if (resource.is(GCTags.Fluids.OIL)) {
                return oilTank.fill(resource, action);
            }
            return 0;
        }

        @Override
        public FluidStack drain(FluidStack resource, FluidAction action) {
            // Drain only fuel tank if the fluid is fuel
            if (resource.is(GCTags.Fluids.FUEL)) {
                return fuelTank.drain(resource, action);
            }
            return FluidStack.EMPTY;
        }

        @Override
        public FluidStack drain(int maxDrain, FluidAction action) {
            // Drain only from fuel tank
            return fuelTank.drain(maxDrain, action);
        }
    }
}