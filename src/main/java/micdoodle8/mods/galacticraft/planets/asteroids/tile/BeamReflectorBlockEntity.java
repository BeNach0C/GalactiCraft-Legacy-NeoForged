/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids.tile;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.EnergyStorage;
import net.neoforged.neoforge.energy.IEnergyStorage;

/**
 * Transfers FE wirelessly to nearby BeamReceiverBlockEntity nodes within 16 blocks.
 */
public class BeamReflectorBlockEntity extends BlockEntity {
    private static final int RANGE = 16;
    private static final int TRANSFER_PER_TICK = 500;

    private final EnergyStorage energy = new EnergyStorage(50_000, TRANSFER_PER_TICK, TRANSFER_PER_TICK);
    private int scanTick = 0;

    public BeamReflectorBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public EnergyStorage getEnergyStorage() {
        return this.energy;
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, BeamReflectorBlockEntity be) {
        if (be.energy.getEnergyStored() <= 0) {
            return;
        }
        be.scanTick++;
        if (be.scanTick % 5 != 0) {
            return;
        }
        int budget = Math.min(TRANSFER_PER_TICK * 5, be.energy.getEnergyStored());
        for (BlockPos candidate : BlockPos.betweenClosed(
                pos.offset(-RANGE, -4, -RANGE), pos.offset(RANGE, 4, RANGE))) {
            if (candidate.equals(pos)) {
                continue;
            }
            if (level.getBlockEntity(candidate) instanceof BeamReceiverBlockEntity receiver) {
                IEnergyStorage sink = receiver.getEnergyStorage();
                int accepted = sink.receiveEnergy(budget, false);
                if (accepted > 0) {
                    be.energy.extractEnergy(accepted, false);
                    be.setChanged();
                    return;
                }
            }
            for (Direction dir : Direction.values()) {
                IEnergyStorage cap = level.getCapability(Capabilities.EnergyStorage.BLOCK, candidate, dir);
                if (cap != null && cap != be.energy && cap.canReceive()
                        && level.getBlockEntity(candidate) instanceof BeamReflectorBlockEntity) {
                    int accepted = cap.receiveEnergy(budget / 2, false);
                    if (accepted > 0) {
                        be.energy.extractEnergy(accepted, false);
                        be.setChanged();
                        return;
                    }
                }
            }
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("Energy", this.energy.getEnergyStored());
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.energy.receiveEnergy(tag.getInt("Energy"), false);
    }
}
