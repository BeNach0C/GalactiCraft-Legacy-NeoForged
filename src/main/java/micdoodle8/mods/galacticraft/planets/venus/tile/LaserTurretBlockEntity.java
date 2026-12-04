/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus.tile;

import java.util.Comparator;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.energy.EnergyStorage;

public class LaserTurretBlockEntity extends BlockEntity {
    private static final int COST_PER_SHOT = 200;

    private final EnergyStorage energy = new EnergyStorage(50_000, 500, 0);
    private boolean active = true;

    public LaserTurretBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public EnergyStorage getEnergyStorage() {
        return this.energy;
    }

    public boolean isActive() {
        return this.active;
    }

    public void toggleActive() {
        this.active = !this.active;
        this.setChanged();
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, LaserTurretBlockEntity be) {
        if (!be.active || level.getGameTime() % 20 != 0 || be.energy.getEnergyStored() < COST_PER_SHOT) {
            return;
        }
        List<Monster> targets = level.getEntitiesOfClass(
                Monster.class, new AABB(pos).inflate(12.0), m -> m.isAlive());
        targets.stream()
                .min(Comparator.comparingDouble(m -> m.distanceToSqr(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5)))
                .ifPresent(target -> {
                    be.energy.extractEnergy(COST_PER_SHOT, false);
                    target.hurt(level.damageSources().magic(), 4.0F);
                    level.playSound(null, pos, SoundEvents.BLAZE_SHOOT, SoundSource.BLOCKS, 0.5F, 1.8F);
                    be.setChanged();
                });
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putBoolean("Active", this.active);
        tag.putInt("Energy", this.energy.getEnergyStored());
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("Active")) {
            this.active = tag.getBoolean("Active");
        }
        this.energy.receiveEnergy(tag.getInt("Energy"), false);
    }
}
