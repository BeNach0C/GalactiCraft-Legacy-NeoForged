/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids.items;

import java.util.List;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.GCBlocks;
import micdoodle8.mods.galacticraft.core.GCDataComponents;
import micdoodle8.mods.galacticraft.core.blocks.LandingPadBlock;
import micdoodle8.mods.galacticraft.core.entities.IFuelableVehicle;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class Tier3RocketItem extends Item {
    public Tier3RocketItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos clicked = context.getClickedPos();
        BlockPos center = null;

        for (int dx = -1; dx <= 1 && center == null; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                BlockPos candidate = clicked.offset(dx, 0, dz);
                if (LandingPadBlock.isComplete3x3(level, candidate, GCBlocks.LANDING_PAD.get())) {
                    center = candidate;
                    break;
                }
            }
        }

        if (center == null) {
            return InteractionResult.FAIL;
        }

        if (!level.isClientSide) {
            BlockPos spawnCenter = center;
            BuiltInRegistries.ENTITY_TYPE.getOptional(Constants.rl(Constants.MOD_ID_PLANETS, "rocket_t3"))
                    .ifPresent(type -> {
                        Entity rocket = type.create(level);
                        if (rocket != null) {
                            rocket.moveTo(spawnCenter.getX() + 0.5, spawnCenter.getY() + 0.25, spawnCenter.getZ() + 0.5, 0.0F, 0.0F);
                            if (rocket instanceof IFuelableVehicle fuelable) {
                                int fuel = context.getItemInHand().getOrDefault(GCDataComponents.FUEL.get(), 0);
                                if (fuel > 0) {
                                    fuelable.fillFuel(fuel, false);
                                }
                            }
                            level.addFreshEntity(rocket);
                            if (context.getPlayer() == null || !context.getPlayer().isCreative()) {
                                context.getItemInHand().shrink(1);
                            }
                        }
                    });
        }

        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public void appendHoverText(
            ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        int fuel = stack.getOrDefault(GCDataComponents.FUEL.get(), 0);
        tooltip.add(Component.literal("Fuel: " + fuel + " / 1500 mB").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.literal("Place on a 3x3 Rocket Launch Pad").withStyle(ChatFormatting.DARK_GRAY));
    }
}
