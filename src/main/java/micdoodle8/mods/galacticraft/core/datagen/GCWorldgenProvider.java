/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.datagen;

import java.util.List;
import java.util.OptionalLong;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.GCBlocks;
import micdoodle8.mods.galacticraft.core.GCEntities;
import micdoodle8.mods.galacticraft.core.dimension.GCDimensions;
import micdoodle8.mods.galacticraft.core.dimension.OrbitChunkGenerator;
import micdoodle8.mods.galacticraft.core.worldgen.GCStructures;
import micdoodle8.mods.galacticraft.core.worldgen.MoonDungeonStructure;
import micdoodle8.mods.galacticraft.core.worldgen.MoonVillageStructure;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.Carvers;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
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
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.DensityFunctions;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseRouter;
import net.minecraft.world.level.levelgen.Noises;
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
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class GCWorldgenProvider extends DatapackBuiltinEntriesProvider {
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_COPPER_CF =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.rl("ore_copper_gc"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_TIN_CF =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.rl("ore_tin_gc"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_ALUMINUM_CF =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.rl("ore_aluminum_gc"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_SILICON_CF =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.rl("ore_silicon"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> LAKE_OIL_CF =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.rl("lake_oil"));

    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_COPPER_MOON_CF =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.rl("ore_copper_moon"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_TIN_MOON_CF =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.rl("ore_tin_moon"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_CHEESE_MOON_CF =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.rl("ore_cheese_moon"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_SAPPHIRE_MOON_CF =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, Constants.rl("ore_sapphire_moon"));

    public static final ResourceKey<PlacedFeature> ORE_COPPER_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl("ore_copper_gc"));
    public static final ResourceKey<PlacedFeature> ORE_TIN_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl("ore_tin_gc"));
    public static final ResourceKey<PlacedFeature> ORE_ALUMINUM_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl("ore_aluminum_gc"));
    public static final ResourceKey<PlacedFeature> ORE_SILICON_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl("ore_silicon"));
    public static final ResourceKey<PlacedFeature> LAKE_OIL_SURFACE_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl("lake_oil_surface"));
    public static final ResourceKey<PlacedFeature> LAKE_OIL_UNDERGROUND_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl("lake_oil_underground"));

    public static final ResourceKey<PlacedFeature> ORE_COPPER_MOON_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl("ore_copper_moon"));
    public static final ResourceKey<PlacedFeature> ORE_TIN_MOON_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl("ore_tin_moon"));
    public static final ResourceKey<PlacedFeature> ORE_CHEESE_MOON_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl("ore_cheese_moon"));
    public static final ResourceKey<PlacedFeature> ORE_SAPPHIRE_MOON_PF =
            ResourceKey.create(Registries.PLACED_FEATURE, Constants.rl("ore_sapphire_moon"));

    public static final ResourceKey<BiomeModifier> ADD_OVERWORLD_ORES =
            ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, Constants.rl("add_overworld_ores"));
    public static final ResourceKey<BiomeModifier> ADD_OVERWORLD_OIL_LAKES =
            ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, Constants.rl("add_overworld_oil_lakes"));

    private static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, GCWorldgenProvider::bootstrapConfiguredFeatures)
            .add(Registries.PLACED_FEATURE, GCWorldgenProvider::bootstrapPlacedFeatures)
            .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, GCWorldgenProvider::bootstrapBiomeModifiers)
            .add(Registries.DIMENSION_TYPE, GCWorldgenProvider::bootstrapDimensionTypes)
            .add(Registries.BIOME, GCWorldgenProvider::bootstrapBiomes)
            .add(Registries.NOISE_SETTINGS, GCWorldgenProvider::bootstrapNoiseSettings)
            .add(Registries.LEVEL_STEM, GCWorldgenProvider::bootstrapLevelStems)
            .add(Registries.STRUCTURE, GCWorldgenProvider::bootstrapStructures)
            .add(Registries.STRUCTURE_SET, GCWorldgenProvider::bootstrapStructureSets);

    public GCWorldgenProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(Constants.MOD_ID_CORE));
    }

    @SuppressWarnings("deprecation")
    private static void bootstrapConfiguredFeatures(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        TagMatchTest stoneReplaceable = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
        BlockMatchTest moonStone = new BlockMatchTest(GCBlocks.MOON_STONE.get());

        context.register(ORE_COPPER_CF, new ConfiguredFeature<>(
                Feature.ORE, new OreConfiguration(stoneReplaceable, GCBlocks.ORE_COPPER.get().defaultBlockState(), 7)));
        context.register(ORE_TIN_CF, new ConfiguredFeature<>(
                Feature.ORE, new OreConfiguration(stoneReplaceable, GCBlocks.ORE_TIN.get().defaultBlockState(), 7)));
        context.register(ORE_ALUMINUM_CF, new ConfiguredFeature<>(
                Feature.ORE, new OreConfiguration(stoneReplaceable, GCBlocks.ORE_ALUMINUM.get().defaultBlockState(), 7)));
        context.register(ORE_SILICON_CF, new ConfiguredFeature<>(
                Feature.ORE, new OreConfiguration(stoneReplaceable, GCBlocks.ORE_SILICON.get().defaultBlockState(), 7)));

        context.register(ORE_COPPER_MOON_CF, new ConfiguredFeature<>(
                Feature.ORE, new OreConfiguration(moonStone, GCBlocks.ORE_COPPER_MOON.get().defaultBlockState(), 7)));
        context.register(ORE_TIN_MOON_CF, new ConfiguredFeature<>(
                Feature.ORE, new OreConfiguration(moonStone, GCBlocks.ORE_TIN_MOON.get().defaultBlockState(), 7)));
        context.register(ORE_CHEESE_MOON_CF, new ConfiguredFeature<>(
                Feature.ORE, new OreConfiguration(moonStone, GCBlocks.ORE_CHEESE_MOON.get().defaultBlockState(), 5)));
        context.register(ORE_SAPPHIRE_MOON_CF, new ConfiguredFeature<>(
                Feature.ORE, new OreConfiguration(moonStone, GCBlocks.ORE_SAPPHIRE_MOON.get().defaultBlockState(), 4)));

        context.register(LAKE_OIL_CF, new ConfiguredFeature<>(
                Feature.LAKE,
                new LakeFeature.Configuration(
                        BlockStateProvider.simple(GCBlocks.CRUDE_OIL.get().defaultBlockState()),
                        BlockStateProvider.simple(Blocks.STONE.defaultBlockState()))));
    }

    private static void bootstrapPlacedFeatures(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configured = context.lookup(Registries.CONFIGURED_FEATURE);

        // Exact Legacy Overworld ore distributions (GalacticraftCore.java:417-432)
        registerOre(context, ORE_COPPER_PF, configured.getOrThrow(ORE_COPPER_CF), 24, 0, 75);
        registerOre(context, ORE_TIN_PF, configured.getOrThrow(ORE_TIN_CF), 22, 0, 60);
        registerOre(context, ORE_ALUMINUM_PF, configured.getOrThrow(ORE_ALUMINUM_CF), 18, 0, 45);
        registerOre(context, ORE_SILICON_PF, configured.getOrThrow(ORE_SILICON_CF), 3, 0, 25);

        // Moon ore distributions
        registerOre(context, ORE_COPPER_MOON_PF, configured.getOrThrow(ORE_COPPER_MOON_CF), 20, -24, 60);
        registerOre(context, ORE_TIN_MOON_PF, configured.getOrThrow(ORE_TIN_MOON_CF), 20, -24, 60);
        registerOre(context, ORE_CHEESE_MOON_PF, configured.getOrThrow(ORE_CHEESE_MOON_CF), 16, -24, 100);
        registerOre(context, ORE_SAPPHIRE_MOON_PF, configured.getOrThrow(ORE_SAPPHIRE_MOON_CF), 6, -24, 32);

        Holder<ConfiguredFeature<?, ?>> oilLake = configured.getOrThrow(LAKE_OIL_CF);
        context.register(LAKE_OIL_SURFACE_PF, new PlacedFeature(
                oilLake,
                List.of(
                        RarityFilter.onAverageOnceEvery(40),
                        InSquarePlacement.spread(),
                        HeightRangePlacement.uniform(VerticalAnchor.absolute(60), VerticalAnchor.absolute(90)),
                        BiomeFilter.biome())));
        context.register(LAKE_OIL_UNDERGROUND_PF, new PlacedFeature(
                oilLake,
                List.of(
                        RarityFilter.onAverageOnceEvery(16),
                        InSquarePlacement.spread(),
                        HeightRangePlacement.uniform(VerticalAnchor.absolute(10), VerticalAnchor.absolute(50)),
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

    private static void bootstrapBiomeModifiers(BootstrapContext<BiomeModifier> context) {
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        HolderGetter<PlacedFeature> placed = context.lookup(Registries.PLACED_FEATURE);
        HolderSet<Biome> overworld = biomes.getOrThrow(BiomeTags.IS_OVERWORLD);

        context.register(ADD_OVERWORLD_ORES, new BiomeModifiers.AddFeaturesBiomeModifier(
                overworld,
                HolderSet.direct(
                        placed.getOrThrow(ORE_COPPER_PF),
                        placed.getOrThrow(ORE_TIN_PF),
                        placed.getOrThrow(ORE_ALUMINUM_PF),
                        placed.getOrThrow(ORE_SILICON_PF)),
                GenerationStep.Decoration.UNDERGROUND_ORES));

        context.register(ADD_OVERWORLD_OIL_LAKES, new BiomeModifiers.AddFeaturesBiomeModifier(
                overworld,
                HolderSet.direct(
                        placed.getOrThrow(LAKE_OIL_SURFACE_PF),
                        placed.getOrThrow(LAKE_OIL_UNDERGROUND_PF)),
                GenerationStep.Decoration.LAKES));
    }

    private static void bootstrapDimensionTypes(BootstrapContext<DimensionType> context) {
        context.register(GCDimensions.MOON_TYPE, new DimensionType(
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
                Constants.rl("moon"),
                0.1F,
                new DimensionType.MonsterSettings(false, false, UniformInt.of(0, 7), 0)));

        context.register(GCDimensions.OVERWORLD_ORBIT_TYPE, new DimensionType(
                OptionalLong.empty(),
                true,
                false,
                false,
                false,
                1.0,
                false,
                false,
                -64,
                384,
                384,
                BlockTags.INFINIBURN_OVERWORLD,
                Constants.rl("overworld_orbit"),
                0.1F,
                new DimensionType.MonsterSettings(false, false, UniformInt.of(0, 7), 0)));
    }

    private static void bootstrapBiomes(BootstrapContext<Biome> context) {
        BiomeGenerationSettings.Builder gen = new BiomeGenerationSettings.Builder(
                context.lookup(Registries.PLACED_FEATURE),
                context.lookup(Registries.CONFIGURED_CARVER));
        gen.addCarver(GenerationStep.Carving.AIR, Carvers.CAVE);
        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, ORE_COPPER_MOON_PF);
        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, ORE_TIN_MOON_PF);
        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, ORE_CHEESE_MOON_PF);
        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, ORE_SAPPHIRE_MOON_PF);

        MobSpawnSettings.Builder moonSpawns = new MobSpawnSettings.Builder()
                .addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(GCEntities.EVOLVED_ZOMBIE.get(), 80, 1, 3))
                .addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(GCEntities.EVOLVED_SKELETON.get(), 80, 1, 3))
                .addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(GCEntities.EVOLVED_SPIDER.get(), 60, 1, 2))
                .addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(GCEntities.EVOLVED_CREEPER.get(), 50, 1, 2))
                .addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(GCEntities.EVOLVED_ENDERMAN.get(), 10, 1, 2));

        context.register(GCDimensions.MOON_BIOME, new Biome.BiomeBuilder()
                .hasPrecipitation(false)
                .temperature(0.0F)
                .downfall(0.0F)
                .specialEffects(new BiomeSpecialEffects.Builder()
                        .fogColor(0x000000)
                        .skyColor(0x000000)
                        .waterColor(0x3F76E4)
                        .waterFogColor(0x050533)
                        .build())
                .mobSpawnSettings(moonSpawns.build())
                .generationSettings(gen.build())
                .build());

        BiomeGenerationSettings.Builder orbitGen = new BiomeGenerationSettings.Builder(
                context.lookup(Registries.PLACED_FEATURE),
                context.lookup(Registries.CONFIGURED_CARVER));
        context.register(GCDimensions.ORBIT_BIOME, new Biome.BiomeBuilder()
                .hasPrecipitation(false)
                .temperature(0.0F)
                .downfall(0.0F)
                .specialEffects(new BiomeSpecialEffects.Builder()
                        .fogColor(0x000000)
                        .skyColor(0x000000)
                        .waterColor(0x3F76E4)
                        .waterFogColor(0x050533)
                        .build())
                .mobSpawnSettings(new MobSpawnSettings.Builder().build())
                .generationSettings(orbitGen.build())
                .build());
    }

    private static void bootstrapNoiseSettings(BootstrapContext<NoiseGeneratorSettings> context) {
        // Legacy 1.12.2-style Moon terrain: rolling cratered hills without 1.18+ mega-caverns
        DensityFunction terrainNoise = DensityFunctions.noise(
                context.lookup(Registries.NOISE).getOrThrow(Noises.CONTINENTALNESS), 0.35, 0.25);
        DensityFunction finalDensity = DensityFunctions.add(
                DensityFunctions.yClampedGradient(48, 92, 1.0, -1.0),
                DensityFunctions.mul(DensityFunctions.constant(0.45), terrainNoise));
        DensityFunction zero = DensityFunctions.zero();
        NoiseRouter router = new NoiseRouter(
                zero, zero, zero, zero, zero, zero, zero, zero, zero, zero, zero,
                finalDensity, zero, zero, zero);

        SurfaceRules.RuleSource moonSurface = SurfaceRules.sequence(
                SurfaceRules.ifTrue(
                        SurfaceRules.verticalGradient("bedrock_floor", VerticalAnchor.bottom(), VerticalAnchor.aboveBottom(5)),
                        SurfaceRules.state(Blocks.BEDROCK.defaultBlockState())),
                SurfaceRules.ifTrue(
                        SurfaceRules.ON_FLOOR,
                        SurfaceRules.state(GCBlocks.MOON_TURF.get().defaultBlockState())),
                SurfaceRules.ifTrue(
                        SurfaceRules.UNDER_FLOOR,
                        SurfaceRules.state(GCBlocks.MOON_DIRT.get().defaultBlockState())));

        context.register(GCDimensions.MOON_NOISE_SETTINGS, new NoiseGeneratorSettings(
                NoiseSettings.create(0, 128, 1, 2),
                GCBlocks.MOON_STONE.get().defaultBlockState(),
                Blocks.AIR.defaultBlockState(),
                router,
                moonSurface,
                List.of(),
                0,
                false,
                false,
                false,
                false));
    }

    private static void bootstrapLevelStems(BootstrapContext<LevelStem> context) {
        HolderGetter<DimensionType> dimTypes = context.lookup(Registries.DIMENSION_TYPE);
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        HolderGetter<NoiseGeneratorSettings> noiseSettings = context.lookup(Registries.NOISE_SETTINGS);

        context.register(GCDimensions.MOON_LEVEL_STEM, new LevelStem(
                dimTypes.getOrThrow(GCDimensions.MOON_TYPE),
                new NoiseBasedChunkGenerator(
                        new FixedBiomeSource(biomes.getOrThrow(GCDimensions.MOON_BIOME)),
                        noiseSettings.getOrThrow(GCDimensions.MOON_NOISE_SETTINGS))));

        context.register(GCDimensions.OVERWORLD_ORBIT_LEVEL_STEM, new LevelStem(
                dimTypes.getOrThrow(GCDimensions.OVERWORLD_ORBIT_TYPE),
                new OrbitChunkGenerator(biomes.getOrThrow(GCDimensions.ORBIT_BIOME))));
    }

    private static void bootstrapStructures(BootstrapContext<Structure> context) {
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        HolderSet<Biome> moonBiomes = HolderSet.direct(biomes.getOrThrow(GCDimensions.MOON_BIOME));

        context.register(GCStructures.MOON_DUNGEON_KEY, new MoonDungeonStructure(
                new Structure.StructureSettings(
                        moonBiomes, java.util.Map.of(),
                        GenerationStep.Decoration.UNDERGROUND_STRUCTURES, TerrainAdjustment.NONE)));

        context.register(GCStructures.MOON_VILLAGE_KEY, new MoonVillageStructure(
                new Structure.StructureSettings(
                        moonBiomes, java.util.Map.of(),
                        GenerationStep.Decoration.SURFACE_STRUCTURES, TerrainAdjustment.BEARD_THIN)));
    }

    private static void bootstrapStructureSets(BootstrapContext<StructureSet> context) {
        HolderGetter<Structure> structures = context.lookup(Registries.STRUCTURE);

        context.register(GCStructures.MOON_DUNGEON_SET, new StructureSet(
                structures.getOrThrow(GCStructures.MOON_DUNGEON_KEY),
                new RandomSpreadStructurePlacement(24, 8, RandomSpreadType.LINEAR, 14357617)));

        context.register(GCStructures.MOON_VILLAGE_SET, new StructureSet(
                structures.getOrThrow(GCStructures.MOON_VILLAGE_KEY),
                new RandomSpreadStructurePlacement(28, 10, RandomSpreadType.LINEAR, 14357619)));
    }
}
