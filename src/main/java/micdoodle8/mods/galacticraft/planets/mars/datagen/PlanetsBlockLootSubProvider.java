/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.datagen;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import micdoodle8.mods.galacticraft.core.GCItems;
import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsBlocks;
import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsItems;
import micdoodle8.mods.galacticraft.planets.mars.MarsBlocks;
import micdoodle8.mods.galacticraft.planets.mars.MarsItems;
import micdoodle8.mods.galacticraft.planets.venus.VenusBlocks;
import micdoodle8.mods.galacticraft.planets.venus.VenusItems;
import net.minecraft.world.item.Items;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.neoforged.neoforge.registries.DeferredHolder;

public class PlanetsBlockLootSubProvider extends BlockLootSubProvider {
    public PlanetsBlockLootSubProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        dropSelf(MarsBlocks.MARS_SURFACE_ROCK.get());
        dropSelf(MarsBlocks.MARS_SUBSURFACE_ROCK.get());
        add(MarsBlocks.MARS_STONE.get(), block -> createSingleItemTableWithSilkTouch(block, MarsBlocks.MARS_COBBLESTONE.get()));
        dropSelf(MarsBlocks.MARS_COBBLESTONE.get());
        dropSelf(MarsBlocks.MARS_DUNGEON_BRICK.get());

        dropSelf(MarsBlocks.ORE_COPPER_MARS.get());
        dropSelf(MarsBlocks.ORE_TIN_MARS.get());
        dropSelf(MarsBlocks.ORE_IRON_MARS.get());
        add(MarsBlocks.ORE_DESH_MARS.get(), block -> createOreDrop(block, MarsItems.DESH_RAW.get()));

        dropSelf(MarsBlocks.BLOCK_DESH.get());
        dropSelf(MarsBlocks.MARS_COBBLESTONE_STAIRS.get());
        dropSelf(MarsBlocks.MARS_BRICK_STAIRS.get());
        dropSelf(MarsBlocks.CAVERNOUS_VINE.get());
        dropSelf(MarsBlocks.CREEPER_EGG.get());
        dropSelf(MarsBlocks.TREASURE_CHEST_T2.get());

        dropSelf(MarsBlocks.TERRAFORMER.get());
        dropSelf(MarsBlocks.CRYOGENIC_CHAMBER.get());
        dropSelf(MarsBlocks.LAUNCH_CONTROLLER.get());
        dropSelf(MarsBlocks.GAS_LIQUEFIER.get());
        dropSelf(MarsBlocks.METHANE_SYNTHESIZER.get());
        dropSelf(MarsBlocks.WATER_ELECTROLYZER.get());

        dropSelf(AsteroidsBlocks.ASTEROID_ROCK_0.get());
        dropSelf(AsteroidsBlocks.ASTEROID_ROCK_1.get());
        dropSelf(AsteroidsBlocks.ASTEROID_ROCK_2.get());
        dropSelf(AsteroidsBlocks.ORE_ALUMINUM_ASTEROIDS.get());
        add(AsteroidsBlocks.ORE_ILMENITE.get(), block -> createOreDrop(block, AsteroidsItems.SHARD_TITANIUM.get()));
        dropSelf(AsteroidsBlocks.ORE_IRON_ASTEROIDS.get());
        dropSelf(AsteroidsBlocks.BLOCK_TITANIUM.get());
        dropWhenSilkTouch(AsteroidsBlocks.DENSE_ICE.get());
        dropSelf(AsteroidsBlocks.WALKWAY.get());
        dropSelf(AsteroidsBlocks.BEAM_REFLECTOR.get());
        dropSelf(AsteroidsBlocks.BEAM_RECEIVER.get());
        dropSelf(AsteroidsBlocks.SHORT_RANGE_TELEPAD.get());
        dropSelf(AsteroidsBlocks.MINER_BASE.get());

        dropSelf(VenusBlocks.VENUS_ROCK_0.get());
        dropSelf(VenusBlocks.VENUS_ROCK_1.get());
        dropSelf(VenusBlocks.VENUS_ROCK_2.get());
        dropSelf(VenusBlocks.VENUS_ROCK_3.get());
        dropSelf(VenusBlocks.VENUS_ROCK_SCORCHED.get());
        dropSelf(VenusBlocks.DUNGEON_BRICK_VENUS_1.get());
        dropSelf(VenusBlocks.DUNGEON_BRICK_VENUS_2.get());
        dropSelf(VenusBlocks.ORE_ALUMINUM_VENUS.get());
        dropSelf(VenusBlocks.ORE_COPPER_VENUS.get());
        dropSelf(VenusBlocks.ORE_GALENA.get());
        add(VenusBlocks.ORE_QUARTZ_VENUS.get(), block -> createOreDrop(block, Items.QUARTZ));
        add(VenusBlocks.ORE_SILICON_VENUS.get(), block -> createOreDrop(block, GCItems.RAW_SILICON.get()));
        dropSelf(VenusBlocks.ORE_TIN_VENUS.get());
        add(VenusBlocks.ORE_SOLAR.get(), block -> createOreDrop(block, VenusItems.SOLAR_DUST.get()));
        dropSelf(VenusBlocks.BLOCK_LEAD.get());
        dropSelf(VenusBlocks.SPOUT.get());
        dropSelf(VenusBlocks.WEB_TORCH.get());
        dropSelf(VenusBlocks.CRASHED_PROBE.get());
        dropSelf(VenusBlocks.GEOTHERMAL_GENERATOR.get());
        dropSelf(VenusBlocks.SOLAR_ARRAY_MODULE.get());
        dropSelf(VenusBlocks.SOLAR_ARRAY_CONTROLLER.get());
        dropSelf(VenusBlocks.LASER_TURRET.get());
        dropSelf(VenusBlocks.TREASURE_CHEST_T3.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return Stream.of(
                        MarsBlocks.BLOCKS.getEntries().stream(),
                        AsteroidsBlocks.BLOCKS.getEntries().stream(),
                        VenusBlocks.BLOCKS.getEntries().stream())
                .flatMap(s -> s)
                .map(DeferredHolder::get)
                .filter(block -> !(block instanceof LiquidBlock)
                        && block != MarsBlocks.MARS_DUNGEON_SPAWNER.get()
                        && block != VenusBlocks.VENUS_DUNGEON_SPAWNER.get())
                .collect(Collectors.toList());
    }
}
