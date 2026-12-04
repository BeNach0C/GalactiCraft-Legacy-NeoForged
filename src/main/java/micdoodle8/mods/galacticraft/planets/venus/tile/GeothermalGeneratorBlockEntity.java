/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus.tile;

import micdoodle8.mods.galacticraft.planets.venus.VenusBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.EnergyStorage;
import net.neoforged.neoforge.energy.IEnergyStorage;

/**
 * Generates 120 FE/t when placed atop a sulfuric Spout or adjacent to Lava.
 */
public class GeothermalGeneratorBlockEntity extends BlockEntity {
    private static final int GENERATION_PER_TICK = 120;
    private static final int OUTPUT_PER_TICK = 400;

    private final EnergyStorage energy = new EnergyStorage(50_000, OUTPUT_PER_TICK, OUTPUT_PER_TICK);

    public GeothermalGeneratorBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public EnergyStorage getEnergyStorage() {
        return this.energy;
    }

    public boolean hasHeatSource(Level level, BlockPos pos) {
        if (level.getBlockState(pos.below()).is(VenusBlocks.SPOUT.get())) {
            return true;
        }
        for (Direction dir : Direction.values()) {
            BlockState neighbor = level.getBlockState(pos.relative(dir));
            if (neighbor.is(Blocks.LAVA) || neighbor.is(VenusBlocks.SPOUT.get())) {
                return true;
            }
        }
        return false;
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, GeothermalGeneratorBlockEntity be) {
        if (be.hasHeatSource(level, pos)) {
            be.energy.receiveEnergy(GENERATION_PER_TICK, false);
            be.setChanged();
        }
        if (be.energy.getEnergyStored() > 0) {
            for (Direction dir : Direction.values()) {
                IEnergyStorage sink = level.getCapability(
                        Capabilities.EnergyStorage.BLOCK, pos.relative(dir), dir.getOpposite());
                if (sink != null && sink.canReceive()) {
                    int sent = sink.receiveEnergy(Math.min(OUTPUT_PER_TICK, be.energy.getEnergyStored()), false);
                    if (sent > 0) {
                        be.energy.extractEnergy(sent, false);
                        be.setChanged();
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
