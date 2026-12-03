/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.dimension;

import micdoodle8.mods.galacticraft.core.Constants;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

/**
 * Steps space station spin state each tick in Overworld Orbit.
 */
@EventBusSubscriber(modid = Constants.MOD_ID_CORE)
public final class OrbitEvents {
    private OrbitEvents() {
    }

    @SubscribeEvent
    public static void onLevelTick(LevelTickEvent.Post event) {
        if (event.getLevel() instanceof ServerLevel sl && sl.dimension().equals(GCDimensions.OVERWORLD_ORBIT)) {
            SpaceStationData data = SpaceStationData.get(sl.getServer());
            data.tickAllStations();
        }
    }
}
