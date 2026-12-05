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
import micdoodle8.mods.galacticraft.core.items.BatteryItem;
import micdoodle8.mods.galacticraft.core.items.BuggyItem;
import micdoodle8.mods.galacticraft.core.items.DungeonFinderItem;
import micdoodle8.mods.galacticraft.core.items.InfiniteBatteryItem;
import micdoodle8.mods.galacticraft.core.items.InfiniteOxygenCanisterItem;
import micdoodle8.mods.galacticraft.core.items.LiquidCanisterItem;
import micdoodle8.mods.galacticraft.core.items.OxygenTankItem;
import micdoodle8.mods.galacticraft.core.items.ParachuteItem;
import micdoodle8.mods.galacticraft.core.items.RocketItem;
import net.minecraft.world.food.FoodProperties;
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

public final class GCItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Constants.MOD_ID_CORE);
    private static final List<DeferredItem<? extends Item>> TAB_ITEMS = new ArrayList<>();

    private static final FoodProperties CHEESE_FOOD = new FoodProperties.Builder()
            .nutrition(1).saturationModifier(0.1F).build();
    private static final FoodProperties CHEESEBURGER_FOOD = new FoodProperties.Builder()
            .nutrition(8).saturationModifier(0.8F).build();
    private static final FoodProperties DEHYDRATED_APPLE_FOOD = new FoodProperties.Builder()
            .nutrition(4).saturationModifier(0.3F).build();
    private static final FoodProperties DEHYDRATED_CARROT_FOOD = new FoodProperties.Builder()
            .nutrition(3).saturationModifier(0.6F).build();
    private static final FoodProperties DEHYDRATED_MELON_FOOD = new FoodProperties.Builder()
            .nutrition(2).saturationModifier(0.3F).build();
    private static final FoodProperties DEHYDRATED_POTATO_FOOD = new FoodProperties.Builder()
            .nutrition(1).saturationModifier(0.3F).build();

    // ItemBasic flattened items (Legacy meta 0..20)
    public static final DeferredItem<Item> SOLAR_MODULE_0 = registerBasic("solar_module_0");
    public static final DeferredItem<Item> SOLAR_MODULE_1 = registerBasic("solar_module_1");
    public static final DeferredItem<Item> RAW_SILICON = registerBasic("raw_silicon");
    public static final DeferredItem<Item> INGOT_TIN = registerBasic("ingot_tin");
    public static final DeferredItem<Item> INGOT_ALUMINUM = registerBasic("ingot_aluminum");
    public static final DeferredItem<Item> COMPRESSED_COPPER = registerBasic("compressed_copper");
    public static final DeferredItem<Item> COMPRESSED_TIN = registerBasic("compressed_tin");
    public static final DeferredItem<Item> COMPRESSED_ALUMINUM = registerBasic("compressed_aluminum");
    public static final DeferredItem<Item> COMPRESSED_STEEL = registerBasic("compressed_steel");
    public static final DeferredItem<Item> COMPRESSED_BRONZE = registerBasic("compressed_bronze");
    public static final DeferredItem<Item> COMPRESSED_IRON = registerBasic("compressed_iron");
    public static final DeferredItem<Item> WAFER_SOLAR = registerBasic("wafer_solar");
    public static final DeferredItem<Item> WAFER_BASIC = registerBasic("wafer_basic");
    public static final DeferredItem<Item> WAFER_ADVANCED = registerBasic("wafer_advanced");
    public static final DeferredItem<Item> DEHYDRATED_APPLE = registerItem("dehydrated_apple",
            () -> new Item(new Item.Properties().food(DEHYDRATED_APPLE_FOOD)));
    public static final DeferredItem<Item> DEHYDRATED_CARROT = registerItem("dehydrated_carrot",
            () -> new Item(new Item.Properties().food(DEHYDRATED_CARROT_FOOD)));
    public static final DeferredItem<Item> DEHYDRATED_MELON = registerItem("dehydrated_melon",
            () -> new Item(new Item.Properties().food(DEHYDRATED_MELON_FOOD)));
    public static final DeferredItem<Item> DEHYDRATED_POTATO = registerItem("dehydrated_potato",
            () -> new Item(new Item.Properties().food(DEHYDRATED_POTATO_FOOD)));
    public static final DeferredItem<Item> FREQUENCY_MODULE = registerBasic("frequency_module");
    public static final DeferredItem<Item> AMBIENT_THERMAL_CONTROLLER = registerBasic("ambient_thermal_controller");

    // Core metals, meteorites, cheese, canisters & components
    public static final DeferredItem<Item> METEORIC_IRON_RAW = registerBasic("meteoric_iron_raw");
    public static final DeferredItem<Item> METEORIC_IRON_INGOT = registerBasic("meteoric_iron_ingot");
    public static final DeferredItem<Item> COMPRESSED_METEORIC_IRON = registerBasic("compressed_meteoric_iron");
    public static final DeferredItem<Item> METEOR_CHUNK = registerBasic("meteor_chunk");
    public static final DeferredItem<Item> METEOR_CHUNK_HOT = registerBasic("meteor_chunk_hot");
    public static final DeferredItem<Item> CHEESE_CURD = registerItem("cheese_curd",
            () -> new Item(new Item.Properties().food(CHEESE_FOOD)));
    public static final DeferredItem<Item> CHEESE_SLICE = registerItem("cheese_slice",
            () -> new Item(new Item.Properties().food(CHEESE_FOOD)));
    public static final DeferredItem<Item> CANISTER_TIN = registerBasic("canister_tin");
    public static final DeferredItem<Item> CANISTER_COPPER = registerBasic("canister_copper");
    public static final DeferredItem<LiquidCanisterItem> EMPTY_LIQUID_CANISTER = registerItem("empty_liquid_canister",
            () -> new LiquidCanisterItem(LiquidCanisterItem.CanisterType.EMPTY, new Item.Properties()));
    public static final DeferredItem<LiquidCanisterItem> OIL_CANISTER = registerItem("oil_canister",
            () -> new LiquidCanisterItem(LiquidCanisterItem.CanisterType.OIL, new Item.Properties()));
    public static final DeferredItem<LiquidCanisterItem> FUEL_CANISTER = registerItem("fuel_canister",
            () -> new LiquidCanisterItem(LiquidCanisterItem.CanisterType.FUEL, new Item.Properties()));
    public static final DeferredItem<Item> CANVAS = registerBasic("canvas");
    public static final DeferredItem<Item> FLAG_POLE = registerBasic("flag_pole");
    public static final DeferredItem<Item> WRENCH = registerItem("wrench",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> AIR_VENT = registerBasic("air_vent");
    public static final DeferredItem<Item> AIR_FAN = registerBasic("air_fan");
    public static final DeferredItem<Item> PRELAUNCH_CHECKLIST = registerItem("prelaunch_checklist",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> BUGGY_WHEEL = registerBasic("buggy_wheel");
    public static final DeferredItem<Item> BUGGY_SEAT = registerBasic("buggy_seat");
    public static final DeferredItem<Item> BUGGY_STORAGE = registerBasic("buggy_storage");
    public static final DeferredItem<Item> HEAVY_PLATING_T1 = registerBasic("heavy_plating");

    // Fluid buckets
    public static final DeferredItem<BucketItem> BUCKET_OIL = registerItem("bucket_oil",
            () -> new BucketItem(GCFluids.OIL_STILL.get(), new Item.Properties()
                    .craftRemainder(Items.BUCKET)
                    .stacksTo(1)));

    public static final DeferredItem<BucketItem> BUCKET_FUEL = registerItem("bucket_fuel",
            () -> new BucketItem(GCFluids.FUEL_STILL.get(), new Item.Properties()
                    .craftRemainder(Items.BUCKET)
                    .stacksTo(1)));

    // Batteries
    public static final DeferredItem<BatteryItem> BATTERY = registerItem("battery",
            () -> new BatteryItem(new Item.Properties()));
    public static final DeferredItem<InfiniteBatteryItem> INFINITE_BATTERY = registerItem("infinite_battery",
            () -> new InfiniteBatteryItem(new Item.Properties()));

    // Heavy-Duty Steel tools
    public static final DeferredItem<PickaxeItem> STEEL_PICKAXE = registerItem("steel_pickaxe",
            () -> new PickaxeItem(GCToolTiers.STEEL, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(GCToolTiers.STEEL, 1.0F, -2.8F))));
    public static final DeferredItem<AxeItem> STEEL_AXE = registerItem("steel_axe",
            () -> new AxeItem(GCToolTiers.STEEL, new Item.Properties()
                    .attributes(AxeItem.createAttributes(GCToolTiers.STEEL, 6.0F, -3.1F))));
    public static final DeferredItem<ShovelItem> STEEL_SHOVEL = registerItem("steel_shovel",
            () -> new ShovelItem(GCToolTiers.STEEL, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(GCToolTiers.STEEL, 1.5F, -3.0F))));
    public static final DeferredItem<HoeItem> STEEL_HOE = registerItem("steel_hoe",
            () -> new HoeItem(GCToolTiers.STEEL, new Item.Properties()
                    .attributes(HoeItem.createAttributes(GCToolTiers.STEEL, -2.0F, -1.0F))));
    public static final DeferredItem<SwordItem> STEEL_SWORD = registerItem("steel_sword",
            () -> new SwordItem(GCToolTiers.STEEL, new Item.Properties()
                    .attributes(SwordItem.createAttributes(GCToolTiers.STEEL, 3, -2.4F))));

    // Heavy-Duty Steel armor (durability multiplier 30 matches Legacy)
    public static final DeferredItem<ArmorItem> STEEL_HELMET = registerItem("steel_helmet",
            () -> new ArmorItem(GCArmorMaterials.STEEL, ArmorItem.Type.HELMET, new Item.Properties()
                    .durability(ArmorItem.Type.HELMET.getDurability(30))));
    public static final DeferredItem<ArmorItem> STEEL_CHESTPLATE = registerItem("steel_chestplate",
            () -> new ArmorItem(GCArmorMaterials.STEEL, ArmorItem.Type.CHESTPLATE, new Item.Properties()
                    .durability(ArmorItem.Type.CHESTPLATE.getDurability(30))));
    public static final DeferredItem<ArmorItem> STEEL_LEGGINGS = registerItem("steel_leggings",
            () -> new ArmorItem(GCArmorMaterials.STEEL, ArmorItem.Type.LEGGINGS, new Item.Properties()
                    .durability(ArmorItem.Type.LEGGINGS.getDurability(30))));
    public static final DeferredItem<ArmorItem> STEEL_BOOTS = registerItem("steel_boots",
            () -> new ArmorItem(GCArmorMaterials.STEEL, ArmorItem.Type.BOOTS, new Item.Properties()
                    .durability(ArmorItem.Type.BOOTS.getDurability(30))));

    // Phase 3 Oxygen & Life Support Gear
    public static final DeferredItem<Item> OXYGEN_MASK = registerItem("oxygen_mask",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> OXYGEN_GEAR = registerItem("oxygen_gear",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> OXYGEN_CONCENTRATOR = registerBasic("oxygen_concentrator");
    public static final DeferredItem<OxygenTankItem> OXYGEN_TANK_LIGHT = registerItem("oxygen_tank_light",
            () -> new OxygenTankItem(900, new Item.Properties()));
    public static final DeferredItem<OxygenTankItem> OXYGEN_TANK_MEDIUM = registerItem("oxygen_tank_medium",
            () -> new OxygenTankItem(1800, new Item.Properties()));
    public static final DeferredItem<OxygenTankItem> OXYGEN_TANK_HEAVY = registerItem("oxygen_tank_heavy",
            () -> new OxygenTankItem(2700, new Item.Properties()));
    public static final DeferredItem<InfiniteOxygenCanisterItem> INFINITE_OXYGEN_CANISTER = registerItem("infinite_oxygen_canister",
            () -> new InfiniteOxygenCanisterItem(new Item.Properties()));

    public static final DeferredItem<ParachuteItem> PARACHUTE_PLAIN = registerParachute("parachute_plain");
    public static final DeferredItem<ParachuteItem> PARACHUTE_BLACK = registerParachute("parachute_black");
    public static final DeferredItem<ParachuteItem> PARACHUTE_BLUE = registerParachute("parachute_blue");
    public static final DeferredItem<ParachuteItem> PARACHUTE_BROWN = registerParachute("parachute_brown");
    public static final DeferredItem<ParachuteItem> PARACHUTE_DARKBLUE = registerParachute("parachute_darkblue");
    public static final DeferredItem<ParachuteItem> PARACHUTE_DARKGRAY = registerParachute("parachute_darkgray");
    public static final DeferredItem<ParachuteItem> PARACHUTE_DARKGREEN = registerParachute("parachute_darkgreen");
    public static final DeferredItem<ParachuteItem> PARACHUTE_GRAY = registerParachute("parachute_gray");
    public static final DeferredItem<ParachuteItem> PARACHUTE_LIME = registerParachute("parachute_lime");
    public static final DeferredItem<ParachuteItem> PARACHUTE_MAGENTA = registerParachute("parachute_magenta");
    public static final DeferredItem<ParachuteItem> PARACHUTE_ORANGE = registerParachute("parachute_orange");
    public static final DeferredItem<ParachuteItem> PARACHUTE_PINK = registerParachute("parachute_pink");
    public static final DeferredItem<ParachuteItem> PARACHUTE_PURPLE = registerParachute("parachute_purple");
    public static final DeferredItem<ParachuteItem> PARACHUTE_RED = registerParachute("parachute_red");
    public static final DeferredItem<ParachuteItem> PARACHUTE_TEAL = registerParachute("parachute_teal");
    public static final DeferredItem<ParachuteItem> PARACHUTE_YELLOW = registerParachute("parachute_yellow");

    // Phase 4 Rocket Parts, Schematics & Moon Items
    public static final DeferredItem<Item> NOSE_CONE = registerBasic("nose_cone");
    public static final DeferredItem<Item> ROCKET_FINS = registerBasic("rocket_fins");
    public static final DeferredItem<Item> ROCKET_ENGINE_T1 = registerBasic("rocket_engine_t1");
    public static final DeferredItem<Item> ROCKET_BOOSTER_T1 = registerBasic("rocket_booster_t1");
    public static final DeferredItem<Item> SCHEMATIC_BUGGY = registerItem("schematic_buggy",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> SCHEMATIC_ROCKET_T2 = registerItem("schematic_rocket_t2",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> DUNGEON_KEY_T1 = registerItem("dungeon_key_t1",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<DungeonFinderItem> DUNGEON_FINDER = registerItem("dungeon_finder",
            () -> new DungeonFinderItem(new Item.Properties()));
    public static final DeferredItem<Item> CHEESEBURGER = registerItem("cheeseburger",
            () -> new Item(new Item.Properties().food(CHEESEBURGER_FOOD)));
    public static final DeferredItem<RocketItem> ROCKET_T1 = registerItem("rocket_t1",
            () -> new RocketItem(new Item.Properties()));
    public static final DeferredItem<BuggyItem> BUGGY = registerItem("buggy",
            () -> new BuggyItem(new Item.Properties()));

    // Phase 6 Spawn Eggs
    public static final DeferredItem<DeferredSpawnEggItem> SPAWN_EGG_EVOLVED_ZOMBIE = registerItem("evolved_zombie_spawn_egg",
            () -> new DeferredSpawnEggItem(GCEntities.EVOLVED_ZOMBIE, 0x3A6B35, 0x4E8D45, new Item.Properties()));
    public static final DeferredItem<DeferredSpawnEggItem> SPAWN_EGG_EVOLVED_SKELETON = registerItem("evolved_skeleton_spawn_egg",
            () -> new DeferredSpawnEggItem(GCEntities.EVOLVED_SKELETON, 0xC1C1C1, 0x494949, new Item.Properties()));
    public static final DeferredItem<DeferredSpawnEggItem> SPAWN_EGG_EVOLVED_SPIDER = registerItem("evolved_spider_spawn_egg",
            () -> new DeferredSpawnEggItem(GCEntities.EVOLVED_SPIDER, 0x342D27, 0xA80E0E, new Item.Properties()));
    public static final DeferredItem<DeferredSpawnEggItem> SPAWN_EGG_EVOLVED_CREEPER = registerItem("evolved_creeper_spawn_egg",
            () -> new DeferredSpawnEggItem(GCEntities.EVOLVED_CREEPER, 0x0DA70B, 0x000000, new Item.Properties()));
    public static final DeferredItem<DeferredSpawnEggItem> SPAWN_EGG_EVOLVED_ENDERMAN = registerItem("evolved_enderman_spawn_egg",
            () -> new DeferredSpawnEggItem(GCEntities.EVOLVED_ENDERMAN, 0x161616, 0xCC00FA, new Item.Properties()));
    public static final DeferredItem<DeferredSpawnEggItem> SPAWN_EGG_ALIEN_VILLAGER = registerItem("alien_villager_spawn_egg",
            () -> new DeferredSpawnEggItem(GCEntities.ALIEN_VILLAGER, 0x467E66, 0x9BB59E, new Item.Properties()));
    public static final DeferredItem<DeferredSpawnEggItem> SPAWN_EGG_SKELETON_BOSS = registerItem("skeleton_boss_spawn_egg",
            () -> new DeferredSpawnEggItem(GCEntities.SKELETON_BOSS, 0x2B2B2B, 0x16A030, new Item.Properties()));

    private GCItems() {
    }

    private static DeferredItem<Item> registerBasic(String name) {
        return registerItem(name, () -> new Item(new Item.Properties()));
    }

    private static DeferredItem<ParachuteItem> registerParachute(String name) {
        return registerItem(name, () -> new ParachuteItem(new Item.Properties()));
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
