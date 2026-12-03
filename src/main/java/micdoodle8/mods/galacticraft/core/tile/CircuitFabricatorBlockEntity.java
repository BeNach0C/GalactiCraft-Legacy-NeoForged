/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.tile;

import micdoodle8.mods.galacticraft.core.GCRecipes;
import micdoodle8.mods.galacticraft.core.GCTags;
import micdoodle8.mods.galacticraft.core.inventory.CircuitFabricatorMenu;
import micdoodle8.mods.galacticraft.core.recipe.CircuitFabricatorRecipe;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.Tags;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.function.Supplier;

public class CircuitFabricatorBlockEntity extends AbstractMachineBlockEntity {
    private static final int CAPACITY = 30_000;
    private static final int ENERGY_PER_TICK = 40;
    private static final int DEFAULT_PROCESS_TIME = 300;

    private final Supplier<? extends MenuType<?>> menuTypeSupplier;

    public CircuitFabricatorBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, Supplier<? extends MenuType<?>> menuType) {
        super(type, pos, state, 7, CAPACITY, 150, 0);
        this.menuTypeSupplier = menuType;
    }

    public MenuType<?> getMenuType() {
        return menuTypeSupplier.get();
    }

    @Override
    protected boolean isItemValid(int slot, ItemStack stack) {
        switch (slot) {
            case 0:
                return isEnergyItem(stack);
            case 1:
                return stack.is(Tags.Items.GEMS_DIAMOND);
            case 2:
                return stack.is(GCTags.Items.SILICON);
            case 3:
                return stack.is(GCTags.Items.SILICON);
            case 4:
                return stack.is(Tags.Items.DUSTS_REDSTONE);
            case 5:
                return true;
            case 6:
                return false;
            default:
                return false;
        }
    }

    @Override
    public void serverTick() {
        if (level == null) return;
        dischargeBatterySlot(0, 150);
        
        // Create a lightweight RecipeInput wrapper reading slots 1..5
        RecipeInput recipeInput = new RecipeInput() {
            @Override
            public ItemStack getItem(int i) {
                return inventory.getStackInSlot(i + 1);
            }

            @Override
            public int size() {
                return 5;
            }

            @Override
            public boolean isEmpty() {
                for (int i = 1; i <= 5; i++) {
                    if (!inventory.getStackInSlot(i).isEmpty()) {
                        return false;
                    }
                }
                return true;
            }
        };

        Optional<RecipeHolder<CircuitFabricatorRecipe>> holder = level.getRecipeManager().getRecipeFor(GCRecipes.CIRCUIT_FABRICATOR_TYPE.get(), recipeInput, level);
        
        if (holder.isPresent() && canAcceptOutput(holder.get().value().getResultItem(level.registryAccess()))) {
            CircuitFabricatorRecipe recipe = holder.get().value();
            maxProcessTicks = Math.max(1, recipe.getProcessTime());
            if (energyStorage.getEnergyStored() >= ENERGY_PER_TICK) {
                energyStorage.extractInternal(ENERGY_PER_TICK, false);
                processTicks++;
                if (processTicks >= maxProcessTicks) {
                    processTicks = 0;
                    // Shrink slots 1..5 by 1
                    for (int i = 1; i <= 5; i++) {
                        inventory.extractItem(i, 1, false);
                    }
                    // Place output into slot 6
                    ItemStack result = recipe.assemble(recipeInput, level.registryAccess());
                    ItemStack current = inventory.getStackInSlot(6);
                    if (current.isEmpty()) {
                        inventory.setStackInSlot(6, result.copy());
                    } else if (ItemStack.isSameItemSameComponents(current, result) && current.getCount() + result.getCount() <= current.getMaxStackSize()) {
                        current.grow(result.getCount());
                        setChanged();
                    }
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

    private boolean canAcceptOutput(ItemStack result) {
        ItemStack current = inventory.getStackInSlot(6);
        if (current.isEmpty()) {
            return true;
        }
        return ItemStack.isSameItemSameComponents(current, result) && current.getCount() + result.getCount() <= current.getMaxStackSize();
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new CircuitFabricatorMenu(containerId, playerInventory, this);
    }
}