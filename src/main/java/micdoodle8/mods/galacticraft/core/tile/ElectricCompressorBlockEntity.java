/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.tile;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import micdoodle8.mods.galacticraft.core.GCBlockEntities;
import micdoodle8.mods.galacticraft.core.GCRecipes;
import micdoodle8.mods.galacticraft.core.inventory.ElectricCompressorMenu;
import micdoodle8.mods.galacticraft.core.recipe.CompressorRecipe;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

/**
 * Legacy Electric Ingot Compressor:
 * 12 slots: 0..8 = 3x3 input grid, 9 = battery, 10 = output1, 11 = output2.
 * 25,000 gJ storage, 75 gJ/t consumption, 200 ticks per recipe.
 */
public class ElectricCompressorBlockEntity extends AbstractMachineBlockEntity {
    public static final int CAPACITY = 25_000;
    public static final int ENERGY_PER_TICK = 75;
    public static final int BATTERY_SLOT = 9;
    public static final int OUTPUT_SLOT_1 = 10;
    public static final int OUTPUT_SLOT_2 = 11;

    public ElectricCompressorBlockEntity(BlockPos pos, BlockState state) {
        super(GCBlockEntities.ELECTRIC_COMPRESSOR.get(), pos, state, 12, CAPACITY, 200, 0);
        this.maxProcessTicks = 200;
    }

    @Override
    protected boolean isItemValid(int slot, ItemStack stack) {
        if (slot == OUTPUT_SLOT_1 || slot == OUTPUT_SLOT_2) {
            return false;
        }
        if (slot == BATTERY_SLOT) {
            return isEnergyItem(stack);
        }
        return true;
    }

    @Override
    public void serverTick() {
        if (level == null) {
            return;
        }
        dischargeBatterySlot(BATTERY_SLOT, 200);

        Optional<CompressorRecipe> match = findMatchingRecipe();
        boolean canProcess = match.isPresent()
                && energyStorage.getEnergyStored() >= ENERGY_PER_TICK
                && canAcceptOutput(match.get().getResultItem(level.registryAccess()));

        if (canProcess) {
            CompressorRecipe recipe = match.get();
            maxProcessTicks = Math.max(1, recipe.processTime());
            energyStorage.extractInternal(ENERGY_PER_TICK, false);
            processTicks++;
            if (processTicks >= maxProcessTicks) {
                processTicks = 0;
                craft(recipe);
            }
        } else {
            processTicks = 0;
        }

        setLit(canProcess);
    }

    private Optional<CompressorRecipe> findMatchingRecipe() {
        if (level == null) {
            return Optional.empty();
        }
        List<ItemStack> grid = new ArrayList<>(9);
        for (int i = 0; i < 9; i++) {
            grid.add(inventory.getStackInSlot(i));
        }
        CraftingInput input = CraftingInput.of(3, 3, grid);
        return level.getRecipeManager()
                .getRecipeFor(GCRecipes.COMPRESSOR_TYPE.get(), input, level)
                .map(RecipeHolder::value);
    }

    private boolean canAcceptOutput(ItemStack output) {
        if (output.isEmpty()) {
            return false;
        }
        return canSlotAccept(OUTPUT_SLOT_1, output) || canSlotAccept(OUTPUT_SLOT_2, output);
    }

    private boolean canSlotAccept(int slot, ItemStack output) {
        ItemStack current = inventory.getStackInSlot(slot);
        return current.isEmpty()
                || (ItemStack.isSameItemSameComponents(current, output)
                && current.getCount() + output.getCount() <= current.getMaxStackSize());
    }

    private void craft(CompressorRecipe recipe) {
        if (level == null) {
            return;
        }
        ItemStack out = recipe.getResultItem(level.registryAccess()).copy();
        boolean canDoubleInput = true;
        for (int i = 0; i < 9; i++) {
            ItemStack slot = inventory.getStackInSlot(i);
            if (!slot.isEmpty() && slot.getCount() < 2) {
                canDoubleInput = false;
                break;
            }
        }
        boolean canDoubleOutput = (canSlotAccept(OUTPUT_SLOT_1, out) && canSlotAccept(OUTPUT_SLOT_2, out))
                || (canSlotAccept(OUTPUT_SLOT_1, out.copyWithCount(out.getCount() * 2)));
        int batches = (canDoubleInput && canDoubleOutput) ? 2 : 1;

        for (int b = 0; b < batches; b++) {
            if (canSlotAccept(OUTPUT_SLOT_1, out)) {
                insertIntoSlot(OUTPUT_SLOT_1, out.copy());
            } else if (canSlotAccept(OUTPUT_SLOT_2, out)) {
                insertIntoSlot(OUTPUT_SLOT_2, out.copy());
            }
        }
        for (int i = 0; i < 9; i++) {
            ItemStack slot = inventory.getStackInSlot(i);
            if (!slot.isEmpty()) {
                slot.shrink(batches);
            }
        }
        setChanged();
    }

    private void insertIntoSlot(int slot, ItemStack stack) {
        if (!canSlotAccept(slot, stack)) {
            return;
        }
        ItemStack current = inventory.getStackInSlot(slot);
        if (current.isEmpty()) {
            inventory.setStackInSlot(slot, stack);
        } else {
            current.grow(stack.getCount());
        }
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new ElectricCompressorMenu(containerId, playerInventory, this);
    }
}
