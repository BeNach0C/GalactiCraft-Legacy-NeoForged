/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core;

import micdoodle8.mods.galacticraft.core.entities.BuggyEntity;
import micdoodle8.mods.galacticraft.core.entities.LanderEntity;
import micdoodle8.mods.galacticraft.core.entities.Tier1RocketEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class GCEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.ENTITY_TYPE, Constants.MOD_ID_CORE);

    public static final DeferredHolder<EntityType<?>, EntityType<Tier1RocketEntity>> TIER_1_ROCKET =
            ENTITIES.register("rocket_t1", () -> EntityType.Builder.of(Tier1RocketEntity::new, MobCategory.MISC)
                    .sized(1.8F, 4.2F)
                    .clientTrackingRange(10)
                    .build("rocket_t1"));

    public static final DeferredHolder<EntityType<?>, EntityType<LanderEntity>> LANDER =
            ENTITIES.register("lander", () -> EntityType.Builder.of(LanderEntity::new, MobCategory.MISC)
                    .sized(2.0F, 2.2F)
                    .clientTrackingRange(10)
                    .build("lander"));

    public static final DeferredHolder<EntityType<?>, EntityType<BuggyEntity>> BUGGY =
            ENTITIES.register("buggy", () -> EntityType.Builder.of(BuggyEntity::new, MobCategory.MISC)
                    .sized(2.0F, 1.3F)
                    .clientTrackingRange(10)
                    .build("buggy"));

    private GCEntities() {
    }

    public static void register(IEventBus modEventBus) {
        ENTITIES.register(modEventBus);
    }
}
