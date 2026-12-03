/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.planets.mars.items.CargoRocketItem;
import micdoodle8.mods.galacticraft.planets.mars.items.Tier2RocketItem;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class MarsItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Constants.MOD_ID_PLANETS);
    private static final List<DeferredItem<? extends Item>> TAB_ITEMS = new ArrayList<>();

    // Materials & Progression Items
    public static final DeferredItem<Item> DESH_RAW = registerBasic("desh_raw");
    public static final DeferredItem<Item> DESH_INGOT = registerBasic("desh_ingot");
    public static final DeferredItem<Item> DESH_STICK = registerBasic("desh_stick");
    public static final DeferredItem<Item> COMPRESSED_DESH = registerBasic("compressed_desh");
    public static final DeferredItem<Item> HEAVY_PLATING_T2 = registerBasic("heavy_plating_t2");
    public static final DeferredItem<Item> CARBON_FRAGMENTS = registerBasic("carbon_fragments");
    public static final DeferredItem<Item> ROCKET_FINS_T2 = registerBasic("rocket_fins_t2");
    public static final DeferredItem<Item> DUNGEON_KEY_T2 = registerItem("dungeon_key_t2",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> SCHEMATIC_ROCKET_T3 = registerItem("schematic_rocket_t3",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> SCHEMATIC_CARGO_ROCKET = registerItem("schematic_rocket_cargo",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> SCHEMATIC_ASTRO_MINER = registerItem("schematic_astro_miner",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> SLIMELING_CARGO_BAG = registerItem("slimeling_cargo_bag",
            () -> new Item(new Item.Properties().stacksTo(1)));

    // Fluid Buckets
    public static final DeferredItem<BucketItem> BUCKET_SLUDGE = registerItem("bucket_sludge",
            () -> new BucketItem(MarsFluids.SLUDGE_STILL.get(), new Item.Properties()
                    .craftRemainder(Items.BUCKET)
                    .stacksTo(1)));
    public static final DeferredItem<BucketItem> BUCKET_METHANE = registerItem("bucket_methane",
            () -> new BucketItem(MarsFluids.METHANE_STILL.get(), new Item.Properties()
                    .craftRemainder(Items.BUCKET)
                    .stacksTo(1)));

    // Desh Tools
    public static final DeferredItem<PickaxeItem> DESH_PICKAXE = registerItem("desh_pickaxe",
            () -> new PickaxeItem(MarsToolTiers.DESH, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(MarsToolTiers.DESH, 1.0F, -2.8F))));
    public static final DeferredItem<AxeItem> DESH_AXE = registerItem("desh_axe",
            () -> new AxeItem(MarsToolTiers.DESH, new Item.Properties()
                    .attributes(AxeItem.createAttributes(MarsToolTiers.DESH, 6.0F, -3.0F))));
    public static final DeferredItem<ShovelItem> DESH_SHOVEL = registerItem("desh_shovel",
            () -> new ShovelItem(MarsToolTiers.DESH, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(MarsToolTiers.DESH, 1.5F, -3.0F))));
    public static final DeferredItem<HoeItem> DESH_HOE = registerItem("desh_hoe",
            () -> new HoeItem(MarsToolTiers.DESH, new Item.Properties()
                    .attributes(HoeItem.createAttributes(MarsToolTiers.DESH, -2.5F, -1.0F))));
    public static final DeferredItem<SwordItem> DESH_SWORD = registerItem("desh_sword",
            () -> new SwordItem(MarsToolTiers.DESH, new Item.Properties()
                    .attributes(SwordItem.createAttributes(MarsToolTiers.DESH, 3, -2.4F))));

    // Desh Armor (durability multiplier 42 matches Legacy Mars ARMORDESH)
    public static final DeferredItem<ArmorItem> DESH_HELMET = registerItem("desh_helmet",
            () -> new ArmorItem(MarsArmorMaterials.DESH, ArmorItem.Type.HELMET, new Item.Properties()
                    .durability(ArmorItem.Type.HELMET.getDurability(42))));
    public static final DeferredItem<ArmorItem> DESH_CHESTPLATE = registerItem("desh_chestplate",
            () -> new ArmorItem(MarsArmorMaterials.DESH, ArmorItem.Type.CHESTPLATE, new Item.Properties()
                    .durability(ArmorItem.Type.CHESTPLATE.getDurability(42))));
    public static final DeferredItem<ArmorItem> DESH_LEGGINGS = registerItem("desh_leggings",
            () -> new ArmorItem(MarsArmorMaterials.DESH, ArmorItem.Type.LEGGINGS, new Item.Properties()
                    .durability(ArmorItem.Type.LEGGINGS.getDurability(42))));
    public static final DeferredItem<ArmorItem> DESH_BOOTS = registerItem("desh_boots",
            () -> new ArmorItem(MarsArmorMaterials.DESH, ArmorItem.Type.BOOTS, new Item.Properties()
                    .durability(ArmorItem.Type.BOOTS.getDurability(42))));

    // Tier 2 Vehicles & Mars Spawn Eggs
    public static final DeferredItem<Tier2RocketItem> ROCKET_T2 = registerItem("rocket_t2",
            () -> new Tier2RocketItem(new Item.Properties()));
    public static final DeferredItem<CargoRocketItem> CARGO_ROCKET = registerItem("cargo_rocket",
            () -> new CargoRocketItem(new Item.Properties()));
    public static final DeferredItem<DeferredSpawnEggItem> SPAWN_EGG_SLUDGELING = registerItem("sludgeling_spawn_egg",
            () -> new DeferredSpawnEggItem(MarsEntities.SLUDGELING, 0x3A5F0B, 0x76B947, new Item.Properties()));
    public static final DeferredItem<DeferredSpawnEggItem> SPAWN_EGG_SLIMELING = registerItem("slimeling_spawn_egg",
            () -> new DeferredSpawnEggItem(MarsEntities.SLIMELING, 0x36D84A, 0x86F48D, new Item.Properties()));
    public static final DeferredItem<DeferredSpawnEggItem> SPAWN_EGG_CREEPER_BOSS = registerItem("creeper_boss_spawn_egg",
            () -> new DeferredSpawnEggItem(MarsEntities.CREEPER_BOSS, 0x0DA70B, 0xD4B012, new Item.Properties()));

    private MarsItems() {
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
