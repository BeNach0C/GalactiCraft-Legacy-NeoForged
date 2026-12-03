/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids.dimension;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.atmosphere.OxygenAtmosphereManager;
import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingFallEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

@EventBusSubscriber(modid = Constants.MOD_ID_PLANETS)
public final class AsteroidsEnvironmentEvents {
    private static final ResourceLocation ASTEROIDS_GRAVITY_ID =
            Constants.rl(Constants.MOD_ID_PLANETS, "asteroids_gravity");
    private static final AttributeModifier ASTEROIDS_GRAVITY_MOD = new AttributeModifier(
            ASTEROIDS_GRAVITY_ID, -0.85, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);

    private AsteroidsEnvironmentEvents() {
    }

    public static boolean isThermalPaddingItem(ItemStack stack) {
        return stack.is(AsteroidsItems.THERMAL_HELMET.get())
                || stack.is(AsteroidsItems.THERMAL_CHESTPLATE.get())
                || stack.is(AsteroidsItems.THERMAL_LEGGINGS.get())
                || stack.is(AsteroidsItems.THERMAL_BOOTS.get());
    }

    public static boolean hasThermalProtection(Player player) {
        for (EquipmentSlot slot : new EquipmentSlot[]{
                EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            if (isThermalPaddingItem(player.getItemBySlot(slot))) {
                return true;
            }
        }
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            if (isThermalPaddingItem(player.getInventory().getItem(i))) {
                return true;
            }
        }
        return false;
    }

    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof LivingEntity living) || living.level().isClientSide) {
            return;
        }
        AttributeInstance gravity = living.getAttribute(Attributes.GRAVITY);
        boolean inAsteroids = living.level().dimension().equals(AsteroidsDimensions.ASTEROIDS);
        if (gravity != null) {
            boolean has = gravity.hasModifier(ASTEROIDS_GRAVITY_ID);
            if (inAsteroids && !has) {
                gravity.addTransientModifier(ASTEROIDS_GRAVITY_MOD);
            } else if (!inAsteroids && has) {
                gravity.removeModifier(ASTEROIDS_GRAVITY_ID);
            }
        }

        if (inAsteroids && living instanceof Player player
                && !player.isCreative() && !player.isSpectator()
                && player.tickCount % 40 == 0
                && !hasThermalProtection(player)
                && !OxygenAtmosphereManager.isPositionBreathable(player.level(), player.blockPosition().above())) {
            player.hurt(player.damageSources().freeze(), 1.0F);
        }
    }

    @SubscribeEvent
    public static void onLivingFall(LivingFallEvent event) {
        if (event.getEntity().level().dimension().equals(AsteroidsDimensions.ASTEROIDS)) {
            event.setDistance(event.getDistance() * 0.25F);
        }
    }
}
