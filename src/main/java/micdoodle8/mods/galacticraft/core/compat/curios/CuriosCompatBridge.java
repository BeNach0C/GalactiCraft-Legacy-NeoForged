/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.compat.curios;

import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotResult;

/**
 * Direct Curios API bridge; only classloaded when {@code curios} is present.
 */
final class CuriosCompatBridge {
    private CuriosCompatBridge() {
    }

    static ItemStack findEquipped(Player player, Predicate<ItemStack> predicate) {
        Optional<SlotResult> found = CuriosApi.getCuriosInventory(player)
                .flatMap(inv -> inv.findFirstCurio(predicate));
        return found.map(SlotResult::stack).orElse(ItemStack.EMPTY);
    }
}
