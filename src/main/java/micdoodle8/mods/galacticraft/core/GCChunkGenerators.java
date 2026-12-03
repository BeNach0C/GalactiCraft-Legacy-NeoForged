/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core;

import com.mojang.serialization.MapCodec;
import micdoodle8.mods.galacticraft.core.dimension.OrbitChunkGenerator;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class GCChunkGenerators {
    public static final DeferredRegister<MapCodec<? extends ChunkGenerator>> CHUNK_GENERATORS =
            DeferredRegister.create(Registries.CHUNK_GENERATOR, Constants.MOD_ID_CORE);

    public static final DeferredHolder<MapCodec<? extends ChunkGenerator>, MapCodec<OrbitChunkGenerator>> ORBIT =
            CHUNK_GENERATORS.register("orbit", () -> OrbitChunkGenerator.CODEC);

    private GCChunkGenerators() {
    }

    public static void register(IEventBus modEventBus) {
        CHUNK_GENERATORS.register(modEventBus);
    }
}
