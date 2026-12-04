/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.datagen;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.GCBlocks;
import micdoodle8.mods.galacticraft.core.GCItems;
import micdoodle8.mods.galacticraft.core.advancement.GCTriggers;
import micdoodle8.mods.galacticraft.core.dimension.GCDimensions;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.ChangeDimensionTrigger;
import net.minecraft.advancements.critereon.EnterBlockTrigger;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.critereon.PlayerTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.data.AdvancementProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

/**
 * Generates all 28 Galacticraft Legacy Core advancements under {@code data/galacticraftcore/advancement/galacticraft/}.
 */
public final class GCAdvancementProvider extends AdvancementProvider {
    public GCAdvancementProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> registries,
            ExistingFileHelper existingFileHelper) {
        super(output, registries, existingFileHelper, List.of(new CoreAdvancements()));
    }

    private static final class CoreAdvancements implements AdvancementGenerator {
        @Override
        public void generate(
                HolderLookup.Provider registries,
                Consumer<AdvancementHolder> saver,
                ExistingFileHelper existingFileHelper) {
            AdvancementHolder root = Advancement.Builder.advancement()
                    .display(
                            GCItems.ROCKET_T1.get(),
                            Component.translatable("advancement.galacticraft.root.title"),
                            Component.translatable("advancement.galacticraft.root.description"),
                            ResourceLocation.withDefaultNamespace("textures/block/stone.png"),
                            AdvancementType.TASK,
                            false,
                            false,
                            false)
                    .addCriterion("tick", PlayerTrigger.TriggerInstance.tick())
                    .save(saver, id("root"), existingFileHelper);

            AdvancementHolder coalGen = itemTask(
                    saver, existingFileHelper, "coal_generator", root,
                    GCBlocks.COAL_GENERATOR.get(), "advancement.galacticraft.coal_generator",
                    AdvancementType.TASK, "coal_generator", GCBlocks.COAL_GENERATOR.get());

            AdvancementHolder circuitFab = itemTask(
                    saver, existingFileHelper, "circuit_fabricator", coalGen,
                    GCBlocks.CIRCUIT_FABRICATOR.get(), "advancement.galacticraft.circuit_fabricator",
                    AdvancementType.TASK, "circuit_fabricator", GCBlocks.CIRCUIT_FABRICATOR.get());

            AdvancementHolder basicWafer = itemTask(
                    saver, existingFileHelper, "basic_wafer", circuitFab,
                    GCItems.WAFER_BASIC.get(), "advancement.galacticraft.basic_wafer",
                    AdvancementType.TASK, "basic_wafer", GCItems.WAFER_BASIC.get());

            itemTask(
                    saver, existingFileHelper, "advanced_wafer", basicWafer,
                    GCItems.WAFER_ADVANCED.get(), "advancement.galacticraft.advanced_wafer",
                    AdvancementType.TASK, "advanced_wafer", GCItems.WAFER_ADVANCED.get());

            AdvancementHolder basicSolar = itemTask(
                    saver, existingFileHelper, "basic_solar", basicWafer,
                    GCBlocks.SOLAR_BASIC.get(), "advancement.galacticraft.solar",
                    AdvancementType.TASK, "solar", GCBlocks.SOLAR_BASIC.get());

            itemTask(
                    saver, existingFileHelper, "advanced_solar", basicSolar,
                    GCBlocks.SOLAR_ADVANCED.get(), "advancement.galacticraft.advanced_solar",
                    AdvancementType.TASK, "advanced_solar", GCBlocks.SOLAR_ADVANCED.get());

            AdvancementHolder compressor = itemTask(
                    saver, existingFileHelper, "compressor", basicWafer,
                    GCBlocks.COMPRESSOR.get(), "advancement.galacticraft.compressor",
                    AdvancementType.TASK, "compressor", GCBlocks.COMPRESSOR.get());

            itemTask(
                    saver, existingFileHelper, "electric_compressor", compressor,
                    GCBlocks.ELECTRIC_COMPRESSOR.get(), "advancement.galacticraft.electric_compressor",
                    AdvancementType.TASK, "electric_compressor", GCBlocks.ELECTRIC_COMPRESSOR.get());

            AdvancementHolder workbench = itemTask(
                    saver, existingFileHelper, "rocket_workbench", compressor,
                    GCBlocks.NASA_WORKBENCH.get(), "advancement.galacticraft.rocket_workbench",
                    AdvancementType.TASK, "rocket_workbench", GCBlocks.NASA_WORKBENCH.get());

            AdvancementHolder rocketT1 = itemTask(
                    saver, existingFileHelper, "rocket_t1", workbench,
                    GCItems.ROCKET_T1.get(), "advancement.galacticraft.rocket_t1",
                    AdvancementType.TASK, "rocket_crafted", GCItems.ROCKET_T1.get());

            AdvancementHolder fuelLoader = itemTask(
                    saver, existingFileHelper, "fuel_loader", rocketT1,
                    GCBlocks.FUEL_LOADER.get(), "advancement.galacticraft.fuel_loader",
                    AdvancementType.TASK, "fuel_loader", GCBlocks.FUEL_LOADER.get());

            AdvancementHolder launchRocket = customTrigger(
                    saver, existingFileHelper, "launch_rocket", fuelLoader,
                    Items.FLINT_AND_STEEL, "advancement.galacticraft.launch_rocket",
                    AdvancementType.GOAL, "launched_rocket",
                    GCTriggers.LAUNCH_ROCKET.get().createCriterion(new GCTriggers.SimpleTrigger.Instance(Optional.empty())));

            AdvancementHolder moon = customTrigger(
                    saver, existingFileHelper, "moon", launchRocket,
                    GCBlocks.MOON_TURF.get(), "advancement.galacticraft.moon",
                    AdvancementType.CHALLENGE, "traveled_to_moon",
                    ChangeDimensionTrigger.TriggerInstance.changedDimensionTo(GCDimensions.MOON));

            AdvancementHolder moonDungeon = customTrigger(
                    saver, existingFileHelper, "moon_dungeon", moon,
                    GCBlocks.MOON_DUNGEON_BRICK.get(), "advancement.galacticraft.moon_dungeon",
                    AdvancementType.GOAL, "found_boss",
                    GCTriggers.FIND_MOON_BOSS.get().createCriterion(new GCTriggers.SimpleTrigger.Instance(Optional.empty())));

            AdvancementHolder keyT1 = itemTask(
                    saver, existingFileHelper, "key_t1", moonDungeon,
                    GCItems.DUNGEON_KEY_T1.get(), "advancement.galacticraft.dungeon_key_moon",
                    AdvancementType.CHALLENGE, "got_key", GCItems.DUNGEON_KEY_T1.get());

            AdvancementHolder buggySchematic = itemTask(
                    saver, existingFileHelper, "moon_buggy_schematic", keyT1,
                    GCItems.SCHEMATIC_BUGGY.get(), "advancement.galacticraft.moon_buggy_schematic",
                    AdvancementType.TASK, "got_schematic", GCItems.SCHEMATIC_BUGGY.get());

            itemTask(
                    saver, existingFileHelper, "moon_buggy", buggySchematic,
                    GCItems.BUGGY.get(), "advancement.galacticraft.moon_buggy",
                    AdvancementType.GOAL, "got_buggy", GCItems.BUGGY.get());

            AdvancementHolder spaceStation = customTrigger(
                    saver, existingFileHelper, "create_space_station", moon,
                    GCItems.CANISTER_TIN.get(), "advancement.galacticraft.create_space_station",
                    AdvancementType.GOAL, "create_space_station",
                    GCTriggers.CREATE_SPACE_STATION.get().createCriterion(new GCTriggers.SimpleTrigger.Instance(Optional.empty())));

            itemTask(
                    saver, existingFileHelper, "spin_thruster", spaceStation,
                    GCBlocks.SPIN_THRUSTER.get(), "advancement.galacticraft.spin_thruster",
                    AdvancementType.TASK, "spin_thruster", GCBlocks.SPIN_THRUSTER.get());

            AdvancementHolder oil = customTrigger(
                    saver, existingFileHelper, "oil", compressor,
                    GCItems.BUCKET_OIL.get(), "advancement.galacticraft.oil",
                    AdvancementType.TASK, "in_oil",
                    EnterBlockTrigger.TriggerInstance.entersBlock(GCBlocks.CRUDE_OIL.get()));

            AdvancementHolder refinery = itemTask(
                    saver, existingFileHelper, "refinery", oil,
                    GCBlocks.REFINERY.get(), "advancement.galacticraft.refiery",
                    AdvancementType.TASK, "refinery", GCBlocks.REFINERY.get());

            itemTask(
                    saver, existingFileHelper, "rocket_fuel", refinery,
                    GCItems.BUCKET_FUEL.get(), "advancement.galacticraft.rocket_fuel",
                    AdvancementType.GOAL, "fuel_bucket", GCItems.BUCKET_FUEL.get());

            AdvancementHolder oxygenCollector = itemTask(
                    saver, existingFileHelper, "oxygen_collector", compressor,
                    GCBlocks.OXYGEN_COLLECTOR.get(), "advancement.galacticraft.oxygen_collector",
                    AdvancementType.TASK, "oxygen_collector", GCBlocks.OXYGEN_COLLECTOR.get());

            AdvancementHolder oxygenCompressor = itemTask(
                    saver, existingFileHelper, "oxygen_compressor", oxygenCollector,
                    GCBlocks.OXYGEN_COMPRESSOR.get(), "advancement.galacticraft.oxygen_compressor",
                    AdvancementType.TASK, "oxygen_compressor", GCBlocks.OXYGEN_COMPRESSOR.get());

            AdvancementHolder fillTank = Advancement.Builder.advancement()
                    .parent(oxygenCompressor)
                    .display(
                            GCItems.OXYGEN_TANK_MEDIUM.get(),
                            Component.translatable("advancement.galacticraft.fill_tank.title"),
                            Component.translatable("advancement.galacticraft.fill_tank.description"),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false)
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .addCriterion("small_tank", InventoryChangeTrigger.TriggerInstance.hasItems(GCItems.OXYGEN_TANK_LIGHT.get()))
                    .addCriterion("medium_tank", InventoryChangeTrigger.TriggerInstance.hasItems(GCItems.OXYGEN_TANK_MEDIUM.get()))
                    .addCriterion("heavy_tank", InventoryChangeTrigger.TriggerInstance.hasItems(GCItems.OXYGEN_TANK_HEAVY.get()))
                    .save(saver, id("fill_tank"), existingFileHelper);

            Advancement.Builder.advancement()
                    .parent(fillTank)
                    .display(
                            GCItems.OXYGEN_TANK_HEAVY.get(),
                            Component.translatable("advancement.galacticraft.fill_all_tanks.title"),
                            Component.translatable("advancement.galacticraft.fill_all_tanks.description"),
                            null,
                            AdvancementType.GOAL,
                            true,
                            true,
                            false)
                    .requirements(AdvancementRequirements.Strategy.AND)
                    .addCriterion("small_tank", InventoryChangeTrigger.TriggerInstance.hasItems(GCItems.OXYGEN_TANK_LIGHT.get()))
                    .addCriterion("medium_tank", InventoryChangeTrigger.TriggerInstance.hasItems(GCItems.OXYGEN_TANK_MEDIUM.get()))
                    .addCriterion("heavy_tank", InventoryChangeTrigger.TriggerInstance.hasItems(GCItems.OXYGEN_TANK_HEAVY.get()))
                    .save(saver, id("fill_all_tanks"), existingFileHelper);

            Advancement.Builder.advancement()
                    .parent(fillTank)
                    .display(
                            GCItems.OXYGEN_MASK.get(),
                            Component.translatable("advancement.galacticraft.all_oxygen_gear.title"),
                            Component.translatable("advancement.galacticraft.all_oxygen_gear.description"),
                            null,
                            AdvancementType.GOAL,
                            true,
                            true,
                            false)
                    .requirements(AdvancementRequirements.Strategy.AND)
                    .addCriterion("small_tank", InventoryChangeTrigger.TriggerInstance.hasItems(GCItems.OXYGEN_TANK_LIGHT.get()))
                    .addCriterion("medium_tank", InventoryChangeTrigger.TriggerInstance.hasItems(GCItems.OXYGEN_TANK_MEDIUM.get()))
                    .addCriterion("heavy_tank", InventoryChangeTrigger.TriggerInstance.hasItems(GCItems.OXYGEN_TANK_HEAVY.get()))
                    .addCriterion("oxygen_mask", InventoryChangeTrigger.TriggerInstance.hasItems(GCItems.OXYGEN_MASK.get()))
                    .addCriterion("oxygen_gear", InventoryChangeTrigger.TriggerInstance.hasItems(GCItems.OXYGEN_GEAR.get()))
                    .save(saver, id("oxygen_gear"), existingFileHelper);
        }

        private static AdvancementHolder itemTask(
                Consumer<AdvancementHolder> saver,
                ExistingFileHelper existingFileHelper,
                String name,
                AdvancementHolder parent,
                ItemLike icon,
                String langBase,
                AdvancementType type,
                String criterionName,
                ItemLike requiredItem) {
            return customTrigger(
                    saver, existingFileHelper, name, parent, icon, langBase, type, criterionName,
                    InventoryChangeTrigger.TriggerInstance.hasItems(requiredItem));
        }

        private static AdvancementHolder customTrigger(
                Consumer<AdvancementHolder> saver,
                ExistingFileHelper existingFileHelper,
                String name,
                AdvancementHolder parent,
                ItemLike icon,
                String langBase,
                AdvancementType type,
                String criterionName,
                Criterion<?> criterion) {
            return Advancement.Builder.advancement()
                    .parent(parent)
                    .display(
                            new ItemStack(icon),
                            Component.translatable(langBase + ".title"),
                            Component.translatable(langBase + ".description"),
                            null,
                            type,
                            true,
                            true,
                            false)
                    .addCriterion(criterionName, criterion)
                    .save(saver, id(name), existingFileHelper);
        }

        private static ResourceLocation id(String name) {
            return Constants.rl("galacticraft/" + name);
        }
    }
}
