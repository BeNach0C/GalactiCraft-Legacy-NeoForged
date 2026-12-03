/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public final class GCToolTiers {
    // Legacy TOOL_STEEL: harvestLevel=3 (diamond), uses=768, speed=5.0F, attackDamageBonus=2.0F, enchantability=8
    public static final Tier STEEL = new SimpleTier(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            768,
            5.0F,
            2.0F,
            8,
            () -> Ingredient.of(GCItems.COMPRESSED_STEEL.get()));

    private GCToolTiers() {
    }
}
