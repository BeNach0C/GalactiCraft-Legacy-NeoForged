/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class GCItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Constants.MOD_ID_CORE);
    private static final List<DeferredItem<? extends Item>> TAB_ITEMS = new ArrayList<>();

    // Seeded Golden References; remaining Phase 1 items added in Ticket 1C
    public static final DeferredItem<Item> RAW_SILICON = registerItem("raw_silicon",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> INGOT_COPPER = registerItem("ingot_copper",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<BucketItem> BUCKET_OIL = registerItem("bucket_oil",
            () -> new BucketItem(GCFluids.OIL_STILL.get(), new Item.Properties()
                    .craftRemainder(Items.BUCKET)
                    .stacksTo(1)));

    public static final DeferredItem<BucketItem> BUCKET_FUEL = registerItem("bucket_fuel",
            () -> new BucketItem(GCFluids.FUEL_STILL.get(), new Item.Properties()
                    .craftRemainder(Items.BUCKET)
                    .stacksTo(1)));

    private GCItems() {
    }

    public static <T extends Item> DeferredItem<T> registerItem(String name, Supplier<T> itemSupplier) {
        DeferredItem<T> item = ITEMS.register(name, itemSupplier);
        TAB_ITEMS.add(item);
        return item;
    }

    public static <T extends Item> DeferredItem<T> registerItemNoTab(String name, Supplier<T> itemSupplier) {
        return ITEMS.register(name, itemSupplier);
    }

    public static List<DeferredItem<? extends Item>> getTabItems() {
        return Collections.unmodifiableList(TAB_ITEMS);
    }

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
