/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.planets.asteroids.entities.AstroMinerEntity;
import micdoodle8.mods.galacticraft.planets.asteroids.entities.GrappleEntity;
import micdoodle8.mods.galacticraft.planets.asteroids.entities.Tier3RocketEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class AsteroidsEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.ENTITY_TYPE, Constants.MOD_ID_PLANETS);

    public static final DeferredHolder<EntityType<?>, EntityType<Tier3RocketEntity>> TIER_3_ROCKET =
            ENTITIES.register("rocket_t3", () -> EntityType.Builder.of(Tier3RocketEntity::new, MobCategory.MISC)
                    .sized(1.8F, 5.4F)
                    .clientTrackingRange(10)
                    .build("rocket_t3"));

    public static final DeferredHolder<EntityType<?>, EntityType<AstroMinerEntity>> ASTRO_MINER =
            ENTITIES.register("astro_miner", () -> EntityType.Builder.of(AstroMinerEntity::new, MobCategory.MISC)
                    .sized(1.8F, 1.4F)
                    .clientTrackingRange(10)
                    .build("astro_miner"));

    public static final DeferredHolder<EntityType<?>, EntityType<GrappleEntity>> GRAPPLE_HOOK =
            ENTITIES.register("grapple_hook", () -> EntityType.Builder.of(GrappleEntity::new, MobCategory.MISC)
                    .sized(0.35F, 0.35F)
                    .clientTrackingRange(8)
                    .updateInterval(5)
                    .build("grapple_hook"));

    private AsteroidsEntities() {
    }

    public static void register(IEventBus modEventBus) {
        ENTITIES.register(modEventBus);
    }
}
