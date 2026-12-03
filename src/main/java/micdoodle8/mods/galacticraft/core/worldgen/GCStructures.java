/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.worldgen;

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
 * Worldgen structure keys and registries for Galacticraft dungeons and colonies.
 */
public final class GCStructures {
    public static final ResourceKey<Structure> MOON_DUNGEON_KEY =
            ResourceKey.create(Registries.STRUCTURE, Constants.rl("moon_dungeon"));
    public static final ResourceKey<Structure> MOON_VILLAGE_KEY =
            ResourceKey.create(Registries.STRUCTURE, Constants.rl("moon_village"));

    public static final ResourceKey<StructureSet> MOON_DUNGEON_SET =
            ResourceKey.create(Registries.STRUCTURE_SET, Constants.rl("moon_dungeon"));
    public static final ResourceKey<StructureSet> MOON_VILLAGE_SET =
            ResourceKey.create(Registries.STRUCTURE_SET, Constants.rl("moon_village"));

    public static final DeferredRegister<StructureType<?>> STRUCTURE_TYPES =
            DeferredRegister.create(Registries.STRUCTURE_TYPE, Constants.MOD_ID_CORE);
    public static final DeferredRegister<StructurePieceType> STRUCTURE_PIECES =
            DeferredRegister.create(Registries.STRUCTURE_PIECE, Constants.MOD_ID_CORE);

    public static final DeferredHolder<StructureType<?>, StructureType<MoonDungeonStructure>> MOON_DUNGEON =
            STRUCTURE_TYPES.register("moon_dungeon", () -> () -> MoonDungeonStructure.CODEC);
    public static final DeferredHolder<StructureType<?>, StructureType<MoonVillageStructure>> MOON_VILLAGE =
            STRUCTURE_TYPES.register("moon_village", () -> () -> MoonVillageStructure.CODEC);

    public static final DeferredHolder<StructurePieceType, StructurePieceType> MOON_DUNGEON_PIECE =
            STRUCTURE_PIECES.register("moon_dungeon_piece", () -> (StructurePieceType.ContextlessType) MoonDungeonPiece::new);
    public static final DeferredHolder<StructurePieceType, StructurePieceType> MOON_VILLAGE_PIECE =
            STRUCTURE_PIECES.register("moon_village_piece", () -> (StructurePieceType.ContextlessType) MoonVillagePiece::new);

    private GCStructures() {
    }

    public static void register(IEventBus modEventBus) {
        STRUCTURE_TYPES.register(modEventBus);
        STRUCTURE_PIECES.register(modEventBus);
    }
}
