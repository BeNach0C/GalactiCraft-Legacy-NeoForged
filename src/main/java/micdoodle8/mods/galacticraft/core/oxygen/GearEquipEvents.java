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
import micdoodle8.mods.galacticraft.core.attachments.GCPlayerGear;
import micdoodle8.mods.galacticraft.core.entities.IFuelableVehicle;
import micdoodle8.mods.galacticraft.core.items.InfiniteOxygenCanisterItem;
import micdoodle8.mods.galacticraft.core.items.OxygenTankItem;
import micdoodle8.mods.galacticraft.core.items.ParachuteItem;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.items.ItemStackHandler;

/**
 * Handles right-click equipping of Galacticraft space gear into {@link GCPlayerGear}
 * and interactive {@code prelaunch_checklist} inspection.
 */
@EventBusSubscriber(modid = Constants.MOD_ID_CORE)
public final class GearEquipEvents {
    private GearEquipEvents() {
    }

    @SubscribeEvent
    public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
        Player player = event.getEntity();
        ItemStack stack = event.getItemStack();
        if (stack.isEmpty()) {
            return;
        }

        if (stack.is(GCItems.PRELAUNCH_CHECKLIST.get())) {
            if (!player.level().isClientSide) {
                sendChecklist(player);
            }
            event.setCancellationResult(InteractionResult.sidedSuccess(player.level().isClientSide));
            event.setCanceled(true);
            return;
        }

        int targetSlot = resolveGearSlot(player, stack);
        if (targetSlot < 0) {
            return;
        }

        if (!player.level().isClientSide) {
            ItemStackHandler inv = player.getData(GCAttachments.PLAYER_GEAR.get()).getInventory();
            ItemStack existing = inv.getStackInSlot(targetSlot);
            ItemStack toEquip = stack.copyWithCount(1);
            inv.setStackInSlot(targetSlot, toEquip);
            if (!player.isCreative()) {
                stack.shrink(1);
            }
            if (!existing.isEmpty() && !player.getInventory().add(existing)) {
                player.drop(existing, false);
            }
            player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.ARMOR_EQUIP_IRON, SoundSource.PLAYERS, 1.0F, 1.0F);
        }
        event.setCancellationResult(InteractionResult.sidedSuccess(player.level().isClientSide));
        event.setCanceled(true);
    }

    private static int resolveGearSlot(Player player, ItemStack stack) {
        if (stack.is(GCItems.OXYGEN_MASK.get())) {
            return GCPlayerGear.SLOT_MASK;
        }
        if (stack.is(GCItems.OXYGEN_GEAR.get())) {
            return GCPlayerGear.SLOT_GEAR;
        }
        if (stack.getItem() instanceof OxygenTankItem || stack.getItem() instanceof InfiniteOxygenCanisterItem) {
            ItemStackHandler inv = player.getData(GCAttachments.PLAYER_GEAR.get()).getInventory();
            return inv.getStackInSlot(GCPlayerGear.SLOT_TANK_1).isEmpty()
                    ? GCPlayerGear.SLOT_TANK_1
                    : GCPlayerGear.SLOT_TANK_2;
        }
        if (stack.getItem() instanceof ParachuteItem) {
            return GCPlayerGear.SLOT_PARACHUTE;
        }
        if (stack.is(GCItems.FREQUENCY_MODULE.get())) {
            return GCPlayerGear.SLOT_FREQUENCY_MODULE;
        }
        String path = BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath();
        if (path.startsWith("thermal_helmet")) {
            return 6;
        }
        if (path.startsWith("thermal_chestplate")) {
            return 7;
        }
        if (path.startsWith("thermal_leggings")) {
            return 8;
        }
        if (path.startsWith("thermal_boots")) {
            return 9;
        }
        return -1;
    }

    private static void sendChecklist(Player player) {
        GCPlayerGear gear = player.getData(GCAttachments.PLAYER_GEAR.get());
        ItemStackHandler inv = gear.getInventory();
        boolean mask = !inv.getStackInSlot(GCPlayerGear.SLOT_MASK).isEmpty();
        boolean oxygenGear = !inv.getStackInSlot(GCPlayerGear.SLOT_GEAR).isEmpty();
        boolean tank1 = !inv.getStackInSlot(GCPlayerGear.SLOT_TANK_1).isEmpty();
        boolean tank2 = !inv.getStackInSlot(GCPlayerGear.SLOT_TANK_2).isEmpty();
        boolean parachute = gear.hasParachute();
        boolean freq = !inv.getStackInSlot(GCPlayerGear.SLOT_FREQUENCY_MODULE).isEmpty();

        player.displayClientMessage(Component.literal("§6=== Pre-Launch Checklist ==="), false);
        player.displayClientMessage(Component.literal("Mask: " + status(mask) + " | Gear: " + status(oxygenGear)), false);
        player.displayClientMessage(Component.literal("Tank 1: " + status(tank1) + " | Tank 2: " + status(tank2)), false);
        player.displayClientMessage(Component.literal("Parachute: " + status(parachute) + " | Freq. Module: " + status(freq)), false);
        if (player.getVehicle() instanceof IFuelableVehicle rocket) {
            player.displayClientMessage(Component.literal("Rocket Fuel: §b" + rocket.getFuelStored()
                    + " / " + rocket.getMaxFuelCapacity() + " mB"), false);
        }
    }

    private static String status(boolean ok) {
        return ok ? "§aOK" : "§cMISSING";
    }
}
