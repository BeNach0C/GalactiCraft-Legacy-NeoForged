/*
 * Copyright (c) 2024 micdoodle8
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */
package micdoodle8.mods.galacticraft.core.tile;

import micdoodle8.mods.galacticraft.core.inventory.OxygenCompressorMenu;
import micdoodle8.mods.galacticraft.core.items.OxygenTankItem;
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

public class OxygenCompressorBlockEntity extends AbstractOxygenMachineBlockEntity {
    public static final int CAPACITY = 1_200;
    public static final int ENERGY_PER_TICK = 15;
    public static final int OXYGEN_CAPACITY = 1_200;
    public static final int FILL_RATE = 20;

    private final Supplier<? extends MenuType<?>> menuTypeSupplier;

    public OxygenCompressorBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, Supplier<? extends MenuType<?>> menuType) {
        super(type, pos, state, 3, CAPACITY, 150, 0, OXYGEN_CAPACITY);
        this.menuTypeSupplier = menuType;
    }

    public MenuType<?> getMenuType() {
        return menuTypeSupplier.get();
    }

    @Override
    protected boolean isItemValid(int slot, ItemStack stack) {
        switch (slot) {
            case 0:
                return stack.getItem() instanceof OxygenTankItem;
            case 1:
                return isEnergyItem(stack);
            case 2:
                return stack.getItem() instanceof micdoodle8.mods.galacticraft.core.items.InfiniteOxygenCanisterItem
                        || (stack.getItem() instanceof OxygenTankItem tank && tank.getOxygenStored(stack) > 0);
            default:
                return false;
        }
    }

    @Override
    public void serverTick() {
        if (level == null) return;
        dischargeBatterySlot(1, 150);
        drainOxygenItemSlot(2, 50);
        boolean active = false;
        ItemStack targetTank = inventory.getStackInSlot(0);
        if (targetTank.getItem() instanceof OxygenTankItem tankItem && energyStorage.getEnergyStored() >= ENERGY_PER_TICK) {
            int stored = tankItem.getOxygenStored(targetTank);
            int space = tankItem.getMaxOxygen() - stored;
            if (space > 0 && oxygenTank.getFluidAmount() > 0) {
                int transfer = Math.min(FILL_RATE, Math.min(space, oxygenTank.getFluidAmount()));
                if (transfer > 0 && drainOxygenInternal(transfer) == transfer) {
                    tankItem.setOxygenStored(targetTank, stored + transfer);
                    energyStorage.extractInternal(ENERGY_PER_TICK, false);
                    active = true;
                    setChanged();
                }
            }
        }
        setLit(active);
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new OxygenCompressorMenu(containerId, playerInventory, this);
    }
}