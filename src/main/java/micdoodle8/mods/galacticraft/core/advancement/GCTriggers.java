/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.advancement;

import com.mojang.serialization.Codec;
import java.util.Optional;
import micdoodle8.mods.galacticraft.core.Constants;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Custom Galacticraft {@link CriterionTrigger}s matching Legacy {@code GCTriggers}.
 */
public final class GCTriggers {
    public static final DeferredRegister<CriterionTrigger<?>> TRIGGERS =
            DeferredRegister.create(Registries.TRIGGER_TYPE, Constants.MOD_ID_CORE);

    public static final DeferredHolder<CriterionTrigger<?>, SimpleTrigger> LAUNCH_ROCKET =
            TRIGGERS.register("launch_rocket", SimpleTrigger::new);
    public static final DeferredHolder<CriterionTrigger<?>, SimpleTrigger> FIND_MOON_BOSS =
            TRIGGERS.register("boss_moon", SimpleTrigger::new);
    public static final DeferredHolder<CriterionTrigger<?>, SimpleTrigger> CREATE_SPACE_STATION =
            TRIGGERS.register("create_space_station", SimpleTrigger::new);

    private GCTriggers() {
    }

    public static void register(IEventBus modEventBus) {
        TRIGGERS.register(modEventBus);
    }

    public static final class SimpleTrigger extends SimpleCriterionTrigger<SimpleTrigger.Instance> {
        @Override
        public Codec<Instance> codec() {
            return Instance.CODEC;
        }

        public void trigger(ServerPlayer player) {
            this.trigger(player, instance -> true);
        }

        public record Instance(Optional<ContextAwarePredicate> player)
                implements SimpleCriterionTrigger.SimpleInstance {
            public static final Codec<Instance> CODEC = ContextAwarePredicate.CODEC
                    .optionalFieldOf("player")
                    .xmap(Instance::new, Instance::player)
                    .codec();
        }
    }
}
