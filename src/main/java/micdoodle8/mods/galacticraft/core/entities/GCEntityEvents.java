/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.entities;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.GCEntities;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@EventBusSubscriber(modid = Constants.MOD_ID_CORE)
public final class GCEntityEvents {
    private GCEntityEvents() {
    }

    @SubscribeEvent
    public static void onEntityAttributes(EntityAttributeCreationEvent event) {
        event.put(GCEntities.EVOLVED_ZOMBIE.get(), EvolvedZombieEntity.createAttributes().build());
        event.put(GCEntities.EVOLVED_SKELETON.get(), EvolvedSkeletonEntity.createAttributes().build());
        event.put(GCEntities.EVOLVED_SPIDER.get(), EvolvedSpiderEntity.createAttributes().build());
        event.put(GCEntities.EVOLVED_CREEPER.get(), EvolvedCreeperEntity.createAttributes().build());
        event.put(GCEntities.EVOLVED_ENDERMAN.get(), EvolvedEndermanEntity.createAttributes().build());
        event.put(GCEntities.ALIEN_VILLAGER.get(), AlienVillagerEntity.createAttributes().build());
        event.put(GCEntities.SKELETON_BOSS.get(), SkeletonBossEntity.createAttributes().build());
    }
}
