/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids.tile;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.energy.EnergyStorage;

public class MinerBaseBlockEntity extends BlockEntity {
    private final SimpleContainer inventory = new SimpleContainer(27);
    private final EnergyStorage energy = new EnergyStorage(100_000, 1000, 0);

    public MinerBaseBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.inventory.addListener(c -> this.setChanged());
    }

    public SimpleContainer getInventory() {
        return this.inventory;
    }

    public EnergyStorage getEnergyStorage() {
        return this.energy;
    }

    public Component getDisplayName() {
        return Component.literal("Astro Miner Base");
    }

    public ItemStack insertMinedItem(ItemStack stack) {
        ItemStack remaining = this.inventory.addItem(stack);
        this.setChanged();
        return remaining;
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        ContainerHelper.saveAllItems(tag, this.inventory.getItems(), registries);
        tag.putInt("Energy", this.energy.getEnergyStored());
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        ContainerHelper.loadAllItems(tag, this.inventory.getItems(), registries);
        this.energy.receiveEnergy(tag.getInt("Energy"), false);
    }
}
