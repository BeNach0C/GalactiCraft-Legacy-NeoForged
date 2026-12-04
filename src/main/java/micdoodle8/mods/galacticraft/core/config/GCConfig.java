/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.config;

import java.util.List;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * NeoForge {@link ModConfigSpec} configuration for Galacticraft Legacy Core,
 * preserving Legacy {@code ConfigManagerCore} options (excluding obsolete 1.12 numeric dimension IDs).
 */
public final class GCConfig {
    public static final Common COMMON;
    public static final ModConfigSpec COMMON_SPEC;

    public static final Client CLIENT;
    public static final ModConfigSpec CLIENT_SPEC;

    static {
        ModConfigSpec.Builder commonBuilder = new ModConfigSpec.Builder();
        COMMON = new Common(commonBuilder);
        COMMON_SPEC = commonBuilder.build();

        ModConfigSpec.Builder clientBuilder = new ModConfigSpec.Builder();
        CLIENT = new Client(clientBuilder);
        CLIENT_SPEC = clientBuilder.build();
    }

    private GCConfig() {
    }

    public static final class Common {
        // Game Control
        public final ModConfigSpec.BooleanValue forceOverworldRespawn;
        public final ModConfigSpec.BooleanValue hardMode;
        public final ModConfigSpec.BooleanValue quickMode;
        public final ModConfigSpec.BooleanValue disableRocketsToOverworld;
        public final ModConfigSpec.BooleanValue disableSpaceStationCreation;
        public final ModConfigSpec.BooleanValue spaceStationsRequirePermission;
        public final ModConfigSpec.BooleanValue enableDebug;
        public final ModConfigSpec.BooleanValue enableSealerEdgeChecks;
        public final ModConfigSpec.BooleanValue disableLander;
        public final ModConfigSpec.BooleanValue allowLiquidGratings;
        public final ModConfigSpec.BooleanValue keepLoadedNewSpaceStations;
        public final ModConfigSpec.BooleanValue disableRocketLaunchAllNonGC;
        public final ModConfigSpec.ConfigValue<List<? extends String>> disableRocketLaunchDimensions;

        // Difficulty
        public final ModConfigSpec.DoubleValue dungeonBossHealthMod;
        public final ModConfigSpec.IntValue suffocationCooldown;
        public final ModConfigSpec.IntValue suffocationDamage;
        public final ModConfigSpec.IntValue rocketFuelFactor;
        public final ModConfigSpec.DoubleValue meteorSpawnMod;
        public final ModConfigSpec.BooleanValue meteorBlockDamageEnabled;
        public final ModConfigSpec.BooleanValue disableSpaceshipGrief;
        public final ModConfigSpec.DoubleValue spaceStationEnergyScalar;

        // Worldgen
        public final ModConfigSpec.BooleanValue enableCopperOreGen;
        public final ModConfigSpec.BooleanValue enableTinOreGen;
        public final ModConfigSpec.BooleanValue enableAluminumOreGen;
        public final ModConfigSpec.BooleanValue enableSiliconOreGen;
        public final ModConfigSpec.BooleanValue disableCheeseMoon;
        public final ModConfigSpec.BooleanValue disableTinMoon;
        public final ModConfigSpec.BooleanValue disableCopperMoon;
        public final ModConfigSpec.BooleanValue disableMoonVillageGen;
        public final ModConfigSpec.BooleanValue disableSapphireMoon;
        public final ModConfigSpec.DoubleValue oilGenFactor;

        // Compatibility
        public final ModConfigSpec.BooleanValue alternateCanisterRecipe;

