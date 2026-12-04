/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.gui;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.inventory.ElectricCompressorMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class ElectricCompressorScreen extends AbstractMachineScreen<ElectricCompressorMenu> {
    private static final ResourceLocation TEXTURE = Constants.rl("textures/gui/electric_ingot_compressor.png");

    public ElectricCompressorScreen(ElectricCompressorMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title, TEXTURE);
        this.imageWidth = 176;
        this.imageHeight = 199;
        this.inventoryLabelY = 105;
    }

    @Override
    protected void renderMachineOverlays(GuiGraphics graphics, int left, int top) {
        drawEnergyBar(graphics, left + 18, top + 96, 54, 7, 176, 30);
        if (menu.getEnergy() > 0) {
            graphics.blit(TEXTURE, left + 4, top + 95, 176, 37, 11, 10);
        }
        if (menu.getMaxProcess() > 0 && menu.getProcess() > 0) {
            int width = Math.min(54, menu.getProcess() * 54 / menu.getMaxProcess());
            graphics.blit(TEXTURE, left + 77, top + 38, 176, 13, width, 17);
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderEnergyTooltip(graphics, mouseX, mouseY, 18, 96, 54, 7);
    }
}
