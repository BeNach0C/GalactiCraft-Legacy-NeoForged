/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.datagen;

import java.util.List;
import java.util.Map;
import java.util.OptionalLong;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.GCEntities;
import micdoodle8.mods.galacticraft.planets.asteroids.dimension.AsteroidsDimensions;
import micdoodle8.mods.galacticraft.planets.asteroids.worldgen.AbandonedBaseStructure;
import micdoodle8.mods.galacticraft.planets.asteroids.worldgen.AsteroidChunkGenerator;
import micdoodle8.mods.galacticraft.planets.asteroids.worldgen.AsteroidsStructures;
import micdoodle8.mods.galacticraft.planets.mars.MarsBlocks;
import micdoodle8.mods.galacticraft.planets.mars.MarsEntities;
import micdoodle8.mods.galacticraft.planets.mars.dimension.MarsDimensions;
import micdoodle8.mods.galacticraft.planets.mars.worldgen.MarsDungeonStructure;
import micdoodle8.mods.galacticraft.planets.mars.worldgen.MarsStructures;
import micdoodle8.mods.galacticraft.planets.venus.VenusBlocks;
import micdoodle8.mods.galacticraft.planets.venus.VenusEntities;
import micdoodle8.mods.galacticraft.planets.venus.dimension.VenusDimensions;
import micdoodle8.mods.galacticraft.planets.venus.worldgen.VenusDungeonStructure;
import micdoodle8.mods.galacticraft.planets.venus.worldgen.VenusStructures;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.biome.BiomeSpecialEffects;
import net.minecraft.world.level.biome.FixedBiomeSource;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseRouter;
import net.minecraft.world.level.levelgen.NoiseSettings;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.LakeFeature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.RarityFilter;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;

