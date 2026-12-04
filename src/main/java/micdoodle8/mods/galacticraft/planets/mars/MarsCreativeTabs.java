/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsBlocks;
import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsItems;
import micdoodle8.mods.galacticraft.planets.venus.VenusBlocks;
import micdoodle8.mods.galacticraft.planets.venus.VenusItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class MarsCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Constants.MOD_ID_PLANETS);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> PLANETS_TAB = TABS.register("galacticraft_planets",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.galacticraftplanets"))
                    .icon(() -> new ItemStack(MarsItems.DESH_INGOT.get()))
                    .displayItems((parameters, output) -> {
                        MarsBlocks.getTabItems().forEach(item -> output.accept(item.get()));
                        MarsItems.getTabItems().forEach(item -> output.accept(item.get()));
                        AsteroidsBlocks.getTabItems().forEach(item -> output.accept(item.get()));
                        AsteroidsItems.getTabItems().forEach(item -> output.accept(item.get()));
                        VenusBlocks.getTabItems().forEach(item -> output.accept(item.get()));
                        VenusItems.getTabItems().forEach(item -> output.accept(item.get()));
                    })
                    .build());

    private MarsCreativeTabs() {
    }

    public static void register(IEventBus modEventBus) {
        TABS.register(modEventBus);
    }
}
