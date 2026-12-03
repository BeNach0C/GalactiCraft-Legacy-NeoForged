/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core;

import micdoodle8.mods.galacticraft.core.inventory.CircuitFabricatorMenu;
import micdoodle8.mods.galacticraft.core.inventory.CoalGeneratorMenu;
import micdoodle8.mods.galacticraft.core.inventory.ElectricCompressorMenu;
import micdoodle8.mods.galacticraft.core.inventory.ElectricFurnaceMenu;
import micdoodle8.mods.galacticraft.core.inventory.EnergyStorageMenu;
import micdoodle8.mods.galacticraft.core.inventory.ExtendedInventoryMenu;
import micdoodle8.mods.galacticraft.core.inventory.FuelLoaderMenu;
import micdoodle8.mods.galacticraft.core.inventory.IngotCompressorMenu;
import micdoodle8.mods.galacticraft.core.inventory.NasaWorkbenchMenu;
import micdoodle8.mods.galacticraft.core.inventory.OxygenCollectorMenu;
import micdoodle8.mods.galacticraft.core.inventory.OxygenCompressorMenu;
import micdoodle8.mods.galacticraft.core.inventory.OxygenDecompressorMenu;
import micdoodle8.mods.galacticraft.core.inventory.OxygenDistributorMenu;
import micdoodle8.mods.galacticraft.core.inventory.OxygenSealerMenu;
import micdoodle8.mods.galacticraft.core.inventory.OxygenStorageModuleMenu;
import micdoodle8.mods.galacticraft.core.inventory.RefineryMenu;
import micdoodle8.mods.galacticraft.core.inventory.SolarPanelMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class GCMenus {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, Constants.MOD_ID_CORE);

    public static final DeferredHolder<MenuType<?>, MenuType<CoalGeneratorMenu>> COAL_GENERATOR =
            MENUS.register("coal_generator", () -> IMenuTypeExtension.create(CoalGeneratorMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<IngotCompressorMenu>> COMPRESSOR =
            MENUS.register("compressor", () -> IMenuTypeExtension.create(IngotCompressorMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<ElectricCompressorMenu>> ELECTRIC_COMPRESSOR =
            MENUS.register("electric_compressor", () -> IMenuTypeExtension.create(ElectricCompressorMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<SolarPanelMenu>> SOLAR_PANEL =
            MENUS.register("solar_panel", () -> IMenuTypeExtension.create(SolarPanelMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<EnergyStorageMenu>> ENERGY_STORAGE =
            MENUS.register("energy_storage", () -> IMenuTypeExtension.create(EnergyStorageMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<ElectricFurnaceMenu>> ELECTRIC_FURNACE =
            MENUS.register("electric_furnace", () -> IMenuTypeExtension.create(ElectricFurnaceMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<CircuitFabricatorMenu>> CIRCUIT_FABRICATOR =
            MENUS.register("circuit_fabricator", () -> IMenuTypeExtension.create(CircuitFabricatorMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<RefineryMenu>> REFINERY =
            MENUS.register("refinery", () -> IMenuTypeExtension.create(RefineryMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<FuelLoaderMenu>> FUEL_LOADER =
            MENUS.register("fuel_loader", () -> IMenuTypeExtension.create(FuelLoaderMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<ExtendedInventoryMenu>> EXTENDED_INVENTORY =
            MENUS.register("extended_inventory", () -> IMenuTypeExtension.create(ExtendedInventoryMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<OxygenCollectorMenu>> OXYGEN_COLLECTOR =
            MENUS.register("oxygen_collector", () -> IMenuTypeExtension.create(OxygenCollectorMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<OxygenStorageModuleMenu>> OXYGEN_STORAGE_MODULE =
            MENUS.register("oxygen_storage_module", () -> IMenuTypeExtension.create(OxygenStorageModuleMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<OxygenCompressorMenu>> OXYGEN_COMPRESSOR =
            MENUS.register("oxygen_compressor", () -> IMenuTypeExtension.create(OxygenCompressorMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<OxygenDecompressorMenu>> OXYGEN_DECOMPRESSOR =
            MENUS.register("oxygen_decompressor", () -> IMenuTypeExtension.create(OxygenDecompressorMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<OxygenDistributorMenu>> OXYGEN_DISTRIBUTOR =
            MENUS.register("oxygen_distributor", () -> IMenuTypeExtension.create(OxygenDistributorMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<OxygenSealerMenu>> OXYGEN_SEALER =
            MENUS.register("oxygen_sealer", () -> IMenuTypeExtension.create(OxygenSealerMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<NasaWorkbenchMenu>> NASA_WORKBENCH =
            MENUS.register("nasa_workbench", () -> IMenuTypeExtension.create(NasaWorkbenchMenu::new));

    private GCMenus() {
    }

    public static void register(IEventBus modEventBus) {
        MENUS.register(modEventBus);
    }
}
