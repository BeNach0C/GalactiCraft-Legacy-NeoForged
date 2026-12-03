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
import micdoodle8.mods.galacticraft.core.inventory.IngotCompressorMenu;
import micdoodle8.mods.galacticraft.core.recipe.CompressorRecipe;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

/**
 * Legacy fuel-burning Ingot Compressor:
 * 11 slots: 0..8 = 3x3 input grid, 9 = furnace fuel, 10 = output. 200 ticks per recipe.
 */
public class IngotCompressorBlockEntity extends AbstractMachineBlockEntity {
    public static final int FUEL_SLOT = 9;
    public static final int OUTPUT_SLOT = 10;

    private int burnTicks;
    private int maxBurnTicks;

    public IngotCompressorBlockEntity(BlockPos pos, BlockState state) {
        super(GCBlockEntities.COMPRESSOR.get(), pos, state, 11, 0, 0, 0);
        this.maxProcessTicks = 200;
    }

    @Override
    protected boolean isItemValid(int slot, ItemStack stack) {
        if (slot == OUTPUT_SLOT) {
            return false;
        }
        if (slot == FUEL_SLOT) {
            return stack.getBurnTime(RecipeType.SMELTING) > 0;
        }
        return true;
    }

    @Override
    protected int getExtraDataCount() {
        return 2;
    }

    @Override
    protected int getExtraData(int extraIndex) {
        return switch (extraIndex) {
            case 0 -> burnTicks;
            case 1 -> maxBurnTicks;
            default -> 0;
        };
    }

    @Override
    protected void setExtraData(int extraIndex, int value) {
        if (extraIndex == 0) burnTicks = value;
        else if (extraIndex == 1) maxBurnTicks = value;
    }

    @Override
    public void serverTick() {
        if (level == null) {
            return;
        }

        Optional<CompressorRecipe> match = findMatchingRecipe();
        boolean canProcess = match.isPresent() && canAcceptOutput(match.get().getResultItem(level.registryAccess()));

        if (burnTicks > 0) {
            burnTicks--;
        } else if (canProcess) {
            ItemStack fuel = inventory.getStackInSlot(FUEL_SLOT);
            int burn = fuel.getBurnTime(RecipeType.SMELTING);
            if (burn > 0) {
                burnTicks = burn;
                maxBurnTicks = burn;
                fuel.shrink(1);
                setChanged();
            }
        }

        if (burnTicks > 0 && canProcess) {
            CompressorRecipe recipe = match.get();
            maxProcessTicks = Math.max(1, recipe.processTime());
            processTicks++;
            if (processTicks >= maxProcessTicks) {
                processTicks = 0;
                craft(recipe);
            }
        } else if (!canProcess) {
            processTicks = 0;
        }

        setLit(burnTicks > 0);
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
        ItemStack current = inventory.getStackInSlot(OUTPUT_SLOT);
        if (current.isEmpty()) {
            return true;
        }
        return ItemStack.isSameItemSameComponents(current, output)
                && current.getCount() + output.getCount() <= current.getMaxStackSize();
    }

    private void craft(CompressorRecipe recipe) {
        if (level == null) {
            return;
        }
        ItemStack out = recipe.getResultItem(level.registryAccess()).copy();
        ItemStack current = inventory.getStackInSlot(OUTPUT_SLOT);
        if (current.isEmpty()) {
            inventory.setStackInSlot(OUTPUT_SLOT, out);
        } else {
            current.grow(out.getCount());
        }
        for (int i = 0; i < 9; i++) {
            ItemStack slot = inventory.getStackInSlot(i);
            if (!slot.isEmpty()) {
                slot.shrink(1);
            }
        }
        setChanged();
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("BurnTicks", burnTicks);
        tag.putInt("MaxBurnTicks", maxBurnTicks);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        burnTicks = tag.getInt("BurnTicks");
        maxBurnTicks = tag.getInt("MaxBurnTicks");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new IngotCompressorMenu(containerId, playerInventory, this);
    }
}
