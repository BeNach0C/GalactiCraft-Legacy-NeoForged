/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.planets.asteroids.items.AstroMinerItem;
import micdoodle8.mods.galacticraft.planets.asteroids.items.GrappleHookItem;
import micdoodle8.mods.galacticraft.planets.asteroids.items.Tier3RocketItem;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class AsteroidsItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Constants.MOD_ID_PLANETS);
    private static final List<DeferredItem<? extends Item>> TAB_ITEMS = new ArrayList<>();

    // Asteroids Materials & Tier 3 Progression Parts
    public static final DeferredItem<Item> TITANIUM_INGOT = registerBasic("titanium_ingot");
    public static final DeferredItem<Item> SHARD_IRON = registerBasic("shard_iron");
    public static final DeferredItem<Item> SHARD_TITANIUM = registerBasic("shard_titanium");
    public static final DeferredItem<Item> DUST_TITANIUM = registerBasic("dust_titanium");
    public static final DeferredItem<Item> COMPRESSED_TITANIUM = registerBasic("compressed_titanium");
    public static final DeferredItem<Item> HEAVY_PLATING_T3 = registerBasic("heavy_plating_t3");
    public static final DeferredItem<Item> HEAVY_NOSE_CONE = registerBasic("heavy_nose_cone");
    public static final DeferredItem<Item> ORION_DRIVE = registerBasic("orion_drive");
    public static final DeferredItem<Item> BEAM_CORE = registerBasic("beam_core");
    public static final DeferredItem<Item> ATMOSPHERIC_VALVE = registerBasic("atmospheric_valve");
    public static final DeferredItem<Item> THERMAL_CLOTH = registerBasic("thermal_cloth");
    public static final DeferredItem<Item> CANISTER_LOX = registerItem("canister_lox",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> CANISTER_LN2 = registerItem("canister_ln2",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> METHANE_CANISTER = registerItem("methane_canister",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> STRANGE_SEED = registerBasic("strange_seed");

    // Thermal Padding Armor
    public static final DeferredItem<ArmorItem> THERMAL_HELMET = registerItem("thermal_helmet",
            () -> new ArmorItem(AsteroidsArmorMaterials.THERMAL_PADDING, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(15))));
    public static final DeferredItem<ArmorItem> THERMAL_CHESTPLATE = registerItem("thermal_chestplate",
            () -> new ArmorItem(AsteroidsArmorMaterials.THERMAL_PADDING, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(15))));
    public static final DeferredItem<ArmorItem> THERMAL_LEGGINGS = registerItem("thermal_leggings",
            () -> new ArmorItem(AsteroidsArmorMaterials.THERMAL_PADDING, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(15))));
    public static final DeferredItem<ArmorItem> THERMAL_BOOTS = registerItem("thermal_boots",
            () -> new ArmorItem(AsteroidsArmorMaterials.THERMAL_PADDING, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(15))));

    // Titanium Tools
    public static final DeferredItem<PickaxeItem> TITANIUM_PICKAXE = registerItem("titanium_pickaxe",
            () -> new PickaxeItem(AsteroidsToolTiers.TITANIUM, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(AsteroidsToolTiers.TITANIUM, 1.0F, -2.8F))));
    public static final DeferredItem<AxeItem> TITANIUM_AXE = registerItem("titanium_axe",
            () -> new AxeItem(AsteroidsToolTiers.TITANIUM, new Item.Properties()
                    .attributes(AxeItem.createAttributes(AsteroidsToolTiers.TITANIUM, 5.0F, -3.0F))));
    public static final DeferredItem<ShovelItem> TITANIUM_SHOVEL = registerItem("titanium_shovel",
            () -> new ShovelItem(AsteroidsToolTiers.TITANIUM, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(AsteroidsToolTiers.TITANIUM, 1.5F, -3.0F))));
    public static final DeferredItem<HoeItem> TITANIUM_HOE = registerItem("titanium_hoe",
            () -> new HoeItem(AsteroidsToolTiers.TITANIUM, new Item.Properties()
                    .attributes(HoeItem.createAttributes(AsteroidsToolTiers.TITANIUM, -4.0F, 0.0F))));
    public static final DeferredItem<SwordItem> TITANIUM_SWORD = registerItem("titanium_sword",
            () -> new SwordItem(AsteroidsToolTiers.TITANIUM, new Item.Properties()
                    .attributes(SwordItem.createAttributes(AsteroidsToolTiers.TITANIUM, 4, -2.4F))));

    // Titanium Armor (multiplier 26 matches Legacy TOOL_TITANIUM/ARMOR_TITANIUM)
    public static final DeferredItem<ArmorItem> TITANIUM_HELMET = registerItem("titanium_helmet",
            () -> new ArmorItem(AsteroidsArmorMaterials.TITANIUM, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(26))));
    public static final DeferredItem<ArmorItem> TITANIUM_CHESTPLATE = registerItem("titanium_chestplate",
            () -> new ArmorItem(AsteroidsArmorMaterials.TITANIUM, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(26))));
    public static final DeferredItem<ArmorItem> TITANIUM_LEGGINGS = registerItem("titanium_leggings",
            () -> new ArmorItem(AsteroidsArmorMaterials.TITANIUM, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(26))));
    public static final DeferredItem<ArmorItem> TITANIUM_BOOTS = registerItem("titanium_boots",
            () -> new ArmorItem(AsteroidsArmorMaterials.TITANIUM, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(26))));

    // Tier 3 Vehicles & Gadgets
    public static final DeferredItem<Tier3RocketItem> ROCKET_T3 = registerItem("rocket_t3",
            () -> new Tier3RocketItem(new Item.Properties()));
    public static final DeferredItem<AstroMinerItem> ASTRO_MINER = registerItem("astro_miner",
            () -> new AstroMinerItem(new Item.Properties()));
    public static final DeferredItem<GrappleHookItem> GRAPPLE_HOOK = registerItem("grapple_hook",
            () -> new GrappleHookItem(new Item.Properties()));

    private AsteroidsItems() {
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
