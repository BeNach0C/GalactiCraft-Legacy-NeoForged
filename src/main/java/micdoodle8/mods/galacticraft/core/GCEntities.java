/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core;

import micdoodle8.mods.galacticraft.core.entities.AlienVillagerEntity;
import micdoodle8.mods.galacticraft.core.entities.BuggyEntity;
import micdoodle8.mods.galacticraft.core.entities.EvolvedCreeperEntity;
import micdoodle8.mods.galacticraft.core.entities.EvolvedEndermanEntity;
import micdoodle8.mods.galacticraft.core.entities.EvolvedSkeletonEntity;
import micdoodle8.mods.galacticraft.core.entities.EvolvedSpiderEntity;
import micdoodle8.mods.galacticraft.core.entities.EvolvedZombieEntity;
import micdoodle8.mods.galacticraft.core.entities.LanderEntity;
import micdoodle8.mods.galacticraft.core.entities.MeteorEntity;
import micdoodle8.mods.galacticraft.core.entities.SkeletonBossEntity;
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

    public static final DeferredHolder<EntityType<?>, EntityType<EvolvedZombieEntity>> EVOLVED_ZOMBIE =
            ENTITIES.register("evolved_zombie", () -> EntityType.Builder.of(EvolvedZombieEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build("evolved_zombie"));

    public static final DeferredHolder<EntityType<?>, EntityType<EvolvedSkeletonEntity>> EVOLVED_SKELETON =
            ENTITIES.register("evolved_skeleton", () -> EntityType.Builder.of(EvolvedSkeletonEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.99F)
                    .clientTrackingRange(8)
                    .build("evolved_skeleton"));

    public static final DeferredHolder<EntityType<?>, EntityType<EvolvedSpiderEntity>> EVOLVED_SPIDER =
            ENTITIES.register("evolved_spider", () -> EntityType.Builder.of(EvolvedSpiderEntity::new, MobCategory.MONSTER)
                    .sized(1.4F, 0.9F)
                    .clientTrackingRange(8)
                    .build("evolved_spider"));

    public static final DeferredHolder<EntityType<?>, EntityType<EvolvedCreeperEntity>> EVOLVED_CREEPER =
            ENTITIES.register("evolved_creeper", () -> EntityType.Builder.of(EvolvedCreeperEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.7F)
                    .clientTrackingRange(8)
                    .build("evolved_creeper"));

    public static final DeferredHolder<EntityType<?>, EntityType<EvolvedEndermanEntity>> EVOLVED_ENDERMAN =
            ENTITIES.register("evolved_enderman", () -> EntityType.Builder.of(EvolvedEndermanEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 2.9F)
                    .clientTrackingRange(8)
                    .build("evolved_enderman"));

    public static final DeferredHolder<EntityType<?>, EntityType<AlienVillagerEntity>> ALIEN_VILLAGER =
            ENTITIES.register("alien_villager", () -> EntityType.Builder.of(AlienVillagerEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(10)
                    .build("alien_villager"));

    public static final DeferredHolder<EntityType<?>, EntityType<SkeletonBossEntity>> SKELETON_BOSS =
            ENTITIES.register("skeleton_boss", () -> EntityType.Builder.of(SkeletonBossEntity::new, MobCategory.MONSTER)
                    .sized(1.5F, 4.0F)
                    .clientTrackingRange(10)
                    .build("skeleton_boss"));

    public static final DeferredHolder<EntityType<?>, EntityType<MeteorEntity>> METEOR =
            ENTITIES.register("meteor", () -> EntityType.Builder.of(MeteorEntity::new, MobCategory.MISC)
                    .sized(1.0F, 1.0F)
                    .clientTrackingRange(10)
                    .build("meteor"));

    private GCEntities() {
    }

    public static void register(IEventBus modEventBus) {
        ENTITIES.register(modEventBus);
    }
}
