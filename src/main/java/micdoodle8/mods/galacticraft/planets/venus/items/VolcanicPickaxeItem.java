/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus.items;

import java.util.List;
import micdoodle8.mods.galacticraft.planets.venus.VenusToolTiers;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.TooltipFlag;

/**
 * Legacy Volcanic Pickaxe: high-speed Venus dungeon prize pickaxe that ignites targets on hit.
 */
public class VolcanicPickaxeItem extends PickaxeItem {
    public VolcanicPickaxeItem(Properties properties) {
        super(VenusToolTiers.VOLCANIC, properties.attributes(PickaxeItem.createAttributes(VenusToolTiers.VOLCANIC, 2.0F, -2.6F)));
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        target.igniteForSeconds(4);
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public void appendHoverText(
            ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.literal("Superheated Titanium-Volcanic core").withStyle(ChatFormatting.GOLD));
    }
}
