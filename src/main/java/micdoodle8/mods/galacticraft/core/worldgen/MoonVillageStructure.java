/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.worldgen;

import com.mojang.serialization.MapCodec;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;

public class MoonVillageStructure extends Structure {
    public static final MapCodec<MoonVillageStructure> CODEC = simpleCodec(MoonVillageStructure::new);

    public MoonVillageStructure(StructureSettings settings) {
        super(settings);
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
        int x = context.chunkPos().getMiddleBlockX();
        int z = context.chunkPos().getMiddleBlockZ();
        int surfaceY = context.chunkGenerator().getFirstOccupiedHeight(
                x, z, Heightmap.Types.WORLD_SURFACE_WG, context.heightAccessor(), context.randomState());
        BlockPos locator = new BlockPos(x, surfaceY, z);
        return Optional.of(new GenerationStub(locator, builder ->
                builder.addPiece(new MoonVillagePiece(x, surfaceY, z))));
    }

    @Override
    public StructureType<?> type() {
        return GCStructures.MOON_VILLAGE.get();
    }
}
