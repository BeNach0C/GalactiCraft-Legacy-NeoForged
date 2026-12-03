/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public final class MarsToolTiers {
    public static final Tier DESH = new SimpleTier(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            1024,
            5.0F,
            2.5F,
            10,
            () -> Ingredient.of(MarsItems.DESH_INGOT.get()));

    private MarsToolTiers() {
    }
}
