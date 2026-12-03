/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.tile;

import micdoodle8.mods.galacticraft.core.blocks.machines.AbstractMachineBlock;
import micdoodle8.mods.galacticraft.core.energy.GCEnergyStorage;
import micdoodle8.mods.galacticraft.core.inventory.EnergyStorageMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.SlotItemHandler;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class EnergyStorageModuleBlockEntity extends AbstractMachineBlockEntity {
    public static final int TIER1_CAPACITY = 500_000;
    public static final int TIER1_MAX_TRANSFER = 300;
    public static final int TIER2_CAPACITY = 2_500_000;
    public static final int TIER2_MAX_TRANSFER = 1_800;

    private final Supplier<? extends MenuType<?>> menuTypeSupplier;
    private final int tier;
    private final int maxTransfer;

    public EnergyStorageModuleBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, Supplier<? extends MenuType<?>> menuType, int tier) {
        super(type, pos, state, 2, 
              (tier >= 2) ? TIER2_CAPACITY : TIER1_CAPACITY,
              (tier >= 2) ? TIER2_MAX_TRANSFER : TIER1_MAX_TRANSFER,
              (tier >= 2) ? TIER2_MAX_TRANSFER : TIER1_MAX_TRANSFER);
        this.menuTypeSupplier = menuType;
        this.tier = tier;
        this.maxTransfer = (tier >= 2) ? TIER2_MAX_TRANSFER : TIER1_MAX_TRANSFER;
    }

    public MenuType<?> getMenuType() {
        return menuTypeSupplier.get();
    }

    public int getTier() {
        return tier;
    }

    @Override
    protected boolean isItemValid(int slot, ItemStack stack) {
        return (slot == 0 || slot == 1) && isEnergyItem(stack);
    }

    @Override
    public void serverTick() {
        if (level == null) return;
        dischargeBatterySlot(1, maxTransfer);
        chargeBatterySlot(0, maxTransfer);
        pushEnergyToNeighbors(maxTransfer);
        setLit(energyStorage.getEnergyStored() > 0);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("Tier", tier);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        // Note: tier is final, so we don't reassign it here
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new EnergyStorageMenu(containerId, playerInventory, this);
    }
}