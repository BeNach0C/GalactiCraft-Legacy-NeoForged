/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.planets.mars.entities.CargoRocketEntity;
import micdoodle8.mods.galacticraft.planets.mars.entities.CreeperBossEntity;
import micdoodle8.mods.galacticraft.planets.mars.entities.SlimelingEntity;
import micdoodle8.mods.galacticraft.planets.mars.entities.SludgelingEntity;
import micdoodle8.mods.galacticraft.planets.mars.entities.Tier2RocketEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class MarsEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.ENTITY_TYPE, Constants.MOD_ID_PLANETS);

    public static final DeferredHolder<EntityType<?>, EntityType<Tier2RocketEntity>> TIER_2_ROCKET =
            ENTITIES.register("rocket_t2", () -> EntityType.Builder.of(Tier2RocketEntity::new, MobCategory.MISC)
                    .sized(1.8F, 4.9F)
                    .clientTrackingRange(10)
                    .build("rocket_t2"));

    public static final DeferredHolder<EntityType<?>, EntityType<CargoRocketEntity>> CARGO_ROCKET =
            ENTITIES.register("cargo_rocket", () -> EntityType.Builder.of(CargoRocketEntity::new, MobCategory.MISC)
                    .sized(1.8F, 3.8F)
                    .clientTrackingRange(10)
                    .build("cargo_rocket"));

    public static final DeferredHolder<EntityType<?>, EntityType<SludgelingEntity>> SLUDGELING =
            ENTITIES.register("sludgeling", () -> EntityType.Builder.of(SludgelingEntity::new, MobCategory.MONSTER)
                    .sized(0.5F, 0.35F)
                    .clientTrackingRange(8)
                    .build("sludgeling"));

    public static final DeferredHolder<EntityType<?>, EntityType<SlimelingEntity>> SLIMELING =
            ENTITIES.register("slimeling", () -> EntityType.Builder.of(SlimelingEntity::new, MobCategory.CREATURE)
                    .sized(0.75F, 0.75F)
                    .clientTrackingRange(8)
                    .build("slimeling"));

    public static final DeferredHolder<EntityType<?>, EntityType<CreeperBossEntity>> CREEPER_BOSS =
            ENTITIES.register("creeper_boss", () -> EntityType.Builder.of(CreeperBossEntity::new, MobCategory.MONSTER)
                    .sized(1.5F, 3.5F)
                    .clientTrackingRange(10)
                    .build("creeper_boss"));

    private MarsEntities() {
    }

    public static void register(IEventBus modEventBus) {
        ENTITIES.register(modEventBus);
    }
}
