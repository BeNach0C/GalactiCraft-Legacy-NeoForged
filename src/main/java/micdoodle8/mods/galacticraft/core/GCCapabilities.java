/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core;

import micdoodle8.mods.galacticraft.core.items.BatteryItem;
import micdoodle8.mods.galacticraft.core.items.InfiniteBatteryItem;
import micdoodle8.mods.galacticraft.core.tile.AbstractMachineBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

@EventBusSubscriber(modid = Constants.MOD_ID_CORE)
public final class GCCapabilities {
    private GCCapabilities() {
    }

    @SubscribeEvent
    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        registerMachine(event, GCBlockEntities.COAL_GENERATOR.get(), true);
        registerMachine(event, GCBlockEntities.COMPRESSOR.get(), false);
        registerMachine(event, GCBlockEntities.ELECTRIC_COMPRESSOR.get(), true);
        registerMachine(event, GCBlockEntities.SOLAR_PANEL.get(), true);
        registerMachine(event, GCBlockEntities.ENERGY_STORAGE_MODULE.get(), true);
        registerMachine(event, GCBlockEntities.ENERGY_STORAGE_CLUSTER.get(), true);
        registerMachine(event, GCBlockEntities.ELECTRIC_FURNACE.get(), true);
        registerMachine(event, GCBlockEntities.ELECTRIC_ARC_FURNACE.get(), true);
        registerMachine(event, GCBlockEntities.CIRCUIT_FABRICATOR.get(), true);
        registerMachine(event, GCBlockEntities.REFINERY.get(), true);
        registerMachine(event, GCBlockEntities.FUEL_LOADER.get(), true);

        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, GCBlockEntities.REFINERY.get(), (be, side) -> be.getFluidHandler());
        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, GCBlockEntities.FUEL_LOADER.get(), (be, side) -> be.getFluidHandler());

        event.registerItem(Capabilities.EnergyStorage.ITEM, (stack, ctx) -> BatteryItem.createEnergyStorage(stack), GCItems.BATTERY.get());
        event.registerItem(Capabilities.EnergyStorage.ITEM, (stack, ctx) -> InfiniteBatteryItem.createEnergyStorage(stack), GCItems.INFINITE_BATTERY.get());
    }

    private static <T extends AbstractMachineBlockEntity> void registerMachine(
            RegisterCapabilitiesEvent event, BlockEntityType<T> type, boolean exposeEnergy) {
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, type, (be, side) -> be.getInventory());
        if (exposeEnergy) {
            event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, type, (be, side) -> be.getEnergyStorage());
        }
    }
}
