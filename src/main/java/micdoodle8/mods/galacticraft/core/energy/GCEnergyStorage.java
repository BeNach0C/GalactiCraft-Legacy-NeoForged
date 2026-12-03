/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.energy;

import java.util.List;
import net.minecraft.nbt.CompoundTag;
import net.neoforged.neoforge.energy.IEnergyStorage;

/**
 * Galacticraft Joule (gJ) storage implementing NeoForge's {@link IEnergyStorage}.
 * Internal unit is 1:1 with gJ in this core abstraction (external FE interop ratio handled in Phase 10 config).
 */
public class GCEnergyStorage implements IEnergyStorage {
    private int energy;
    private final int capacity;
    private final int maxReceive;
    private final int maxExtract;
    private final Runnable onChanged;

    public GCEnergyStorage(int capacity, int maxReceive, int maxExtract, Runnable onChanged) {
        this.capacity = capacity;
        this.maxReceive = maxReceive;
        this.maxExtract = maxExtract;
        this.onChanged = onChanged != null ? onChanged : () -> {};
    }

    public GCEnergyStorage(int capacity, int maxTransfer, Runnable onChanged) {
        this(capacity, maxTransfer, maxTransfer, onChanged);
    }

    @Override
    public int receiveEnergy(int toReceive, boolean simulate) {
        if (!canReceive() || toReceive <= 0) {
            return 0;
        }
        int received = Math.min(capacity - energy, Math.min(maxReceive, toReceive));
        if (!simulate && received > 0) {
            energy += received;
            onChanged.run();
        }
        return received;
    }

    @Override
    public int extractEnergy(int toExtract, boolean simulate) {
        if (!canExtract() || toExtract <= 0) {
            return 0;
        }
        int extracted = Math.min(energy, Math.min(maxExtract, toExtract));
        if (!simulate && extracted > 0) {
            energy -= extracted;
            onChanged.run();
        }
        return extracted;
    }

    /** Bypasses maxReceive/canReceive for internal generator production. */
    public int receiveInternal(int amount, boolean simulate) {
        if (amount <= 0) {
            return 0;
        }
        int received = Math.min(capacity - energy, amount);
        if (!simulate && received > 0) {
            energy += received;
            onChanged.run();
        }
        return received;
    }

    /** Bypasses maxExtract/canExtract for internal machine consumption. */
    public int extractInternal(int amount, boolean simulate) {
        if (amount <= 0) {
            return 0;
        }
        int extracted = Math.min(energy, amount);
        if (!simulate && extracted > 0) {
            energy -= extracted;
            onChanged.run();
        }
        return extracted;
    }

    @Override
    public int getEnergyStored() {
        return energy;
    }

    public void setEnergy(int energy) {
        int clamped = Math.max(0, Math.min(capacity, energy));
        if (this.energy != clamped) {
            this.energy = clamped;
            onChanged.run();
        }
    }

    @Override
    public int getMaxEnergyStored() {
        return capacity;
    }

    @Override
    public boolean canExtract() {
        return maxExtract > 0;
    }

    @Override
    public boolean canReceive() {
        return maxReceive > 0;
    }

    public void save(CompoundTag tag) {
        tag.putInt("Energy", energy);
    }

    public void load(CompoundTag tag) {
        this.energy = Math.max(0, Math.min(capacity, tag.getInt("Energy")));
    }

    /**
     * Pure-Java network energy distributor used by {@link WireNetwork} and unit tests.
     *
     * @return total energy transferred this tick.
     */
    public static int distribute(List<? extends IEnergyStorage> sources, List<? extends IEnergyStorage> sinks, int maxPerTick) {
        if (sources.isEmpty() || sinks.isEmpty() || maxPerTick <= 0) {
            return 0;
        }

        int totalAvailable = 0;
        for (IEnergyStorage src : sources) {
            if (src.canExtract()) {
                totalAvailable += src.extractEnergy(maxPerTick - totalAvailable, true);
                if (totalAvailable >= maxPerTick) {
                    totalAvailable = maxPerTick;
                    break;
                }
            }
        }
        if (totalAvailable <= 0) {
            return 0;
        }

        int activeSinks = 0;
        for (IEnergyStorage sink : sinks) {
            if (sink.canReceive() && sink.receiveEnergy(1, true) > 0) {
                activeSinks++;
            }
        }
        if (activeSinks == 0) {
            return 0;
        }

        int remainingBudget = totalAvailable;
        int totalTransferred = 0;
        int share = Math.max(1, remainingBudget / activeSinks);

        for (IEnergyStorage sink : sinks) {
            if (remainingBudget <= 0) {
                break;
            }
            if (!sink.canReceive()) {
                continue;
            }
            int want = Math.min(remainingBudget, share);
            int accepted = sink.receiveEnergy(want, false);
            if (accepted > 0) {
                totalTransferred += accepted;
                remainingBudget -= accepted;
            }
        }

        // Second pass for any remaining budget when some sinks hit capacity early
        if (remainingBudget > 0) {
            for (IEnergyStorage sink : sinks) {
                if (remainingBudget <= 0) {
                    break;
                }
                if (!sink.canReceive()) {
                    continue;
                }
                int accepted = sink.receiveEnergy(remainingBudget, false);
                if (accepted > 0) {
                    totalTransferred += accepted;
                    remainingBudget -= accepted;
                }
            }
        }

        // Pull the exact transferred amount from sources
        int toPull = totalTransferred;
        for (IEnergyStorage src : sources) {
            if (toPull <= 0) {
                break;
            }
            if (!src.canExtract()) {
                continue;
            }
            toPull -= src.extractEnergy(toPull, false);
        }

        return totalTransferred;
    }
}
