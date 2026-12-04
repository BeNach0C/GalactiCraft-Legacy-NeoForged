/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.compat.curios;

import java.util.function.Predicate;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.ModList;

/**
 * Safe optional bridge to Curios. Never loads Curios classes unless the {@code curios} mod is present.
 */
public final class CuriosCompat {
    private static final String CURIOS_MOD_ID = "curios";

    private CuriosCompat() {
    }

    public static boolean isLoaded() {
        return ModList.get() != null && ModList.get().isLoaded(CURIOS_MOD_ID);
    }

    public static boolean hasEquipped(Player player, Predicate<ItemStack> predicate) {
        return !findEquipped(player, predicate).isEmpty();
    }

    public static ItemStack findEquipped(Player player, Predicate<ItemStack> predicate) {
        if (player == null || !isLoaded()) {
            return ItemStack.EMPTY;
        }
        return CuriosCompatBridge.findEquipped(player, predicate);
    }
}
