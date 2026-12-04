/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus.worldgen;

import com.mojang.serialization.MapCodec;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;

public class VenusDungeonStructure extends Structure {
    public static final MapCodec<VenusDungeonStructure> CODEC = simpleCodec(VenusDungeonStructure::new);

    public VenusDungeonStructure(StructureSettings settings) {
        super(settings);
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
        int x = context.chunkPos().getMiddleBlockX();
        int z = context.chunkPos().getMiddleBlockZ();
        int surfaceY = context.chunkGenerator().getFirstOccupiedHeight(
                x, z, Heightmap.Types.WORLD_SURFACE_WG, context.heightAccessor(), context.randomState());
        int floorY = Math.max(-16, surfaceY - 26);
        BlockPos locator = new BlockPos(x, floorY, z);
        return Optional.of(new GenerationStub(locator, builder ->
                builder.addPiece(new VenusDungeonPiece(x, floorY, surfaceY, z))));
    }

    @Override
    public StructureType<?> type() {
        return VenusStructures.VENUS_DUNGEON.get();
    }
}