        Common(ModConfigSpec.Builder builder) {
            builder.push("general");
            forceOverworldRespawn = builder
                    .comment("If true, players who die on space dimensions respawn in the Overworld instead.")
                    .define("forceOverworldRespawn", false);
            hardMode = builder
                    .comment("Lower/harder oxygen & power tolerances and tougher bosses.")
                    .define("hardMode", false);
            quickMode = builder
                    .comment("Faster/easier progression (higher generator output, lower fuel usage).")
                    .define("quickMode", false);
            disableRocketsToOverworld = builder
                    .comment("If true, rockets cannot return to the Overworld.")
                    .define("disableRocketsToOverworld", false);
            disableSpaceStationCreation = builder
                    .comment("If true, players cannot create Space Stations.")
                    .define("disableSpaceStationCreation", false);
            spaceStationsRequirePermission = builder
                    .comment("If true, creating Space Stations requires operator permission.")
                    .define("spaceStationsRequirePermission", false);
            enableDebug = builder
                    .comment("Enable verbose Galacticraft debug logging.")
                    .define("enableDebug", false);
            enableSealerEdgeChecks = builder
                    .comment("If true, Oxygen Sealers perform stricter edge checks.")
                    .define("enableSealerEdgeChecks", false);
            disableLander = builder
                    .comment("If true, Moon landings skip the Lander and use a Parachute instead.")
                    .define("disableLander", false);
            allowLiquidGratings = builder
                    .comment("If true, Tin Decoration / Grating blocks allow liquids to pass through.")
                    .define("allowLiquidGratings", false);
            keepLoadedNewSpaceStations = builder
                    .comment("Keep newly created Space Stations loaded.")
                    .define("keepLoadedNewSpaceStations", true);
            disableRocketLaunchAllNonGC = builder
                    .comment("If true, rockets can only launch from Galacticraft dimensions.")
                    .define("disableRocketLaunchAllNonGC", false);
            disableRocketLaunchDimensions = builder
                    .comment("Dimension IDs (e.g., minecraft:the_nether, minecraft:the_end) where rockets cannot launch.")
                    .defineListAllowEmpty(
                            "disableRocketLaunchDimensions",
                            List.of("minecraft:the_nether", "minecraft:the_end"),
                            () -> "",
                            obj -> obj instanceof String s && !s.isBlank());
            builder.pop();

            builder.push("difficulty");
            dungeonBossHealthMod = builder
                    .comment("Multiplier for dungeon boss health (0.1 to 10.0).")
                    .defineInRange("dungeonBossHealthMod", 1.0, 0.1, 10.0);
            suffocationCooldown = builder
                    .comment("Ticks between vacuum suffocation damage (0 uses default 100 ticks).")
                    .defineInRange("suffocationCooldown", 0, 0, 1200);
            suffocationDamage = builder
                    .comment("Half-hearts of vacuum suffocation damage (0 uses default 2).")
                    .defineInRange("suffocationDamage", 0, 0, 40);
            rocketFuelFactor = builder
                    .comment("Rocket fuel consumption percentage (100 = normal).")
                    .defineInRange("rocketFuelFactor", 100, 1, 1000);
            meteorSpawnMod = builder
                    .comment("Multiplier for Moon meteor spawn frequency (0 disables meteors).")
                    .defineInRange("meteorSpawnMod", 1.0, 0.0, 10.0);
            meteorBlockDamageEnabled = builder
                    .comment("If true, falling meteors destroy blocks on impact.")
                    .define("meteorBlockDamageEnabled", false);
            disableSpaceshipGrief = builder
                    .comment("If true, crashed rockets do not explode or damage blocks.")
                    .define("disableSpaceshipGrief", false);
            spaceStationEnergyScalar = builder
                    .comment("Solar energy multiplier in Space Station orbit dimensions.")
                    .defineInRange("spaceStationEnergyScalar", 1.0, 0.1, 10.0);
            builder.pop();

            builder.push("worldgen");
            enableCopperOreGen = builder
                    .comment("Enable Galacticraft Copper Ore generation in the Overworld.")
                    .define("enableCopperOreGen", true);
            enableTinOreGen = builder
                    .comment("Enable Tin Ore generation in the Overworld.")
                    .define("enableTinOreGen", true);
            enableAluminumOreGen = builder
                    .comment("Enable Aluminum Ore generation in the Overworld.")
                    .define("enableAluminumOreGen", true);
            enableSiliconOreGen = builder
                    .comment("Enable Silicon Ore generation in the Overworld.")
                    .define("enableSiliconOreGen", true);
            disableCheeseMoon = builder
                    .comment("Disable Cheese Ore generation on the Moon.")
                    .define("disableCheeseMoon", false);
            disableTinMoon = builder
                    .comment("Disable Tin Ore generation on the Moon.")
                    .define("disableTinMoon", false);
            disableCopperMoon = builder
                    .comment("Disable Copper Ore generation on the Moon.")
                    .define("disableCopperMoon", false);
            disableMoonVillageGen = builder
                    .comment("Disable Moon Village generation.")
                    .define("disableMoonVillageGen", false);
            disableSapphireMoon = builder
                    .comment("Disable Sapphire Ore generation on the Moon.")
                    .define("disableSapphireMoon", false);
            oilGenFactor = builder
                    .comment("Crude Oil lake generation frequency factor.")
                    .defineInRange("oilGenFactor", 1.8, 0.0, 10.0);
            builder.pop();

            builder.push("compatibility");
            alternateCanisterRecipe = builder
                    .comment("Use alternate Tin Canister recipe.")
                    .define("alternateCanisterRecipe", false);
            builder.pop();
        }
    }

