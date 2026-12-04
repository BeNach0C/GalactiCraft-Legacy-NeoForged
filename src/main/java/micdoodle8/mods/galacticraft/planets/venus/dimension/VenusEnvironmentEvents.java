/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus.dimension;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.atmosphere.OxygenAtmosphereManager;
import micdoodle8.mods.galacticraft.planets.venus.VenusBlocks;
import micdoodle8.mods.galacticraft.planets.venus.VenusItems;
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
public final class VenusEnvironmentEvents {
    private static final ResourceLocation VENUS_GRAVITY_ID =
            Constants.rl(Constants.MOD_ID_PLANETS, "venus_gravity");
    private static final AttributeModifier VENUS_GRAVITY_MOD = new AttributeModifier(
            VENUS_GRAVITY_ID, -0.10, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);

    private VenusEnvironmentEvents() {
    }

    public static boolean isThermalTier2Item(ItemStack stack) {
        return stack.is(VenusItems.THERMAL_HELMET_T2.get())
                || stack.is(VenusItems.THERMAL_CHESTPLATE_T2.get())
                || stack.is(VenusItems.THERMAL_LEGGINGS_T2.get())
                || stack.is(VenusItems.THERMAL_BOOTS_T2.get());
    }

    public static boolean hasThermalTier2Protection(Player player) {
        for (EquipmentSlot slot : new EquipmentSlot[]{
                EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            if (isThermalTier2Item(player.getItemBySlot(slot))) {
                return true;
            }
        }
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            if (isThermalTier2Item(player.getInventory().getItem(i))) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasShieldController(Player player) {
        if (player.getOffhandItem().is(VenusItems.SHIELD_CONTROLLER.get())
                || player.getMainHandItem().is(VenusItems.SHIELD_CONTROLLER.get())) {
            return true;
        }
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            if (player.getInventory().getItem(i).is(VenusItems.SHIELD_CONTROLLER.get())) {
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
        boolean onVenus = living.level().dimension().equals(VenusDimensions.VENUS);
        if (gravity != null) {
            boolean has = gravity.hasModifier(VENUS_GRAVITY_ID);
            if (onVenus && !has) {
                gravity.addTransientModifier(VENUS_GRAVITY_MOD);
            } else if (!onVenus && has) {
                gravity.removeModifier(VENUS_GRAVITY_ID);
            }
        }

        if (living.level().getBlockState(living.blockPosition()).is(VenusBlocks.SULPHURIC_ACID_BLOCK.get())
                && living.tickCount % 20 == 0
                && (!(living instanceof Player p) || (!p.isCreative() && !hasShieldController(p)))) {
            living.hurt(living.damageSources().magic(), 2.0F);
        }

        if (onVenus && living instanceof Player player && !player.isCreative() && !player.isSpectator()) {
            boolean sealed = OxygenAtmosphereManager.isPositionBreathable(player.level(), player.blockPosition().above());
            if (!sealed) {
                if (player.tickCount % 40 == 0 && !hasThermalTier2Protection(player)) {
                    player.hurt(player.damageSources().onFire(), 1.5F);
                }
                if (player.tickCount % 60 == 0
                        && player.level().canSeeSky(player.blockPosition().above())
                        && !hasShieldController(player)) {
                    player.hurt(player.damageSources().magic(), 1.0F);
                }
            }
        }
    }

    @SubscribeEvent
    public static void onLivingFall(LivingFallEvent event) {
        if (event.getEntity().level().dimension().equals(VenusDimensions.VENUS)) {
            event.setDistance(event.getDistance() * 0.90F);
        }
    }
}
