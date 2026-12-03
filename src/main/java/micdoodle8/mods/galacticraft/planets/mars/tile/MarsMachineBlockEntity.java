/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.tile;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.energy.EnergyStorage;

public class MarsMachineBlockEntity extends BlockEntity {
    private final EnergyStorage energy = new EnergyStorage(16_000, 200, 0);
    private int processTicks = 0;

    public MarsMachineBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public EnergyStorage getEnergyStorage() {
        return this.energy;
    }

    public void reportStatus(Player player, String label) {
        player.displayClientMessage(Component.literal(
                label + " | Energy: " + this.energy.getEnergyStored() + " / " + this.energy.getMaxEnergyStored() + " FE"), true);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, MarsMachineBlockEntity be) {
        if (be.energy.getEnergyStored() >= 10) {
            be.energy.extractEnergy(10, false);
            be.processTicks = (be.processTicks + 1) % 200;
            be.setChanged();
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("Energy", this.energy.getEnergyStored());
        tag.putInt("ProcessTicks", this.processTicks);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.energy.receiveEnergy(tag.getInt("Energy"), false);
        this.processTicks = tag.getInt("ProcessTicks");
    }
}
