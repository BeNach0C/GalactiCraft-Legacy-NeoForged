/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.dimension;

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

/**
 * Applies low-gravity attribute modifiers and scaled fall damage inside low-gravity dimensions.
 */
@EventBusSubscriber(modid = Constants.MOD_ID_CORE)
public final class GravityEvents {
    private static final ResourceLocation MOON_GRAVITY_ID = Constants.rl("moon_gravity");
    private static final AttributeModifier MOON_GRAVITY_MOD = new AttributeModifier(
            MOON_GRAVITY_ID, -0.82, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);

    private GravityEvents() {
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
        boolean onMoon = living.level().dimension().equals(GCDimensions.MOON);
        boolean hasMod = gravity.hasModifier(MOON_GRAVITY_ID);
        if (onMoon && !hasMod) {
            gravity.addTransientModifier(MOON_GRAVITY_MOD);
        } else if (!onMoon && hasMod) {
            gravity.removeModifier(MOON_GRAVITY_ID);
        }
    }

    @SubscribeEvent
    public static void onLivingFall(LivingFallEvent event) {
        if (event.getEntity().level().dimension().equals(GCDimensions.MOON)) {
            event.setDistance(event.getDistance() * 0.35F);
        }
    }
}
