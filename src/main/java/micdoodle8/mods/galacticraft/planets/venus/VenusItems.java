/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.planets.venus.items.AtomicBatteryItem;
import micdoodle8.mods.galacticraft.planets.venus.items.VolcanicPickaxeItem;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class VenusItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Constants.MOD_ID_PLANETS);
    private static final List<DeferredItem<? extends Item>> TAB_ITEMS = new ArrayList<>();

    // Venus Materials & Endgame Items
    public static final DeferredItem<Item> SHIELD_CONTROLLER = registerItem("shield_controller",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> INGOT_LEAD = registerBasic("ingot_lead");
    public static final DeferredItem<Item> RADIOISOTOPE_CORE = registerBasic("radioisotope_core");
    public static final DeferredItem<Item> THERMAL_FABRIC = registerBasic("thermal_fabric");
    public static final DeferredItem<Item> SOLAR_DUST = registerBasic("solar_dust");
    public static final DeferredItem<Item> SOLAR_ARRAY_WAFER = registerBasic("thin_solar_wafer");
    public static final DeferredItem<Item> SOLAR_MODULE_2 = registerBasic("solar_module_2");
    public static final DeferredItem<Item> THERMAL_CLOTH_T2 = registerBasic("thermal_cloth_t2");
    public static final DeferredItem<AtomicBatteryItem> ATOMIC_BATTERY = registerItem("atomic_battery",
            () -> new AtomicBatteryItem(new Item.Properties()));
    public static final DeferredItem<VolcanicPickaxeItem> VOLCANIC_PICKAXE = registerItem("volcanic_pickaxe",
            () -> new VolcanicPickaxeItem(new Item.Properties()));
    public static final DeferredItem<Item> DUNGEON_KEY_T3 = registerItem("dungeon_key_t3",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<BucketItem> BUCKET_SULPHURIC_ACID = registerItem("bucket_sulphuric_acid",
            () -> new BucketItem(VenusFluids.SULPHURIC_ACID_STILL.get(), new Item.Properties()
                    .craftRemainder(Items.BUCKET)
                    .stacksTo(1)));

    // Tier 2 Thermal Padding Armor (protects against Venus heat)
    public static final DeferredItem<ArmorItem> THERMAL_HELMET_T2 = registerItem("thermal_helmet_t2",
            () -> new ArmorItem(VenusArmorMaterials.THERMAL_PADDING_T2, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(24))));
    public static final DeferredItem<ArmorItem> THERMAL_CHESTPLATE_T2 = registerItem("thermal_chestplate_t2",
            () -> new ArmorItem(VenusArmorMaterials.THERMAL_PADDING_T2, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(24))));
    public static final DeferredItem<ArmorItem> THERMAL_LEGGINGS_T2 = registerItem("thermal_leggings_t2",
            () -> new ArmorItem(VenusArmorMaterials.THERMAL_PADDING_T2, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(24))));
    public static final DeferredItem<ArmorItem> THERMAL_BOOTS_T2 = registerItem("thermal_boots_t2",
            () -> new ArmorItem(VenusArmorMaterials.THERMAL_PADDING_T2, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(24))));

    // Venus Spawn Eggs
    public static final DeferredItem<DeferredSpawnEggItem> SPAWN_EGG_JUICER = registerItem("juicer_spawn_egg",
            () -> new DeferredSpawnEggItem(VenusEntities.JUICER, 0x2B241A, 0xD4B638, new Item.Properties()));
    public static final DeferredItem<DeferredSpawnEggItem> SPAWN_EGG_SPIDER_QUEEN = registerItem("spider_queen_spawn_egg",
            () -> new DeferredSpawnEggItem(VenusEntities.SPIDER_QUEEN, 0x3D134B, 0xA93DE0, new Item.Properties()));

    private VenusItems() {
    }

    private static DeferredItem<Item> registerBasic(String name) {
        return registerItem(name, () -> new Item(new Item.Properties()));
    }

    public static <T extends Item> DeferredItem<T> registerItem(String name, Supplier<T> itemSupplier) {
        DeferredItem<T> item = ITEMS.register(name, itemSupplier);
        TAB_ITEMS.add(item);
        return item;
    }

    public static List<DeferredItem<? extends Item>> getTabItems() {
        return Collections.unmodifiableList(TAB_ITEMS);
    }

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