public class MarsWorldgenProvider extends DatapackBuiltinEntriesProvider {
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_COPPER_MARS_CF =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "ore_copper_mars"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_TIN_MARS_CF =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "ore_tin_mars"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_IRON_MARS_CF =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "ore_iron_mars"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_DESH_MARS_CF =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "ore_desh_mars"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> LAKE_SLUDGE_CF =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "lake_sludge"));

    public static final ResourceKey<PlacedFeature> ORE_COPPER_MARS_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "ore_copper_mars"));
    public static final ResourceKey<PlacedFeature> ORE_TIN_MARS_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "ore_tin_mars"));
    public static final ResourceKey<PlacedFeature> ORE_IRON_MARS_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "ore_iron_mars"));
    public static final ResourceKey<PlacedFeature> ORE_DESH_MARS_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "ore_desh_mars"));
    public static final ResourceKey<PlacedFeature> LAKE_SLUDGE_UNDERGROUND_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "lake_sludge_underground"));

    // Venus Features
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_ALUMINUM_VENUS_CF =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "ore_aluminum_venus"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_COPPER_VENUS_CF =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "ore_copper_venus"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_GALENA_CF =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "ore_galena"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_QUARTZ_VENUS_CF =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "ore_quartz_venus"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_SILICON_VENUS_CF =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "ore_silicon_venus"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_TIN_VENUS_CF =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "ore_tin_venus"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_SOLAR_CF =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "ore_solar"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> LAKE_ACID_CF =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "lake_sulphuric_acid"));

    public static final ResourceKey<PlacedFeature> ORE_ALUMINUM_VENUS_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "ore_aluminum_venus"));
    public static final ResourceKey<PlacedFeature> ORE_COPPER_VENUS_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "ore_copper_venus"));
    public static final ResourceKey<PlacedFeature> ORE_GALENA_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "ore_galena"));
    public static final ResourceKey<PlacedFeature> ORE_QUARTZ_VENUS_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "ore_quartz_venus"));
    public static final ResourceKey<PlacedFeature> ORE_SILICON_VENUS_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "ore_silicon_venus"));
    public static final ResourceKey<PlacedFeature> ORE_TIN_VENUS_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "ore_tin_venus"));
    public static final ResourceKey<PlacedFeature> ORE_SOLAR_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "ore_solar"));
    public static final ResourceKey<PlacedFeature> LAKE_ACID_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl(Constants.MOD_ID_PLANETS, "lake_sulphuric_acid"));

    private static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, MarsWorldgenProvider::bootstrapConfiguredFeatures)
            .add(Registries.PLACED_FEATURE, MarsWorldgenProvider::bootstrapPlacedFeatures)
            .add(Registries.DIMENSION_TYPE, MarsWorldgenProvider::bootstrapDimensionTypes)
            .add(Registries.BIOME, MarsWorldgenProvider::bootstrapBiomes)
            .add(Registries.NOISE_SETTINGS, MarsWorldgenProvider::bootstrapNoiseSettings)
            .add(Registries.LEVEL_STEM, MarsWorldgenProvider::bootstrapLevelStems)
            .add(Registries.STRUCTURE, MarsWorldgenProvider::bootstrapStructures)
            .add(Registries.STRUCTURE_SET, MarsWorldgenProvider::bootstrapStructureSets);

    public MarsWorldgenProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(Constants.MOD_ID_PLANETS));
    }

    @Override
    public String getName() {
        return "Registries: " + Constants.MOD_ID_PLANETS;
    }

    @SuppressWarnings("deprecation")
    private static void bootstrapConfiguredFeatures(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        BlockMatchTest marsStone = new BlockMatchTest(MarsBlocks.MARS_STONE.get());

        // Legacy BiomeDecoratorMars vein sizes: Copper 4, Tin 4, Iron 8, Desh 6
        context.register(ORE_COPPER_MARS_CF, new ConfiguredFeature<>(
                Feature.ORE, new OreConfiguration(marsStone, MarsBlocks.ORE_COPPER_MARS.get().defaultBlockState(), 4)));
        context.register(ORE_TIN_MARS_CF, new ConfiguredFeature<>(
                Feature.ORE, new OreConfiguration(marsStone, MarsBlocks.ORE_TIN_MARS.get().defaultBlockState(), 4)));
        context.register(ORE_IRON_MARS_CF, new ConfiguredFeature<>(
                Feature.ORE, new OreConfiguration(marsStone, MarsBlocks.ORE_IRON_MARS.get().defaultBlockState(), 8)));
        context.register(ORE_DESH_MARS_CF, new ConfiguredFeature<>(
                Feature.ORE, new OreConfiguration(marsStone, MarsBlocks.ORE_DESH_MARS.get().defaultBlockState(), 6)));

        context.register(LAKE_SLUDGE_CF, new ConfiguredFeature<>(
                Feature.LAKE,
                new LakeFeature.Configuration(
                        BlockStateProvider.simple(MarsBlocks.SLUDGE_BLOCK.get().defaultBlockState()),
                        BlockStateProvider.simple(MarsBlocks.MARS_STONE.get().defaultBlockState()))));

        BlockMatchTest venusStone = new BlockMatchTest(VenusBlocks.VENUS_ROCK_2.get());
        context.register(ORE_ALUMINUM_VENUS_CF, new ConfiguredFeature<>(
                Feature.ORE, new OreConfiguration(venusStone, VenusBlocks.ORE_ALUMINUM_VENUS.get().defaultBlockState(), 6)));
        context.register(ORE_COPPER_VENUS_CF, new ConfiguredFeature<>(
                Feature.ORE, new OreConfiguration(venusStone, VenusBlocks.ORE_COPPER_VENUS.get().defaultBlockState(), 6)));
        context.register(ORE_GALENA_CF, new ConfiguredFeature<>(
                Feature.ORE, new OreConfiguration(venusStone, VenusBlocks.ORE_GALENA.get().defaultBlockState(), 6)));
        context.register(ORE_QUARTZ_VENUS_CF, new ConfiguredFeature<>(
                Feature.ORE, new OreConfiguration(venusStone, VenusBlocks.ORE_QUARTZ_VENUS.get().defaultBlockState(), 6)));
        context.register(ORE_SILICON_VENUS_CF, new ConfiguredFeature<>(
                Feature.ORE, new OreConfiguration(venusStone, VenusBlocks.ORE_SILICON_VENUS.get().defaultBlockState(), 6)));
        context.register(ORE_TIN_VENUS_CF, new ConfiguredFeature<>(
                Feature.ORE, new OreConfiguration(venusStone, VenusBlocks.ORE_TIN_VENUS.get().defaultBlockState(), 6)));
        context.register(ORE_SOLAR_CF, new ConfiguredFeature<>(
                Feature.ORE, new OreConfiguration(venusStone, VenusBlocks.ORE_SOLAR.get().defaultBlockState(), 5)));
        context.register(LAKE_ACID_CF, new ConfiguredFeature<>(
                Feature.LAKE,
                new LakeFeature.Configuration(
                        BlockStateProvider.simple(VenusBlocks.SULPHURIC_ACID_BLOCK.get().defaultBlockState()),
                        BlockStateProvider.simple(VenusBlocks.VENUS_ROCK_1.get().defaultBlockState()))));
    }

    private static void bootstrapPlacedFeatures(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configured = context.lookup(Registries.CONFIGURED_FEATURE);

        // Legacy BiomeDecoratorMars counts: Copper 26, Tin 23, Iron 20, Desh 15
        registerOre(context, ORE_COPPER_MARS_PF, configured.getOrThrow(ORE_COPPER_MARS_CF), 26, -24, 60);
        registerOre(context, ORE_TIN_MARS_PF, configured.getOrThrow(ORE_TIN_MARS_CF), 23, -24, 60);
        registerOre(context, ORE_IRON_MARS_PF, configured.getOrThrow(ORE_IRON_MARS_CF), 20, -24, 64);
        registerOre(context, ORE_DESH_MARS_PF, configured.getOrThrow(ORE_DESH_MARS_CF), 15, -24, 64);

        Holder<ConfiguredFeature<?, ?>> sludgeLake = configured.getOrThrow(LAKE_SLUDGE_CF);
        context.register(LAKE_SLUDGE_UNDERGROUND_PF, new PlacedFeature(
                sludgeLake,
                List.of(
                        RarityFilter.onAverageOnceEvery(16),
                        InSquarePlacement.spread(),
                        HeightRangePlacement.uniform(VerticalAnchor.absolute(8), VerticalAnchor.absolute(48)),
                        BiomeFilter.biome())));

        // Legacy BiomeDecoratorVenus ore counts
        registerOre(context, ORE_ALUMINUM_VENUS_PF, configured.getOrThrow(ORE_ALUMINUM_VENUS_CF), 18, -24, 60);
        registerOre(context, ORE_COPPER_VENUS_PF, configured.getOrThrow(ORE_COPPER_VENUS_CF), 24, -24, 60);
        registerOre(context, ORE_GALENA_PF, configured.getOrThrow(ORE_GALENA_CF), 18, -24, 60);
        registerOre(context, ORE_QUARTZ_VENUS_PF, configured.getOrThrow(ORE_QUARTZ_VENUS_CF), 26, -24, 60);
        registerOre(context, ORE_SILICON_VENUS_PF, configured.getOrThrow(ORE_SILICON_VENUS_CF), 4, -24, 60);
        registerOre(context, ORE_TIN_VENUS_PF, configured.getOrThrow(ORE_TIN_VENUS_CF), 22, -24, 60);
        registerOre(context, ORE_SOLAR_PF, configured.getOrThrow(ORE_SOLAR_CF), 6, -24, 50);

        Holder<ConfiguredFeature<?, ?>> acidLake = configured.getOrThrow(LAKE_ACID_CF);
        context.register(LAKE_ACID_PF, new PlacedFeature(
                acidLake,
                List.of(
                        RarityFilter.onAverageOnceEvery(18),
                        InSquarePlacement.spread(),
                        HeightRangePlacement.uniform(VerticalAnchor.absolute(16), VerticalAnchor.absolute(75)),
                        BiomeFilter.biome())));
    }

    private static void registerOre(
            BootstrapContext<PlacedFeature> context,
            ResourceKey<PlacedFeature> key,
            Holder<ConfiguredFeature<?, ?>> feature,
            int countPerChunk,
            int minY,
            int maxY) {
        List<PlacementModifier> modifiers = List.of(
                CountPlacement.of(countPerChunk),
                InSquarePlacement.spread(),
                HeightRangePlacement.uniform(VerticalAnchor.absolute(minY), VerticalAnchor.absolute(maxY)),
                BiomeFilter.biome());
        context.register(key, new PlacedFeature(feature, modifiers));
    }

    private static void bootstrapDimensionTypes(BootstrapContext<DimensionType> context) {
        context.register(MarsDimensions.MARS_TYPE, new DimensionType(
                OptionalLong.empty(),
                true,
                false,
                false,
                false,
                1.0,
                false,
                false,
                -32,
                384,
                384,
                BlockTags.INFINIBURN_OVERWORLD,
                Constants.rl(Constants.MOD_ID_PLANETS, "mars"),
                0.1F,
                new DimensionType.MonsterSettings(false, false, UniformInt.of(0, 7), 0)));

        context.register(AsteroidsDimensions.ASTEROIDS_TYPE, new DimensionType(
                OptionalLong.empty(),
                true,
                false,
                false,
                false,
                1.0,
                false,
                false,
                0,
                256,
                256,
                BlockTags.INFINIBURN_OVERWORLD,
                Constants.rl(Constants.MOD_ID_PLANETS, "asteroids"),
                0.05F,
                new DimensionType.MonsterSettings(false, false, UniformInt.of(0, 7), 0)));

        context.register(VenusDimensions.VENUS_TYPE, new DimensionType(
                OptionalLong.empty(),
                true,
                false,
                false,
                false,
                1.0,
                false,
                false,
                -32,
                384,
                384,
                BlockTags.INFINIBURN_OVERWORLD,
                Constants.rl(Constants.MOD_ID_PLANETS, "venus"),
                0.15F,
                new DimensionType.MonsterSettings(false, false, UniformInt.of(0, 7), 0)));
    }

    private static void bootstrapBiomes(BootstrapContext<Biome> context) {
        BiomeGenerationSettings.Builder gen = new BiomeGenerationSettings.Builder(
                context.lookup(Registries.PLACED_FEATURE),
                context.lookup(Registries.CONFIGURED_CARVER));
        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, ORE_COPPER_MARS_PF);
        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, ORE_TIN_MARS_PF);
        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, ORE_IRON_MARS_PF);
        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, ORE_DESH_MARS_PF);
        gen.addFeature(GenerationStep.Decoration.LAKES, LAKE_SLUDGE_UNDERGROUND_PF);

        MobSpawnSettings.Builder marsSpawns = new MobSpawnSettings.Builder()
                .addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(GCEntities.EVOLVED_ZOMBIE.get(), 80, 1, 3))
                .addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(GCEntities.EVOLVED_SKELETON.get(), 80, 1, 3))
                .addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(GCEntities.EVOLVED_SPIDER.get(), 60, 1, 2))
                .addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(GCEntities.EVOLVED_CREEPER.get(), 50, 1, 2))
                .addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(MarsEntities.SLUDGELING.get(), 35, 1, 3));

        context.register(MarsDimensions.MARS_BIOME, new Biome.BiomeBuilder()
                .hasPrecipitation(false)
                .temperature(0.2F)
                .downfall(0.0F)
                .specialEffects(new BiomeSpecialEffects.Builder()
                        .fogColor(0xC25A3C)
                        .skyColor(0xC25A3C)
                        .waterColor(0x3F76E4)
                        .waterFogColor(0x050533)
                        .build())
                .mobSpawnSettings(marsSpawns.build())
                .generationSettings(gen.build())
                .build());

        BiomeGenerationSettings.Builder asteroidsGen = new BiomeGenerationSettings.Builder(
                context.lookup(Registries.PLACED_FEATURE),
                context.lookup(Registries.CONFIGURED_CARVER));
        MobSpawnSettings.Builder asteroidsSpawns = new MobSpawnSettings.Builder()
                .addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(GCEntities.EVOLVED_ZOMBIE.get(), 60, 1, 2))
                .addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(GCEntities.EVOLVED_SKELETON.get(), 60, 1, 2))
                .addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(GCEntities.EVOLVED_SPIDER.get(), 40, 1, 2))
                .addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(GCEntities.EVOLVED_CREEPER.get(), 40, 1, 2));

        context.register(AsteroidsDimensions.ASTEROIDS_BIOME, new Biome.BiomeBuilder()
                .hasPrecipitation(false)
                .temperature(0.0F)
                .downfall(0.0F)
                .specialEffects(new BiomeSpecialEffects.Builder()
                        .fogColor(0x000000)
                        .skyColor(0x000000)
                        .waterColor(0x3F76E4)
                        .waterFogColor(0x050533)
                        .build())
                .mobSpawnSettings(asteroidsSpawns.build())
                .generationSettings(asteroidsGen.build())
                .build());

        for (ResourceKey<Biome> venusBiomeKey : List.of(
                VenusDimensions.VENUS_FLAT_BIOME,
                VenusDimensions.VENUS_MOUNTAIN_BIOME,
                VenusDimensions.VENUS_VALLEY_BIOME)) {
            BiomeGenerationSettings.Builder venusGen = new BiomeGenerationSettings.Builder(
                    context.lookup(Registries.PLACED_FEATURE),
                    context.lookup(Registries.CONFIGURED_CARVER));
            venusGen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, ORE_ALUMINUM_VENUS_PF);
            venusGen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, ORE_COPPER_VENUS_PF);
            venusGen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, ORE_GALENA_PF);
            venusGen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, ORE_QUARTZ_VENUS_PF);
            venusGen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, ORE_SILICON_VENUS_PF);
            venusGen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, ORE_TIN_VENUS_PF);
            venusGen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, ORE_SOLAR_PF);
            venusGen.addFeature(GenerationStep.Decoration.LAKES, LAKE_ACID_PF);

            MobSpawnSettings.Builder venusSpawns = new MobSpawnSettings.Builder()
                    .addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(GCEntities.EVOLVED_ZOMBIE.get(), 60, 1, 2))
                    .addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(GCEntities.EVOLVED_SKELETON.get(), 60, 1, 2))
                    .addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(GCEntities.EVOLVED_CREEPER.get(), 45, 1, 2))
                    .addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(VenusEntities.JUICER.get(), 40, 1, 3));

            context.register(venusBiomeKey, new Biome.BiomeBuilder()
                    .hasPrecipitation(false)
                    .temperature(2.0F)
                    .downfall(0.0F)
                    .specialEffects(new BiomeSpecialEffects.Builder()
                            .fogColor(0xD9AD47)
                            .skyColor(0xD9AD47)
                            .waterColor(0xC9B926)
                            .waterFogColor(0x52490D)
                            .build())
                    .mobSpawnSettings(venusSpawns.build())
                    .generationSettings(venusGen.build())
                    .build());
        }
    }

    private static void bootstrapNoiseSettings(BootstrapContext<NoiseGeneratorSettings> context) {
        NoiseRouter router = NoiseGeneratorSettings.overworld(context, false, false).noiseRouter();
        SurfaceRules.RuleSource marsSurface = SurfaceRules.sequence(
                SurfaceRules.ifTrue(
                        SurfaceRules.verticalGradient("bedrock_floor", VerticalAnchor.bottom(), VerticalAnchor.aboveBottom(5)),
                        SurfaceRules.state(Blocks.BEDROCK.defaultBlockState())),
                SurfaceRules.ifTrue(
                        SurfaceRules.ON_FLOOR,
                        SurfaceRules.state(MarsBlocks.MARS_SURFACE_ROCK.get().defaultBlockState())),
                SurfaceRules.ifTrue(
                        SurfaceRules.UNDER_FLOOR,
                        SurfaceRules.state(MarsBlocks.MARS_SUBSURFACE_ROCK.get().defaultBlockState())));

        context.register(MarsDimensions.MARS_NOISE_SETTINGS, new NoiseGeneratorSettings(
                NoiseSettings.create(-32, 384, 1, 2),
                MarsBlocks.MARS_STONE.get().defaultBlockState(),
                Blocks.AIR.defaultBlockState(),
                router,
                marsSurface,
                List.of(),
                -32,
                false,
                false,
                false,
                false));

        SurfaceRules.RuleSource venusSurface = SurfaceRules.sequence(
                SurfaceRules.ifTrue(
                        SurfaceRules.verticalGradient("bedrock_floor", VerticalAnchor.bottom(), VerticalAnchor.aboveBottom(5)),
                        SurfaceRules.state(Blocks.BEDROCK.defaultBlockState())),
                SurfaceRules.ifTrue(
                        SurfaceRules.ON_FLOOR,
                        SurfaceRules.state(VenusBlocks.VENUS_ROCK_0.get().defaultBlockState())),
                SurfaceRules.ifTrue(
                        SurfaceRules.UNDER_FLOOR,
                        SurfaceRules.state(VenusBlocks.VENUS_ROCK_1.get().defaultBlockState())));

        context.register(VenusDimensions.VENUS_NOISE_SETTINGS, new NoiseGeneratorSettings(
                NoiseSettings.create(-32, 384, 1, 2),
                VenusBlocks.VENUS_ROCK_2.get().defaultBlockState(),
                Blocks.AIR.defaultBlockState(),
                router,
                venusSurface,
                List.of(),
                -32,
                false,
                false,
                false,
                false));
    }

    private static void bootstrapLevelStems(BootstrapContext<LevelStem> context) {
        HolderGetter<DimensionType> dimTypes = context.lookup(Registries.DIMENSION_TYPE);
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        HolderGetter<NoiseGeneratorSettings> noiseSettings = context.lookup(Registries.NOISE_SETTINGS);

        context.register(MarsDimensions.MARS_LEVEL_STEM, new LevelStem(
                dimTypes.getOrThrow(MarsDimensions.MARS_TYPE),
                new NoiseBasedChunkGenerator(
                        new FixedBiomeSource(biomes.getOrThrow(MarsDimensions.MARS_BIOME)),
                        noiseSettings.getOrThrow(MarsDimensions.MARS_NOISE_SETTINGS))));

        context.register(AsteroidsDimensions.ASTEROIDS_LEVEL_STEM, new LevelStem(
                dimTypes.getOrThrow(AsteroidsDimensions.ASTEROIDS_TYPE),
                new AsteroidChunkGenerator(biomes.getOrThrow(AsteroidsDimensions.ASTEROIDS_BIOME))));

        context.register(VenusDimensions.VENUS_LEVEL_STEM, new LevelStem(
                dimTypes.getOrThrow(VenusDimensions.VENUS_TYPE),
                new NoiseBasedChunkGenerator(
                        new FixedBiomeSource(biomes.getOrThrow(VenusDimensions.VENUS_FLAT_BIOME)),
                        noiseSettings.getOrThrow(VenusDimensions.VENUS_NOISE_SETTINGS))));
    }

    private static void bootstrapStructures(BootstrapContext<Structure> context) {
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        HolderSet<Biome> marsBiomes = HolderSet.direct(biomes.getOrThrow(MarsDimensions.MARS_BIOME));
        HolderSet<Biome> asteroidsBiomes = HolderSet.direct(biomes.getOrThrow(AsteroidsDimensions.ASTEROIDS_BIOME));
        HolderSet<Biome> venusBiomes = HolderSet.direct(biomes.getOrThrow(VenusDimensions.VENUS_FLAT_BIOME));

        context.register(MarsStructures.MARS_DUNGEON_KEY, new MarsDungeonStructure(
                new Structure.StructureSettings(
                        marsBiomes, Map.of(),
                        GenerationStep.Decoration.UNDERGROUND_STRUCTURES, TerrainAdjustment.NONE)));

        context.register(AsteroidsStructures.ABANDONED_BASE_KEY, new AbandonedBaseStructure(
                new Structure.StructureSettings(
                        asteroidsBiomes, Map.of(),
                        GenerationStep.Decoration.SURFACE_STRUCTURES, TerrainAdjustment.NONE)));

        context.register(VenusStructures.VENUS_DUNGEON_KEY, new VenusDungeonStructure(
                new Structure.StructureSettings(
                        venusBiomes, Map.of(),
                        GenerationStep.Decoration.UNDERGROUND_STRUCTURES, TerrainAdjustment.NONE)));
    }

    private static void bootstrapStructureSets(BootstrapContext<StructureSet> context) {
        HolderGetter<Structure> structures = context.lookup(Registries.STRUCTURE);

        context.register(MarsStructures.MARS_DUNGEON_SET, new StructureSet(
                structures.getOrThrow(MarsStructures.MARS_DUNGEON_KEY),
                new RandomSpreadStructurePlacement(24, 8, RandomSpreadType.LINEAR, 14357621)));

        context.register(AsteroidsStructures.ABANDONED_BASE_SET, new StructureSet(
                structures.getOrThrow(AsteroidsStructures.ABANDONED_BASE_KEY),
                new RandomSpreadStructurePlacement(32, 10, RandomSpreadType.LINEAR, 14357627)));

        context.register(VenusStructures.VENUS_DUNGEON_SET, new StructureSet(
                structures.getOrThrow(VenusStructures.VENUS_DUNGEON_KEY),
                new RandomSpreadStructurePlacement(24, 8, RandomSpreadType.LINEAR, 14357631)));
    }
}
