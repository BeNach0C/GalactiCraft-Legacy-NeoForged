/*
 * Copyright (c) 2023-2024, Micdoodle8
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * Redistributions of source code must retain the above copyright notice, this
 * list of conditions and the following disclaimer.
 *
 * Redistributions in binary form must reproduce the above copyright notice,
 * this list of conditions and the following disclaimer in the documentation
 * and/or other materials provided with the distribution.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDER OR CONTRIBUTORS BE
 * LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
 * CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
 * SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 * INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
 * CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
 * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGE.
 */

package micdoodle8.mods.galacticraft.core.tile;

import micdoodle8.mods.galacticraft.core.atmosphere.OxygenAtmosphereManager;
import micdoodle8.mods.galacticraft.core.inventory.OxygenCollectorMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class OxygenCollectorBlockEntity extends AbstractOxygenMachineBlockEntity {
    public static final int CAPACITY = 6_000;
    public static final int ENERGY_PER_TICK = 15;
    public static final int OXYGEN_CAPACITY = 6_000;
    public static final int MAX_COLLECT = 100;

    private final Supplier<? extends MenuType<?>> menuTypeSupplier;
    private int scanCooldown;
    private int lastCollectionRate;

    public OxygenCollectorBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, Supplier<? extends MenuType<?>> menuType) {
        super(type, pos, state, 1, CAPACITY, 150, 0, OXYGEN_CAPACITY);
        this.menuTypeSupplier = menuType;
    }

    public MenuType<?> getMenuType() {
        return menuTypeSupplier.get();
    }

    @Override
    protected boolean isItemValid(int slot, ItemStack stack) {
        return slot == 0 && isEnergyItem(stack);
    }

    @Override
    protected int getOxygenExtraDataCount() {
        return 1;
    }

    @Override
    protected int getOxygenExtraData(int index) {
        return index == 0 ? lastCollectionRate : 0;
    }

    @Override
    protected void setOxygenExtraData(int index, int value) {
        if (index == 0) lastCollectionRate = value;
    }

    private int computeCollectionRate() {
        if (level == null) return 0;
        float leafCount = 0.0F;
        for (int dx = -4; dx <= 4; dx++) {
            for (int dy = -2; dy <= 4; dy++) {
                for (int dz = -4; dz <= 4; dz++) {
                    BlockState s = level.getBlockState(worldPosition.offset(dx, dy, dz));
                    if (s.is(BlockTags.LEAVES)) {
                        leafCount += 0.75F;
                    } else if (s.is(BlockTags.CROPS)) {
                        leafCount += 0.5F;
                    }
                }
            }
        }
        if (!OxygenAtmosphereManager.isVacuumDimension(level)) {
            leafCount = Math.max(leafCount, 5.0F);
        }
        return Math.min(MAX_COLLECT, Math.round(leafCount));
    }

    @Override
    public void serverTick() {
        if (level == null) return;
        dischargeBatterySlot(0, 150);
        if (scanCooldown <= 0) {
            scanCooldown = 20;
            lastCollectionRate = computeCollectionRate();
        } else {
            scanCooldown--;
        }
        boolean active = lastCollectionRate > 0 && energyStorage.getEnergyStored() >= ENERGY_PER_TICK;
        if (active) {
            energyStorage.extractInternal(ENERGY_PER_TICK, false);
            addOxygenInternal(lastCollectionRate);
            setLit(true);
        } else {
            setLit(false);
        }
        pushOxygenToNeighbors(MAX_COLLECT);
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new OxygenCollectorMenu(containerId, playerInventory, this);
    }
}