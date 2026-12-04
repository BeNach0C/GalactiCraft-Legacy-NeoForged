/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus;

import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsItems;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public final class VenusToolTiers {
    public static final Tier VOLCANIC = new SimpleTier(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            1561,
            10.0F,
            4.5F,
            18,
            () -> Ingredient.of(AsteroidsItems.TITANIUM_INGOT.get()));

    private VenusToolTiers() {
    }
}
