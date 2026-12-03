/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.worldgen;

import micdoodle8.mods.galacticraft.core.Constants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Worldgen structure keys and registries for Mars dungeons.
 */
public final class MarsStructures {
    public static final ResourceKey<Structure> MARS_DUNGEON_KEY =
            ResourceKey.create(Registries.STRUCTURE, Constants.rl(Constants.MOD_ID_PLANETS, "mars_dungeon"));

    public static final ResourceKey<StructureSet> MARS_DUNGEON_SET =
            ResourceKey.create(Registries.STRUCTURE_SET, Constants.rl(Constants.MOD_ID_PLANETS, "mars_dungeon"));

    public static final DeferredRegister<StructureType<?>> STRUCTURE_TYPES =
            DeferredRegister.create(Registries.STRUCTURE_TYPE, Constants.MOD_ID_PLANETS);
    public static final DeferredRegister<StructurePieceType> STRUCTURE_PIECES =
            DeferredRegister.create(Registries.STRUCTURE_PIECE, Constants.MOD_ID_PLANETS);

    public static final DeferredHolder<StructureType<?>, StructureType<MarsDungeonStructure>> MARS_DUNGEON =
            STRUCTURE_TYPES.register("mars_dungeon", () -> () -> MarsDungeonStructure.CODEC);

    public static final DeferredHolder<StructurePieceType, StructurePieceType> MARS_DUNGEON_PIECE =
            STRUCTURE_PIECES.register("mars_dungeon_piece", () -> (StructurePieceType.ContextlessType) MarsDungeonPiece::new);

    private MarsStructures() {
    }

    public static void register(IEventBus modEventBus) {
        STRUCTURE_TYPES.register(modEventBus);
        STRUCTURE_PIECES.register(modEventBus);
    }
}
