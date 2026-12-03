/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids.items;

import java.util.List;
import micdoodle8.mods.galacticraft.core.Constants;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class AstroMinerItem extends Item {
    public AstroMinerItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        if (!level.isClientSide) {
            BlockPos spawn = context.getClickedPos().relative(context.getClickedFace());
            BuiltInRegistries.ENTITY_TYPE.getOptional(Constants.rl(Constants.MOD_ID_PLANETS, "astro_miner"))
                    .ifPresent(type -> {
                        Entity miner = type.create(level);
                        if (miner != null) {
                            CompoundTag homeTag = new CompoundTag();
                            homeTag.putInt("HomeX", spawn.getX());
                            homeTag.putInt("HomeY", spawn.getY());
                            homeTag.putInt("HomeZ", spawn.getZ());
                            miner.load(homeTag);
                            float yaw = context.getPlayer() != null ? context.getPlayer().getYRot() : 0.0F;
                            miner.moveTo(spawn.getX() + 0.5, spawn.getY() + 0.2, spawn.getZ() + 0.5, yaw, 0.0F);
                            level.addFreshEntity(miner);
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
        tooltip.add(Component.literal("Use on Miner Base or Asteroid terrain to deploy").withStyle(ChatFormatting.GRAY));
    }
}
