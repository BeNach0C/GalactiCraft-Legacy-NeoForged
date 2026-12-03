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
 * Receives beam FE energy and pushes it into adjacent energy-consuming blocks.
 */
public class BeamReceiverBlockEntity extends BlockEntity {
    private static final int OUTPUT_PER_TICK = 500;

    private final EnergyStorage energy = new EnergyStorage(50_000, OUTPUT_PER_TICK, OUTPUT_PER_TICK);

    public BeamReceiverBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public EnergyStorage getEnergyStorage() {
        return this.energy;
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, BeamReceiverBlockEntity be) {
        if (be.energy.getEnergyStored() <= 0) {
            return;
        }
        for (Direction dir : Direction.values()) {
            BlockPos neighbor = pos.relative(dir);
            IEnergyStorage target = level.getCapability(Capabilities.EnergyStorage.BLOCK, neighbor, dir.getOpposite());
            if (target != null && target.canReceive()) {
                int pushed = target.receiveEnergy(Math.min(OUTPUT_PER_TICK, be.energy.getEnergyStored()), false);
                if (pushed > 0) {
                    be.energy.extractEnergy(pushed, false);
                    be.setChanged();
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
