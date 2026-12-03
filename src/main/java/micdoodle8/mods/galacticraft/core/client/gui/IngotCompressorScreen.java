/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.gui;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.inventory.IngotCompressorMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class IngotCompressorScreen extends AbstractMachineScreen<IngotCompressorMenu> {
    private static final ResourceLocation TEXTURE = Constants.rl("textures/gui/ingot_compressor.png");

    public IngotCompressorScreen(IngotCompressorMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title, TEXTURE);
        this.imageWidth = 176;
        this.imageHeight = 186;
        this.inventoryLabelY = 92;
    }

    @Override
    protected void renderMachineOverlays(GuiGraphics graphics, int left, int top) {
        if (menu.getMaxProcess() > 0 && menu.getProcess() > 0) {
            int width = Math.min(52, menu.getProcess() * 52 / menu.getMaxProcess());
            graphics.blit(TEXTURE, left + 79, top + 28, 176, 13, width, 17);
        }
    }
}
