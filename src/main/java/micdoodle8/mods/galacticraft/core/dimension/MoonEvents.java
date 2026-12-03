/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.dimension;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.GCEntities;
import micdoodle8.mods.galacticraft.core.entities.MeteorEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

/**
 * Periodically spawns lunar meteorites above players exploring the Moon.
 */
@EventBusSubscriber(modid = Constants.MOD_ID_CORE)
public final class MoonEvents {
    private MoonEvents() {
    }

    @SubscribeEvent
    public static void onLevelTick(LevelTickEvent.Post event) {
        if (!(event.getLevel() instanceof ServerLevel sl) || !sl.dimension().equals(GCDimensions.MOON)) {
            return;
        }
        if (sl.getGameTime() % 200 != 0 || sl.players().isEmpty()) {
            return;
        }
        RandomSource rng = sl.getRandom();
        for (ServerPlayer player : sl.players()) {
            if (rng.nextInt(12) == 0) {
                MeteorEntity meteor = GCEntities.METEOR.get().create(sl);
                if (meteor != null) {
                    double ox = (rng.nextDouble() - 0.5) * 96.0;
                    double oz = (rng.nextDouble() - 0.5) * 96.0;
                    meteor.setPos(player.getX() + ox, 220.0, player.getZ() + oz);
                    meteor.setMeteorSize(1 + rng.nextInt(3));
                    meteor.setDeltaMovement((rng.nextDouble() - 0.5) * 0.4, -0.8, (rng.nextDouble() - 0.5) * 0.4);
                    sl.addFreshEntity(meteor);
                }
            }
        }
    }
}
