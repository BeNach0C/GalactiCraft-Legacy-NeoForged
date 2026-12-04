/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.oxygen;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.GCAttachments;
import micdoodle8.mods.galacticraft.core.GCItems;
import micdoodle8.mods.galacticraft.core.atmosphere.OxygenAtmosphereManager;
import micdoodle8.mods.galacticraft.core.attachments.GCPlayerGear;
import micdoodle8.mods.galacticraft.core.compat.curios.CuriosCompat;
import micdoodle8.mods.galacticraft.core.items.InfiniteOxygenCanisterItem;
import micdoodle8.mods.galacticraft.core.items.OxygenTankItem;
import micdoodle8.mods.galacticraft.core.items.ParachuteItem;
import micdoodle8.mods.galacticraft.core.network.GCNetwork;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.level.LevelEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

/**
 * Handles player oxygen consumption, vacuum suffocation, parachute glide, and HUD sync.
 */
@EventBusSubscriber(modid = Constants.MOD_ID_CORE)
public final class OxygenEvents {
    private static final int CONSUME_INTERVAL_TICKS = 9;
    private static final int SUFFOCATE_INTERVAL_TICKS = 20;

    private OxygenEvents() {
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        Level level = player.level();

        // Parachute glide works on both server and client for smooth motion
        GCPlayerGear gear = player.getData(GCAttachments.PLAYER_GEAR.get());
        boolean hasParachute = gear.hasParachute()
                || player.getMainHandItem().getItem() instanceof ParachuteItem
                || player.getOffhandItem().getItem() instanceof ParachuteItem
                || CuriosCompat.hasEquipped(player, stack -> stack.getItem() instanceof ParachuteItem);
        boolean parachuteActive = hasParachute
                && player.fallDistance > 4.0F
                && (OxygenAtmosphereManager.isVacuumDimension(level) || player.getY() > 120.0)
                && !player.onGround()
                && !player.isInWater()
                && !player.getAbilities().flying
                && player.getDeltaMovement().y < -0.15;
        if (parachuteActive) {
            player.setDeltaMovement(player.getDeltaMovement().x, Math.max(player.getDeltaMovement().y, -0.15), player.getDeltaMovement().z);
            player.resetFallDistance();
        }

        if (level.isClientSide || !(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        BlockPos headPos = BlockPos.containing(player.getX(), player.getEyeY(), player.getZ());
        boolean breathable = OxygenAtmosphereManager.isPositionBreathable(level, headPos);

        boolean hasMaskAndGear = gear.hasMaskAndGear()
                || (CuriosCompat.hasEquipped(player, stack -> stack.is(GCItems.OXYGEN_MASK.get()))
                && CuriosCompat.hasEquipped(player, stack -> stack.is(GCItems.OXYGEN_GEAR.get())));

        if (!breathable && !player.isCreative() && !player.isSpectator()) {
            boolean supplied = false;
            if (hasMaskAndGear) {
                supplied = hasAnyOxygen(gear)
                        || tankStored(CuriosCompat.findEquipped(player,
                        stack -> stack.getItem() instanceof OxygenTankItem || stack.getItem() instanceof InfiniteOxygenCanisterItem)) > 0;
                if (supplied && (player.tickCount % CONSUME_INTERVAL_TICKS) == 0) {
                    if (hasAnyOxygen(gear)) {
                        consumeOneOxygenUnit(gear);
                    } else {
                        ItemStack curioTank = CuriosCompat.findEquipped(player,
                                stack -> stack.getItem() instanceof OxygenTankItem || stack.getItem() instanceof InfiniteOxygenCanisterItem);
                        if (curioTank.getItem() instanceof OxygenTankItem tankItem) {
                            tankItem.consumeOxygen(curioTank, 1);
                        }
                    }
                }
            }
            if (!supplied && (player.tickCount % SUFFOCATE_INTERVAL_TICKS) == 0) {
                player.hurt(level.damageSources().drown(), 1.0F);
            }
        }

        if ((player.tickCount % 5) == 0) {
            ItemStack t1 = gear.getInventory().getStackInSlot(GCPlayerGear.SLOT_TANK_1);
            ItemStack t2 = gear.getInventory().getStackInSlot(GCPlayerGear.SLOT_TANK_2);
            PacketDistributor.sendToPlayer(serverPlayer, new GCNetwork.SyncOxygenHudPayload(
                    tankStored(t1),
                    tankMax(t1),
                    tankStored(t2),
                    tankMax(t2),
                    hasMaskAndGear,
                    breathable));
        }
    }

    @SubscribeEvent
    public static void onBlockPlace(BlockEvent.EntityPlaceEvent event) {
        if (!(event.getLevel() instanceof Level level) || level.isClientSide) {
            return;
        }
        if (!event.getPlacedBlock().is(Blocks.TORCH) && !event.getPlacedBlock().is(Blocks.WALL_TORCH)) {
            return;
        }
        BlockPos pos = event.getPos();
        if (OxygenAtmosphereManager.isVacuumDimension(level)
                && !OxygenAtmosphereManager.isPositionBreathable(level, pos)) {
            event.setCanceled(true);
            level.playSound(null, pos, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 0.7F, 1.2F);
            if (event.getEntity() instanceof Player player) {
                player.displayClientMessage(
                        Component.literal("§eTorches cannot burn in vacuum! Use a Glowstone Torch."), true);
            }
        }
    }

    @SubscribeEvent
    public static void onLevelUnload(LevelEvent.Unload event) {
        if (event.getLevel() instanceof Level level && !level.isClientSide) {
            OxygenAtmosphereManager.clearLevel(level.dimension());
        }
    }

    private static boolean hasAnyOxygen(GCPlayerGear gear) {
        return tankStored(gear.getInventory().getStackInSlot(GCPlayerGear.SLOT_TANK_1)) > 0
                || tankStored(gear.getInventory().getStackInSlot(GCPlayerGear.SLOT_TANK_2)) > 0;
    }

    private static void consumeOneOxygenUnit(GCPlayerGear gear) {
        ItemStack t1 = gear.getInventory().getStackInSlot(GCPlayerGear.SLOT_TANK_1);
        if (t1.getItem() instanceof InfiniteOxygenCanisterItem) {
            return;
        }
        ItemStack t2 = gear.getInventory().getStackInSlot(GCPlayerGear.SLOT_TANK_2);
        if (t2.getItem() instanceof InfiniteOxygenCanisterItem) {
            return;
        }
        if (t1.getItem() instanceof OxygenTankItem tank1 && tank1.consumeOxygen(t1, 1) > 0) {
            return;
        }
        if (t2.getItem() instanceof OxygenTankItem tank2) {
            tank2.consumeOxygen(t2, 1);
        }
    }

    private static int tankStored(ItemStack stack) {
        if (stack.getItem() instanceof InfiniteOxygenCanisterItem) {
            return 1;
        }
        if (stack.getItem() instanceof OxygenTankItem tank) {
            return tank.getOxygenStored(stack);
        }
        return 0;
    }

    private static int tankMax(ItemStack stack) {
        if (stack.getItem() instanceof InfiniteOxygenCanisterItem) {
            return 1;
        }
        if (stack.getItem() instanceof OxygenTankItem tank) {
            return tank.getMaxOxygen();
        }
        return 0;
    }
}
