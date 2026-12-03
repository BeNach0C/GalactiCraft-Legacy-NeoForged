/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.tile;

import micdoodle8.mods.galacticraft.core.GCBlockEntities;
import micdoodle8.mods.galacticraft.core.GCBlocks;
import micdoodle8.mods.galacticraft.core.inventory.SolarPanelMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class SolarPanelBlockEntity extends AbstractMachineBlockEntity {
    public static final int CAPACITY = 30_000;
    public static final int BASIC_MAX_GEN = 100;
    public static final int ADVANCED_MAX_GEN = 200;

    private boolean advanced;
    private int lastGenerated;

    public SolarPanelBlockEntity(BlockPos pos, BlockState state) {
        this(pos, state, state.is(GCBlocks.SOLAR_ADVANCED.get()));
    }

    public SolarPanelBlockEntity(BlockPos pos, BlockState state, boolean advanced) {
        super(GCBlockEntities.SOLAR_PANEL.get(), pos, state, 1, CAPACITY, 0, advanced ? ADVANCED_MAX_GEN : BASIC_MAX_GEN);
        this.advanced = advanced;
    }

    public SolarPanelBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, boolean advanced) {
        super(type, pos, state, 1, CAPACITY, 0, advanced ? ADVANCED_MAX_GEN : BASIC_MAX_GEN);
        this.advanced = advanced;
    }

    @Override
    protected boolean isItemValid(int slot, ItemStack stack) {
        return slot == 0 && isEnergyItem(stack);
    }

    @Override
    protected int getExtraDataCount() {
        return 1;
    }

    @Override
    protected int getExtraData(int extraIndex) {
        return extraIndex == 0 ? lastGenerated : 0;
    }

    @Override
    protected void setExtraData(int extraIndex, int value) {
        if (extraIndex == 0) {
            this.lastGenerated = value;
        }
    }

    @Override
    public void serverTick() {
        if (level == null) return;

        if (level.isDay() && !level.isRaining() && level.canSeeSky(worldPosition.above())) {
            float angle = level.getSunAngle(1.0F);
            float strength = Math.max(0.0F, (float) Math.cos(angle));
            int maxGen = advanced ? ADVANCED_MAX_GEN : BASIC_MAX_GEN;
            lastGenerated = Math.round(maxGen * strength);
            energyStorage.receiveInternal(lastGenerated, false);
        } else {
            lastGenerated = 0;
        }

        setLit(lastGenerated > 0);
        chargeBatterySlot(0, advanced ? ADVANCED_MAX_GEN : BASIC_MAX_GEN);
        pushEnergyToNeighbors(advanced ? ADVANCED_MAX_GEN : BASIC_MAX_GEN);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putBoolean("Advanced", advanced);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.advanced = tag.getBoolean("Advanced");
    }

    public boolean isAdvanced() {
        return advanced;
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new SolarPanelMenu(containerId, playerInventory, this);
    }
}