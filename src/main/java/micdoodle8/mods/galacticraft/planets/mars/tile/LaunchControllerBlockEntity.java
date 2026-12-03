/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.tile;

import micdoodle8.mods.galacticraft.core.entities.IFuelableVehicle;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.energy.EnergyStorage;

public class LaunchControllerBlockEntity extends BlockEntity {
    private static final String[] TARGETS = {"Overworld", "Moon", "Mars"};

    private final EnergyStorage energy = new EnergyStorage(16_000, 200, 0);
    private int targetIndex = 2;
    private int frequency = 0;

    public LaunchControllerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public EnergyStorage getEnergyStorage() {
        return this.energy;
    }

    public String getTargetName() {
        return TARGETS[Math.floorMod(this.targetIndex, TARGETS.length)];
    }

    public void cycleTarget(Player player) {
        this.targetIndex = (this.targetIndex + 1) % TARGETS.length;
        this.setChanged();
        player.displayClientMessage(Component.literal(
                "Launch Controller Target: " + getTargetName() + " | Freq: " + this.frequency
                        + " | Energy: " + this.energy.getEnergyStored() + " FE"), true);
    }

    public boolean triggerNearbyLaunch() {
        if (this.level == null) {
            return false;
        }
        AABB box = new AABB(this.worldPosition).inflate(5.0);
        for (Entity entity : this.level.getEntitiesOfClass(Entity.class, box)) {
            if (entity instanceof IFuelableVehicle vehicle && vehicle.triggerLaunch()) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("Energy", this.energy.getEnergyStored());
        tag.putInt("TargetIndex", this.targetIndex);
        tag.putInt("Frequency", this.frequency);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        int stored = tag.getInt("Energy");
        this.energy.receiveEnergy(stored, false);
        this.targetIndex = tag.getInt("TargetIndex");
        this.frequency = tag.getInt("Frequency");
    }
}
