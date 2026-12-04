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
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.EnergyStorage;
import net.neoforged.neoforge.energy.IEnergyStorage;

/**
 * Counts Solar Array Modules in a horizontal 5x1x5 plane and generates 25 FE/t per module in daylight.
 */
public class SolarArrayControllerBlockEntity extends BlockEntity {
    private static final int FE_PER_MODULE = 25;
    private static final int OUTPUT_PER_TICK = 800;

    private final EnergyStorage energy = new EnergyStorage(100_000, OUTPUT_PER_TICK, OUTPUT_PER_TICK);
    private int cachedModules = 0;

    public SolarArrayControllerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public EnergyStorage getEnergyStorage() {
        return this.energy;
    }

    public int countModules(Level level, BlockPos pos) {
        int count = 0;
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                BlockPos target = pos.offset(dx, 0, dz);
                if (level.getBlockState(target).is(VenusBlocks.SOLAR_ARRAY_MODULE.get())
                        && level.canSeeSky(target.above())) {
                    count++;
                }
            }
        }
        return count;
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, SolarArrayControllerBlockEntity be) {
        if (level.getGameTime() % 20 == 0) {
            be.cachedModules = be.countModules(level, pos);
        }
        if (be.cachedModules > 0 && level.isDay() && !level.isRaining()) {
            be.energy.receiveEnergy(be.cachedModules * FE_PER_MODULE, false);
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
