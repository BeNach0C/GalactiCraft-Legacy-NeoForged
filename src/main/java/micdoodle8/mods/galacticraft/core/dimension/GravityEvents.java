/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.dimension;

import micdoodle8.mods.galacticraft.core.Constants;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingFallEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

/**
 * Applies low/zero-gravity attribute modifiers, scaled fall damage, and orbital atmospheric re-entry.
 */
@EventBusSubscriber(modid = Constants.MOD_ID_CORE)
public final class GravityEvents {
    private static final ResourceLocation MOON_GRAVITY_ID = Constants.rl("moon_gravity");
    private static final AttributeModifier MOON_GRAVITY_MOD = new AttributeModifier(
            MOON_GRAVITY_ID, -0.82, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);

    private static final ResourceLocation ORBIT_GRAVITY_ID = Constants.rl("orbit_gravity");
    private static final AttributeModifier ORBIT_GRAVITY_MOD = new AttributeModifier(
            ORBIT_GRAVITY_ID, -0.96, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);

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
        boolean onOrbit = living.level().dimension().equals(GCDimensions.OVERWORLD_ORBIT);

        syncModifier(gravity, MOON_GRAVITY_ID, MOON_GRAVITY_MOD, onMoon);
        syncModifier(gravity, ORBIT_GRAVITY_ID, ORBIT_GRAVITY_MOD, onOrbit);

        if (onOrbit && living instanceof ServerPlayer sp && sp.getY() < -32.0) {
            GCTravelHelper.travelPlayer(sp, Level.OVERWORLD, true);
        }
    }

    private static void syncModifier(
            AttributeInstance attr, ResourceLocation id, AttributeModifier mod, boolean active) {
        boolean has = attr.hasModifier(id);
        if (active && !has) {
            attr.addTransientModifier(mod);
        } else if (!active && has) {
            attr.removeModifier(id);
        }
    }

    @SubscribeEvent
    public static void onLivingFall(LivingFallEvent event) {
        if (event.getEntity().level().dimension().equals(GCDimensions.OVERWORLD_ORBIT)) {
            event.setDistance(0.0F);
        } else if (event.getEntity().level().dimension().equals(GCDimensions.MOON)) {
            event.setDistance(event.getDistance() * 0.35F);
        }
    }
}
