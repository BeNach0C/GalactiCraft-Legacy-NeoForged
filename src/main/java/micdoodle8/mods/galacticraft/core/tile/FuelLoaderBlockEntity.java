/*
 * Copyright (c) 2024 Galacticraft
 * Licensed under the MIT license.
 *
 * See LICENSE.md for more information.
 */

package micdoodle8.mods.galacticraft.core.tile;

import micdoodle8.mods.galacticraft.core.GCFluids;
import micdoodle8.mods.galacticraft.core.GCItems;
import micdoodle8.mods.galacticraft.core.GCTags;
import micdoodle8.mods.galacticraft.core.inventory.FuelLoaderMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidActionResult;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidUtil;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class FuelLoaderBlockEntity extends AbstractMachineBlockEntity {
    public static final int CAPACITY = 25_000;
    public static final int ENERGY_PER_TICK = 30;
    public static final int TANK_CAPACITY = 12_000;
    public static final int TRANSFER_PER_TICK = 20;

    private final Supplier<? extends MenuType<?>> menuTypeSupplier;
    private final FluidTank fuelTank = new FluidTank(TANK_CAPACITY, fs -> fs.is(GCTags.Fluids.FUEL)) {
        @Override
        protected void onContentsChanged() {
            setChanged();
        }
    };
    private int clientFuelAmount;

    public FuelLoaderBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, Supplier<? extends MenuType<?>> menuType) {
        super(type, pos, state, 2, CAPACITY, 150, 0);
        this.menuTypeSupplier = menuType;
    }

    public MenuType<?> getMenuType() {
        return menuTypeSupplier.get();
    }

    public IFluidHandler getFluidHandler() {
        return fuelTank;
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
                return stack.is(GCItems.FUEL_CANISTER.get()) || stack.getCapability(Capabilities.FluidHandler.ITEM) != null;
            default:
                return false;
        }
    }

    @Override
    protected int getExtraDataCount() {
        return 1;
    }

    @Override
    protected int getExtraData(int index) {
        switch (index) {
            case 0:
                return getSyncedFuelAmount();
            default:
                return 0;
        }
    }

    @Override
    protected void setExtraData(int index, int value) {
        switch (index) {
            case 0:
                clientFuelAmount = value;
                break;
        }
    }

    public int getSyncedFuelAmount() {
        return level != null && level.isClientSide ? clientFuelAmount : fuelTank.getFluidAmount();
    }

    @Override
    public void serverTick() {
        if (level == null) return;

        dischargeBatterySlot(0, 150);

        ItemStack container = inventory.getStackInSlot(1);
        if (!container.isEmpty()) {
            if (container.is(GCItems.FUEL_CANISTER.get())) {
                if (fuelTank.getSpace() >= 1000) {
                    int filled = fuelTank.fill(new FluidStack(GCFluids.FUEL_STILL.get(), 1000), IFluidHandler.FluidAction.EXECUTE);
                    if (filled == 1000) {
                        inventory.setStackInSlot(1, new ItemStack(GCItems.EMPTY_LIQUID_CANISTER.get()));
                    }
                }
            } else {
                FluidActionResult res = FluidUtil.tryEmptyContainer(container, fuelTank, fuelTank.getSpace(), null, true);
                if (res.isSuccess()) {
                    inventory.setStackInSlot(1, res.getResult());
                }
            }
        }

        int totalTransferred = 0;
        if (fuelTank.getFluidAmount() > 0 && energyStorage.getEnergyStored() >= ENERGY_PER_TICK) {
            int budget = Math.min(TRANSFER_PER_TICK, fuelTank.getFluidAmount());
            for (Direction dir : Direction.values()) {
                if (budget <= 0) break;
                BlockPos targetPos = worldPosition.relative(dir);
                BlockEntity neighborBe = level.getBlockEntity(targetPos);
                if (neighborBe instanceof RefineryBlockEntity || neighborBe instanceof FuelLoaderBlockEntity) continue;
                IFluidHandler target = level.getCapability(Capabilities.FluidHandler.BLOCK, targetPos, dir.getOpposite());
                if (target != null) {
                    FluidStack simDrain = fuelTank.drain(budget, IFluidHandler.FluidAction.SIMULATE);
                    if (!simDrain.isEmpty()) {
                        int accepted = target.fill(simDrain, IFluidHandler.FluidAction.EXECUTE);
                        if (accepted > 0) {
                            fuelTank.drain(accepted, IFluidHandler.FluidAction.EXECUTE);
                            totalTransferred += accepted;
                            budget -= accepted;
                        }
                    }
                }
            }
            if (totalTransferred > 0) {
                energyStorage.extractInternal(ENERGY_PER_TICK, false);
            }
        }
        setLit(totalTransferred > 0);
    }

    @Override
    public void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("FuelTank", fuelTank.writeToNBT(registries, new CompoundTag()));
    }

    @Override
    public void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        fuelTank.readFromNBT(registries, tag.getCompound("FuelTank"));
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new FuelLoaderMenu(containerId, playerInventory, this);
    }
}