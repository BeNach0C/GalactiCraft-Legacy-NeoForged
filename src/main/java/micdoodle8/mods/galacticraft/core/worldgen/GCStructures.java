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

    private GCStructures() {
    }
}
