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
import micdoodle8.mods.galacticraft.core.tile.AbstractOxygenMachineBlockEntity;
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
        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, GCBlockEntities.LANDING_PAD.get(), (be, side) -> be.getFluidHandler());
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, GCBlockEntities.NASA_WORKBENCH.get(), (be, side) -> be.getInventory());

        registerOxygenMachine(event, GCBlockEntities.OXYGEN_COLLECTOR.get(), true);
        registerOxygenMachine(event, GCBlockEntities.OXYGEN_STORAGE_MODULE.get(), false);
        registerOxygenMachine(event, GCBlockEntities.OXYGEN_COMPRESSOR.get(), true);
        registerOxygenMachine(event, GCBlockEntities.OXYGEN_DECOMPRESSOR.get(), true);
        registerOxygenMachine(event, GCBlockEntities.OXYGEN_DISTRIBUTOR.get(), true);
        registerOxygenMachine(event, GCBlockEntities.OXYGEN_SEALER.get(), true);

        event.registerItem(Capabilities.EnergyStorage.ITEM, (stack, ctx) -> BatteryItem.createEnergyStorage(stack), GCItems.BATTERY.get());
        event.registerItem(Capabilities.EnergyStorage.ITEM, (stack, ctx) -> InfiniteBatteryItem.createEnergyStorage(stack), GCItems.INFINITE_BATTERY.get());
        event.registerItem(Capabilities.FluidHandler.ITEM, (stack, ctx) -> micdoodle8.mods.galacticraft.core.items.LiquidCanisterItem.createFluidHandler(stack),
                GCItems.EMPTY_LIQUID_CANISTER.get(), GCItems.OIL_CANISTER.get(), GCItems.FUEL_CANISTER.get());
    }

    private static <T extends AbstractMachineBlockEntity> void registerMachine(
            RegisterCapabilitiesEvent event, BlockEntityType<T> type, boolean exposeEnergy) {
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, type, (be, side) -> be.getInventory());
        if (exposeEnergy) {
            event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, type, (be, side) -> be.getEnergyStorage());
        }
    }

    private static <T extends AbstractOxygenMachineBlockEntity> void registerOxygenMachine(
            RegisterCapabilitiesEvent event, BlockEntityType<T> type, boolean exposeEnergy) {
        registerMachine(event, type, exposeEnergy);
        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, type, (be, side) -> be.getFluidHandler());
    }
}
