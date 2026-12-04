/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.config;

import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * NeoForge {@link ModConfigSpec} configuration for Galacticraft Legacy Planets
 * (Mars, Asteroids, and Venus), preserving Legacy {@code ConfigManagerMars/Asteroids/Venus}.
 */
public final class PlanetsConfig {
    public static final Common COMMON;
    public static final ModConfigSpec COMMON_SPEC;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        COMMON = new Common(builder);
        COMMON_SPEC = builder.build();
    }

    private PlanetsConfig() {
    }

    public static final class Common {
        // Mars
        public final ModConfigSpec.BooleanValue launchControllerChunkLoad;
        public final ModConfigSpec.BooleanValue launchControllerAllDims;
        public final ModConfigSpec.BooleanValue disableMarsDeshGen;
        public final ModConfigSpec.BooleanValue disableMarsTinGen;
        public final ModConfigSpec.BooleanValue disableMarsCopperGen;
        public final ModConfigSpec.BooleanValue disableMarsIronGen;

        // Asteroids
        public final ModConfigSpec.BooleanValue disableGalacticraftHelium;
        public final ModConfigSpec.BooleanValue disableSmallAsteroids;
        public final ModConfigSpec.IntValue astroMinerMax;
        public final ModConfigSpec.BooleanValue disableAsteroidsIlmeniteGen;
        public final ModConfigSpec.BooleanValue disableAsteroidsIronGen;
        public final ModConfigSpec.BooleanValue disableAsteroidsAluminumGen;

        // Venus
        public final ModConfigSpec.BooleanValue disableAmbientLightning;
        public final ModConfigSpec.BooleanValue disableVenusAluminumGen;
        public final ModConfigSpec.BooleanValue disableVenusCopperGen;
        public final ModConfigSpec.BooleanValue disableVenusGalenaGen;
        public final ModConfigSpec.BooleanValue disableVenusQuartzGen;
        public final ModConfigSpec.BooleanValue disableVenusSiliconGen;
        public final ModConfigSpec.BooleanValue disableVenusTinGen;
        public final ModConfigSpec.BooleanValue disableVenusSolarGen;

        Common(ModConfigSpec.Builder builder) {
            builder.push("mars");
            launchControllerChunkLoad = builder
                    .comment("Whether the Launch Controller acts as a chunk loader.")
                    .define("launchControllerChunkLoad", true);
            launchControllerAllDims = builder
                    .comment("Allow Launch Controller to target non-Galacticraft dimensions.")
                    .define("launchControllerAllDims", false);
            disableMarsDeshGen = builder.define("disableDeshGen", false);
            disableMarsTinGen = builder.define("disableTinGen", false);
            disableMarsCopperGen = builder.define("disableCopperGen", false);
            disableMarsIronGen = builder.define("disableIronGen", false);
            builder.pop();

            builder.push("asteroids");
            disableGalacticraftHelium = builder
                    .comment("Disable Galacticraft Helium gas.")
                    .define("disableGalacticraftHelium", false);
            disableSmallAsteroids = builder
                    .comment("Disable small asteroid generation.")
                    .define("disableSmallAsteroids", false);
            astroMinerMax = builder
                    .comment("Maximum number of active Astro Miners per player.")
                    .defineInRange("astroMinerMax", 6, 0, 64);
            disableAsteroidsIlmeniteGen = builder.define("disableIlmeniteGen", false);
            disableAsteroidsIronGen = builder.define("disableIronGen", false);
            disableAsteroidsAluminumGen = builder.define("disableAluminumGen", false);
            builder.pop();

            builder.push("venus");
            disableAmbientLightning = builder
                    .comment("Disable Venus background thunder and lightning.")
                    .define("disableAmbientLightning", false);
            disableVenusAluminumGen = builder.define("disableAluminumGen", false);
            disableVenusCopperGen = builder.define("disableCopperGen", false);
            disableVenusGalenaGen = builder.define("disableGalenaGen", false);
            disableVenusQuartzGen = builder.define("disableQuartzGen", false);
            disableVenusSiliconGen = builder.define("disableSiliconGen", false);
            disableVenusTinGen = builder.define("disableTinGen", false);
            disableVenusSolarGen = builder.define("disableSolarGen", false);
            builder.pop();
        }
    }
}
