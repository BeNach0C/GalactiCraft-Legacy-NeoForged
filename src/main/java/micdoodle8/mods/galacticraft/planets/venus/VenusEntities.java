/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.planets.venus.entities.EntryPodVenusEntity;
import micdoodle8.mods.galacticraft.planets.venus.entities.JuicerEntity;
import micdoodle8.mods.galacticraft.planets.venus.entities.SpiderQueenEntity;
import micdoodle8.mods.galacticraft.planets.venus.entities.WebShotEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class VenusEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.ENTITY_TYPE, Constants.MOD_ID_PLANETS);

    public static final DeferredHolder<EntityType<?>, EntityType<JuicerEntity>> JUICER =
            ENTITIES.register("juicer", () -> EntityType.Builder.of(JuicerEntity::new, MobCategory.MONSTER)
                    .sized(0.85F, 0.65F)
                    .clientTrackingRange(8)
                    .build("juicer"));

    public static final DeferredHolder<EntityType<?>, EntityType<WebShotEntity>> WEB_SHOT =
            ENTITIES.register("web_shot", () -> EntityType.Builder.of(WebShotEntity::new, MobCategory.MISC)
                    .sized(0.4F, 0.4F)
                    .clientTrackingRange(8)
                    .updateInterval(5)
                    .build("web_shot"));

    public static final DeferredHolder<EntityType<?>, EntityType<SpiderQueenEntity>> SPIDER_QUEEN =
            ENTITIES.register("spider_queen", () -> EntityType.Builder.of(SpiderQueenEntity::new, MobCategory.MONSTER)
                    .sized(2.2F, 1.8F)
                    .clientTrackingRange(10)
                    .build("spider_queen"));

    public static final DeferredHolder<EntityType<?>, EntityType<EntryPodVenusEntity>> ENTRY_POD_VENUS =
            ENTITIES.register("entry_pod_venus", () -> EntityType.Builder.of(EntryPodVenusEntity::new, MobCategory.MISC)
                    .sized(2.0F, 3.0F)
                    .clientTrackingRange(10)
                    .build("entry_pod_venus"));

    private VenusEntities() {
    }

    public static void register(IEventBus modEventBus) {
        ENTITIES.register(modEventBus);
    }
}
