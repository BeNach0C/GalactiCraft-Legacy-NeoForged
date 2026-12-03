/*
 * Copyright (c) 2023-2024, MicDoodle8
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

import micdoodle8.mods.galacticraft.core.inventory.OxygenDecompressorMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class OxygenDecompressorBlockEntity extends AbstractOxygenMachineBlockEntity {
    public static final int CAPACITY = 1_200;
    public static final int ENERGY_PER_TICK = 15;
    public static final int OXYGEN_CAPACITY = 1_200;
    public static final int DRAIN_RATE = 10;
    public static final int PUSH_RATE = 100;

    private final Supplier<? extends MenuType<?>> menuTypeSupplier;

    public OxygenDecompressorBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, Supplier<? extends MenuType<?>> menuType) {
        super(type, pos, state, 2, CAPACITY, 150, 0, OXYGEN_CAPACITY);
        this.menuTypeSupplier = menuType;
    }

    public MenuType<?> getMenuType() {
        return menuTypeSupplier.get();
    }

    @Override
    protected boolean isItemValid(int slot, ItemStack stack) {
        switch (slot) {
            case 0:
                return isOxygenSupplyItem(stack);
            case 1:
                return isEnergyItem(stack);
            default:
                return false;
        }
    }

    @Override
    public void serverTick() {
        if (level == null) return;
        dischargeBatterySlot(1, 150);
        boolean active = false;
        if (energyStorage.getEnergyStored() >= ENERGY_PER_TICK && oxygenTank.getSpace() > 0) {
            int before = oxygenTank.getFluidAmount();
            drainOxygenItemSlot(0, DRAIN_RATE);
            if (oxygenTank.getFluidAmount() > before) {
                energyStorage.extractInternal(ENERGY_PER_TICK, false);
                active = true;
            }
        }
        pushOxygenToNeighbors(PUSH_RATE);
        setLit(active);
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new OxygenDecompressorMenu(containerId, playerInventory, this);
    }
}