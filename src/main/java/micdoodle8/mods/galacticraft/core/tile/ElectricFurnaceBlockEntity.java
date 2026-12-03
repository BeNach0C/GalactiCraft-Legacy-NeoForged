/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.tile;

import micdoodle8.mods.galacticraft.core.blocks.machines.AbstractMachineBlock;
import micdoodle8.mods.galacticraft.core.inventory.ElectricFurnaceMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.items.SlotItemHandler;
import net.neoforged.neoforge.items.wrapper.InvWrapper;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.function.Supplier;

public class ElectricFurnaceBlockEntity extends AbstractMachineBlockEntity {
    private static final int CAPACITY = 25_000;
    private static final int T1_ENERGY_PER_TICK = 45;
    private static final int T1_PROCESS_TIME = 130;
    private static final int T2_ENERGY_PER_TICK = 60;
    private static final int T2_PROCESS_TIME = 100;

    private final Supplier<? extends MenuType<?>> menuTypeSupplier;
    private final boolean arc;
    private final int energyPerTick;
    private final int baseProcessTime;

    public ElectricFurnaceBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, Supplier<? extends MenuType<?>> menuType, boolean arc) {
        super(type, pos, state, 4, CAPACITY, 150, 0);
        this.menuTypeSupplier = menuType;
        this.arc = arc;
        this.energyPerTick = arc ? T2_ENERGY_PER_TICK : T1_ENERGY_PER_TICK;
        this.baseProcessTime = arc ? T2_PROCESS_TIME : T1_PROCESS_TIME;
    }

    public MenuType<?> getMenuType() {
        return menuTypeSupplier.get();
    }

    public boolean isArc() {
        return arc;
    }

    @Override
    protected boolean isItemValid(int slot, ItemStack stack) {
        switch (slot) {
            case 0:
                return isEnergyItem(stack);
            case 1:
                return true;
            default:
                return false;
        }
    }

    private ItemStack findSmeltingOutput(ItemStack input) {
        if (level == null || input.isEmpty()) {
            return ItemStack.EMPTY;
        }
        var singleInput = new net.minecraft.world.item.crafting.SingleRecipeInput(input);
        Optional<RecipeHolder<SmeltingRecipe>> holder = level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, singleInput, level);
        if (holder.isEmpty()) {
            return ItemStack.EMPTY;
        }
        ItemStack result = holder.get().value().assemble(singleInput, level.registryAccess());
        if (result.isEmpty()) {
            return ItemStack.EMPTY;
        }
        if (arc && input.is(Tags.Items.ORES)) {
            result.setCount(Math.min(result.getMaxStackSize() * 2, result.getCount() * 2));
        }
        return result;
    }

    private boolean canFitOutput(ItemStack result) {
        int remaining = result.getCount();
        remaining = insertRoom(2, result, remaining);
        if (remaining > 0 && arc) {
            remaining = insertRoom(3, result, remaining);
        }
        return remaining == 0;
    }

    private int insertRoom(int slot, ItemStack template, int count) {
        ItemStack existing = inventory.getStackInSlot(slot);
        if (existing.isEmpty()) {
            return Math.max(0, count - template.getMaxStackSize());
        }
        if (!ItemStack.isSameItemSameComponents(existing, template)) {
            return count;
        }
        int room = Math.max(0, existing.getMaxStackSize() - existing.getCount());
        return Math.max(0, count - room);
    }

    private void insertOutput(ItemStack result) {
        int remaining = result.getCount();
        remaining = placeIntoSlot(2, result, remaining);
        if (remaining > 0 && arc) {
            placeIntoSlot(3, result, remaining);
        }
    }

    private int placeIntoSlot(int slot, ItemStack template, int count) {
        ItemStack existing = inventory.getStackInSlot(slot);
        if (existing.isEmpty()) {
            int moved = Math.min(count, template.getMaxStackSize());
            inventory.setStackInSlot(slot, template.copyWithCount(moved));
            return count - moved;
        }
        if (!ItemStack.isSameItemSameComponents(existing, template)) {
            return count;
        }
        int room = Math.max(0, existing.getMaxStackSize() - existing.getCount());
        int moved = Math.min(count, room);
        if (moved > 0) {
            existing.grow(moved);
            setChanged();
        }
        return count - moved;
    }

    @Override
    public void serverTick() {
        if (level == null) return;
        dischargeBatterySlot(0, 150);
        ItemStack input = inventory.getStackInSlot(1);
        ItemStack output = findSmeltingOutput(input);
        boolean active = !output.isEmpty() && canFitOutput(output);
        if (active) {
            maxProcessTicks = baseProcessTime;
            if (energyStorage.getEnergyStored() >= energyPerTick) {
                energyStorage.extractInternal(energyPerTick, false);
                processTicks++;
                if (processTicks >= maxProcessTicks) {
                    processTicks = 0;
                    inventory.extractItem(1, 1, false);
                    insertOutput(output);
                }
                setLit(true);
            } else {
                setLit(false);
            }
        } else {
            processTicks = 0;
            maxProcessTicks = 0;
            setLit(false);
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putBoolean("Arc", arc);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        // Note: arc is final, so we don't reassign it here
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new ElectricFurnaceMenu(containerId, playerInventory, this);
    }
}