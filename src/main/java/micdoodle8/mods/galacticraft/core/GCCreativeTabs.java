/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class GCCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Constants.MOD_ID_CORE);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> BLOCKS_TAB = TABS.register("galacticraft_blocks",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.galacticraftcore.blocks"))
                    .icon(() -> new ItemStack(GCBlocks.DECO_BLOCK_0.get()))
                    .displayItems((parameters, output) ->
                            GCBlocks.getTabItems().forEach(item -> output.accept(item.get())))
                    .build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ITEMS_TAB = TABS.register("galacticraft_items",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.galacticraftcore.items"))
                    .withTabsBefore(BLOCKS_TAB.getKey())
                    .icon(() -> new ItemStack(GCItems.INGOT_COPPER.get()))
                    .displayItems((parameters, output) -> {
                        GCItems.getTabItems().forEach(item -> output.accept(item.get()));
                        for (var tank : java.util.List.of(
                                GCItems.OXYGEN_TANK_LIGHT.get(),
                                GCItems.OXYGEN_TANK_MEDIUM.get(),
                                GCItems.OXYGEN_TANK_HEAVY.get())) {
                            ItemStack empty = new ItemStack(tank);
                            tank.setOxygenStored(empty, 0);
                            output.accept(empty);
                        }
                    })
                    .build());

    private GCCreativeTabs() {
    }

    public static void register(IEventBus modEventBus) {
        TABS.register(modEventBus);
    }
}