    public static final class Client {
        public final ModConfigSpec.BooleanValue moreStars;
        public final ModConfigSpec.BooleanValue disableSpaceshipParticles;
        public final ModConfigSpec.BooleanValue disableVehicleCameraChanges;
        public final ModConfigSpec.BooleanValue oxygenIndicatorLeft;
        public final ModConfigSpec.BooleanValue oxygenIndicatorBottom;
        public final ModConfigSpec.BooleanValue overrideCapes;
        public final ModConfigSpec.BooleanValue disableRocketIconRotation;
        public final ModConfigSpec.BooleanValue enableSpaceMusic;
        public final ModConfigSpec.DoubleValue mapMouseScrollSensitivity;
        public final ModConfigSpec.BooleanValue invertMapMouseScroll;

        Client(ModConfigSpec.Builder builder) {
            builder.push("visual_fx");
            moreStars = builder
                    .comment("Render denser starfields in space dimensions.")
                    .define("moreStars", true);
            disableSpaceshipParticles = builder
                    .comment("Disable rocket exhaust flame/smoke particles.")
                    .define("disableSpaceshipParticles", false);
            disableVehicleCameraChanges = builder
                    .comment("Disable automatic third-person camera zooming on rockets/buggies.")
                    .define("disableVehicleCameraChanges", false);
            oxygenIndicatorLeft = builder
                    .comment("Position the Oxygen HUD indicator on the left side of the screen.")
                    .define("oxygenIndicatorLeft", false);
            oxygenIndicatorBottom = builder
                    .comment("Position the Oxygen HUD indicator at the bottom of the screen.")
                    .define("oxygenIndicatorBottom", false);
            overrideCapes = builder
                    .comment("Disable Galacticraft donor/contributor capes.")
                    .define("overrideCapes", false);
            disableRocketIconRotation = builder
                    .comment("Disable rotation on rocket item icons.")
                    .define("disableRocketIconRotation", false);
            enableSpaceMusic = builder
                    .comment("Enable Galacticraft ambient space music in space dimensions.")
                    .define("enableSpaceMusic", true);
            builder.pop();

            builder.push("celestial_map");
            mapMouseScrollSensitivity = builder
                    .comment("Mouse scroll zoom sensitivity on the Celestial Selection screen.")
                    .defineInRange("mapMouseScrollSensitivity", 1.0, 0.1, 5.0);
            invertMapMouseScroll = builder
                    .comment("Invert mouse wheel zoom direction on the Celestial Selection screen.")
                    .define("invertMapMouseScroll", false);
            builder.pop();
        }
    }
}
