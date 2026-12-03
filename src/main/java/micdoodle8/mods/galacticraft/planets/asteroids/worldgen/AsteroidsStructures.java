/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids.worldgen;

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

public final class AsteroidsStructures {
    public static final ResourceKey<Structure> ABANDONED_BASE_KEY =
            ResourceKey.create(Registries.STRUCTURE, Constants.rl(Constants.MOD_ID_PLANETS, "abandoned_base"));

    public static final ResourceKey<StructureSet> ABANDONED_BASE_SET =
            ResourceKey.create(Registries.STRUCTURE_SET, Constants.rl(Constants.MOD_ID_PLANETS, "abandoned_base"));

    public static final DeferredRegister<StructureType<?>> STRUCTURE_TYPES =
            DeferredRegister.create(Registries.STRUCTURE_TYPE, Constants.MOD_ID_PLANETS);
    public static final DeferredRegister<StructurePieceType> STRUCTURE_PIECES =
            DeferredRegister.create(Registries.STRUCTURE_PIECE, Constants.MOD_ID_PLANETS);

    public static final DeferredHolder<StructureType<?>, StructureType<AbandonedBaseStructure>> ABANDONED_BASE =
            STRUCTURE_TYPES.register("abandoned_base", () -> () -> AbandonedBaseStructure.CODEC);

    public static final DeferredHolder<StructurePieceType, StructurePieceType> ABANDONED_BASE_PIECE =
            STRUCTURE_PIECES.register("abandoned_base_piece", () -> (StructurePieceType.ContextlessType) AbandonedBasePiece::new);

    private AsteroidsStructures() {
    }

    public static void register(IEventBus modEventBus) {
        STRUCTURE_TYPES.register(modEventBus);
        STRUCTURE_PIECES.register(modEventBus);
    }
}
