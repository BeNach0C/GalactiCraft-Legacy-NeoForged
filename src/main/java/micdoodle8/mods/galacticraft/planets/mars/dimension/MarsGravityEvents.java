/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.dimension;

import micdoodle8.mods.galacticraft.core.Constants;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingFallEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

@EventBusSubscriber(modid = Constants.MOD_ID_PLANETS)
public final class MarsGravityEvents {
    private static final ResourceLocation MARS_GRAVITY_ID =
            Constants.rl(Constants.MOD_ID_PLANETS, "mars_gravity");
    private static final AttributeModifier MARS_GRAVITY_MOD = new AttributeModifier(
            MARS_GRAVITY_ID, -0.62, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);

    private MarsGravityEvents() {
    }

    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof LivingEntity living) || living.level().isClientSide) {
            return;
        }
        AttributeInstance gravity = living.getAttribute(Attributes.GRAVITY);
        if (gravity == null) {
            return;
        }
        boolean onMars = living.level().dimension().equals(MarsDimensions.MARS);
        boolean has = gravity.hasModifier(MARS_GRAVITY_ID);
        if (onMars && !has) {
            gravity.addTransientModifier(MARS_GRAVITY_MOD);
        } else if (!onMars && has) {
            gravity.removeModifier(MARS_GRAVITY_ID);
        }
    }

    @SubscribeEvent
    public static void onLivingFall(LivingFallEvent event) {
        if (event.getEntity().level().dimension().equals(MarsDimensions.MARS)) {
            event.setDistance(event.getDistance() * 0.55F);
        }
    }
}
