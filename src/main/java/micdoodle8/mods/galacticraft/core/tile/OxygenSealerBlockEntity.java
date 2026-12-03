/*
 * MIT License
 *
 * Copyright (c) 2024 Micdoodle8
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

import micdoodle8.mods.galacticraft.core.atmosphere.OxygenAtmosphereManager;
import micdoodle8.mods.galacticraft.core.atmosphere.SealerFloodFill;
import micdoodle8.mods.galacticraft.core.inventory.OxygenSealerMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class OxygenSealerBlockEntity extends AbstractOxygenMachineBlockEntity {
    public static final int CAPACITY = 20_000;
    public static final int ENERGY_SEALED = 5;
    public static final int THERMAL_ENERGY = 20;
    public static final int OXYGEN_CAPACITY = 10_000;
    public static final int OXYGEN_SEALED = 2;
    public static final int OXYGEN_UNSEALED = 12;
    public static final int CHECK_INTERVAL = 40;

    private final Supplier<? extends MenuType<?>> menuTypeSupplier;
    private final Supplier<Item> thermalControllerSupplier;
    private int checkCooldown;
    private boolean sealed;
    private int sealedVolume;

    public OxygenSealerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, Supplier<? extends MenuType<?>> menuType, Supplier<Item> thermalController) {
        super(type, pos, state, 3, CAPACITY, 150, 0, OXYGEN_CAPACITY);
        this.menuTypeSupplier = menuType;
        this.thermalControllerSupplier = thermalController;
    }

    public MenuType<?> getMenuType() {
        return menuTypeSupplier.get();
    }

    public boolean isSealed() {
        return sealed;
    }

    public int getSealedVolume() {
        return sealedVolume;
    }

    @Override
    protected boolean isItemValid(int slot, ItemStack stack) {
        switch (slot) {
            case 0:
                return isEnergyItem(stack);
            case 1:
                return isOxygenSupplyItem(stack);
            case 2:
                return stack.is(thermalControllerSupplier.get());
            default:
                return false;
        }
    }

    @Override
    protected int getOxygenExtraDataCount() {
        return 2;
    }

    @Override
    protected int getOxygenExtraData(int index) {
        switch (index) {
            case 0:
                return sealed ? 1 : 0;
            case 1:
                return sealedVolume;
            default:
                return 0;
        }
    }

    @Override
    protected void setOxygenExtraData(int index, int value) {
        if (index == 0) {
            sealed = value != 0;
        } else if (index == 1) {
            sealedVolume = value;
        }
    }

    @Override
    public void serverTick() {
        if (level == null) return;
        dischargeBatterySlot(0, 150);
        drainOxygenItemSlot(1, 50);
        int energyDrain = !inventory.getStackInSlot(2).isEmpty() ? THERMAL_ENERGY : ENERGY_SEALED;
        int oxyDrain = sealed ? OXYGEN_SEALED : OXYGEN_UNSEALED;
        boolean hasPowerAndO2 = energyStorage.getEnergyStored() >= energyDrain && oxygenTank.getFluidAmount() >= oxyDrain;
        if (!hasPowerAndO2) {
            if (sealed || sealedVolume > 0) {
                sealed = false;
                sealedVolume = 0;
                OxygenAtmosphereManager.removeSeal(level, worldPosition);
            }
            setLit(false);
            return;
        }
        energyStorage.extractInternal(energyDrain, false);
        drainOxygenInternal(oxyDrain);
        if (checkCooldown <= 0) {
            checkCooldown = CHECK_INTERVAL;
            BlockPos start = worldPosition.above();
            SealerFloodFill.Result result = SealerFloodFill.floodFill(
                start,
                p -> SealerFloodFill.isBlockAirtight(level, p),
                level::isLoaded);
            if (result.sealed()) {
                sealed = true;
                sealedVolume = result.sealedPositions().size();
                OxygenAtmosphereManager.setSealedRoom(level, worldPosition, result.sealedPositions());
            } else {
                sealed = false;
                sealedVolume = 0;
                OxygenAtmosphereManager.removeSeal(level, worldPosition);
            }
        } else {
            checkCooldown--;
        }
        setLit(true);
    }

    @Override
    public void setRemoved() {
        super.setRemoved();
        if (level != null && !level.isClientSide) {
            OxygenAtmosphereManager.removeSeal(level, worldPosition);
        }
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new OxygenSealerMenu(containerId, playerInventory, this);
    }
}