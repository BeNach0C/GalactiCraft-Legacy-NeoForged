/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public final class AsteroidsToolTiers {
    public static final Tier TITANIUM = new SimpleTier(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            760,
            8.5F,
            4.0F,
            16,
            () -> Ingredient.of(AsteroidsItems.TITANIUM_INGOT.get()));

    private AsteroidsToolTiers() {
    }
}
