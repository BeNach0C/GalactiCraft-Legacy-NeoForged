/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.tile;

import micdoodle8.mods.galacticraft.core.GCBlockEntities;
import micdoodle8.mods.galacticraft.core.inventory.CoalGeneratorMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

/**
 * Legacy Coal Generator:
 * 20,000 gJ storage, burns furnace fuel with heat-up ramp from 30 -> 150 gJ/t.
 */
public class CoalGeneratorBlockEntity extends AbstractMachineBlockEntity {
    public static final int CAPACITY = 20_000;
    public static final int MIN_GEN = 30;
    public static final int MAX_GEN = 150;

    private float heatFrac = 0.0F;

    public CoalGeneratorBlockEntity(BlockPos pos, BlockState state) {
        super(GCBlockEntities.COAL_GENERATOR.get(), pos, state, 1, CAPACITY, 0, MAX_GEN);
    }

    @Override
    protected boolean isItemValid(int slot, ItemStack stack) {
        return slot == 0 && stack.getBurnTime(RecipeType.SMELTING) > 0;
    }

    @Override
    protected int getExtraDataCount() {
        return 1;
    }

    @Override
    protected int getExtraData(int extraIndex) {
        return extraIndex == 0 ? Math.round(heatFrac * 100.0F) : 0;
    }

    @Override
    protected void setExtraData(int extraIndex, int value) {
        if (extraIndex == 0) {
            heatFrac = value / 100.0F;
        }
    }

    @Override
    public void serverTick() {
        if (processTicks <= 0) {
            ItemStack fuel = inventory.getStackInSlot(0);
            int burn = fuel.getBurnTime(RecipeType.SMELTING);
            if (burn > 0) {
                int duration = Math.max(220, Math.min(3200, burn));
                processTicks = duration;
                maxProcessTicks = duration;
                fuel.shrink(1);
                setChanged();
            }
        }

        boolean burning = processTicks > 0;
        if (burning) {
            processTicks--;
            heatFrac = Math.min(1.0F, heatFrac + 0.005F);
            int generated = MIN_GEN + Math.round((MAX_GEN - MIN_GEN) * heatFrac);
            energyStorage.receiveInternal(generated, false);
        } else {
            heatFrac = Math.max(0.0F, heatFrac - 0.01F);
        }

        setLit(burning);
        pushEnergyToNeighbors(MAX_GEN);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putFloat("HeatFrac", heatFrac);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        heatFrac = tag.getFloat("HeatFrac");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new CoalGeneratorMenu(containerId, playerInventory, this);
    }
}
