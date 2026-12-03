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
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.energy.EnergyStorage;

/**
 * Short-Range Telepad: links two telepads sharing frequency 0..9 within 128 blocks.
 */
public class ShortRangeTelepadBlockEntity extends BlockEntity {
    private static final int SEARCH_RADIUS = 128;
    private static final int TELEPORT_COST_FE = 1000;

    private final EnergyStorage energy = new EnergyStorage(25_000, 500, 0);
    private int frequency = 0;

    public ShortRangeTelepadBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public EnergyStorage getEnergyStorage() {
        return this.energy;
    }

    public int getFrequency() {
        return this.frequency;
    }

    public void cycleFrequency(Player player) {
        this.frequency = (this.frequency + 1) % 10;
        this.setChanged();
        player.displayClientMessage(Component.literal(
                "Short-Range Telepad frequency: " + this.frequency + " (Shift-click to teleport)"), true);
    }

    public void tryTeleport(Player player) {
        if (this.level == null) {
            return;
        }
        if (!player.isCreative() && this.energy.getEnergyStored() < TELEPORT_COST_FE) {
            player.displayClientMessage(Component.literal("Telepad requires " + TELEPORT_COST_FE + " FE."), true);
            return;
        }
        BlockPos best = null;
        double bestDistSq = Double.MAX_VALUE;
        for (BlockPos candidate : BlockPos.betweenClosed(
                this.worldPosition.offset(-SEARCH_RADIUS, -32, -SEARCH_RADIUS),
                this.worldPosition.offset(SEARCH_RADIUS, 32, SEARCH_RADIUS))) {
            if (candidate.equals(this.worldPosition) || !this.level.isLoaded(candidate)) {
                continue;
            }
            if (this.level.getBlockEntity(candidate) instanceof ShortRangeTelepadBlockEntity other
                    && other.frequency == this.frequency) {
                double d2 = candidate.distSqr(this.worldPosition);
                if (d2 < bestDistSq) {
                    bestDistSq = d2;
                    best = candidate.immutable();
                }
            }
        }
        if (best == null) {
            player.displayClientMessage(Component.literal("No linked Telepad on frequency " + this.frequency + "."), true);
            return;
        }
        if (!player.isCreative()) {
            this.energy.extractEnergy(TELEPORT_COST_FE, false);
            this.setChanged();
        }
        player.teleportTo(best.getX() + 0.5, best.getY() + 1.0, best.getZ() + 0.5);
        this.level.playSound(null, best, SoundEvents.ENDERMAN_TELEPORT, SoundSource.BLOCKS, 1.0F, 1.0F);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("Frequency", this.frequency);
        tag.putInt("Energy", this.energy.getEnergyStored());
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.frequency = tag.getInt("Frequency");
        this.energy.receiveEnergy(tag.getInt("Energy"), false);
    }
}
