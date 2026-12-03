/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids.worldgen;

import com.mojang.serialization.MapCodec;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;

public class AbandonedBaseStructure extends Structure {
    public static final MapCodec<AbandonedBaseStructure> CODEC = simpleCodec(AbandonedBaseStructure::new);

    public AbandonedBaseStructure(StructureSettings settings) {
        super(settings);
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
        int x = context.chunkPos().getMiddleBlockX();
        int z = context.chunkPos().getMiddleBlockZ();
        int y = 112;
        BlockPos pos = new BlockPos(x, y, z);
        return Optional.of(new GenerationStub(pos, builder ->
                builder.addPiece(new AbandonedBasePiece(x, y, z))));
    }

    @Override
    public StructureType<?> type() {
        return AsteroidsStructures.ABANDONED_BASE.get();
    }
}
