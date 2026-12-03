/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/**
 * Martian sleep/respawn station allowing players to set respawn point on Mars and heal.
 */
public class CryogenicChamberBlock extends Block {
    public CryogenicChamberBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useWithoutItem(
            BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide && player instanceof ServerPlayer sp) {
            sp.setRespawnPosition(level.dimension(), pos.above(), sp.getYRot(), true, false);
            sp.heal(sp.getMaxHealth());
            if (level instanceof ServerLevel sl && !sl.isDay()) {
                long dayTime = sl.getDayTime();
                long nextMorning = ((dayTime / 24000L) + 1L) * 24000L + 1000L;
                sl.setDayTime(nextMorning);
            }
            sp.displayClientMessage(Component.literal("Cryogenic Chamber: Respawn point set and player restored."), true);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
