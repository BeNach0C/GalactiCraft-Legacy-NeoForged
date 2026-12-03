/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.command;

import com.mojang.brigadier.CommandDispatcher;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.dimension.GCDimensions;
import micdoodle8.mods.galacticraft.core.dimension.GCTravelHelper;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@EventBusSubscriber(modid = Constants.MOD_ID_CORE)
public final class GCCommands {
    private GCCommands() {
    }

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
        dispatcher.register(Commands.literal("gcplanet")
                .requires(src -> src.hasPermission(2))
                .then(Commands.literal("moon").executes(ctx -> teleport(ctx.getSource(), GCDimensions.MOON, "Moon")))
                .then(Commands.literal("overworld").executes(ctx -> teleport(ctx.getSource(), Level.OVERWORLD, "Overworld"))));
    }

    private static int teleport(CommandSourceStack source, net.minecraft.resources.ResourceKey<Level> target, String name) {
        if (!(source.getEntity() instanceof ServerPlayer player)) {
            source.sendFailure(Component.literal("Must be a player"));
            return 0;
        }
        if (GCTravelHelper.travelPlayer(player, target, false)) {
            source.sendSuccess(() -> Component.literal("Traveled to " + name), true);
            return 1;
        }
        source.sendFailure(Component.literal("Dimension unavailable: " + name));
        return 0;
    }
}
