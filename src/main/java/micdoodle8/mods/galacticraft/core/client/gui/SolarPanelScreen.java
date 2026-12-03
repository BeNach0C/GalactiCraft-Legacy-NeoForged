/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.gui;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.inventory.SolarPanelMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class SolarPanelScreen extends AbstractMachineScreen<SolarPanelMenu> {
    private static final ResourceLocation TEXTURE = Constants.rl("textures/gui/solar.png");

    public SolarPanelScreen(SolarPanelMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title, TEXTURE);
        this.imageWidth = 176;
        this.imageHeight = 201;
        this.inventoryLabelY = 107;
    }

    @Override
    protected void renderMachineOverlays(GuiGraphics graphics, int left, int top) {
        drawEnergyBar(graphics, left + 97, top + 25, 54, 7, 187, 0);
        if (menu.getEnergy() > 0) {
            graphics.blit(TEXTURE, left + 83, top + 24, 176, 0, 11, 10);
        }
        if (menu.getGeneratedPerTick() > 0) {
            graphics.blit(TEXTURE, left + 48, top + 21, 176, 10, 16, 16);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        super.renderLabels(graphics, mouseX, mouseY);
        graphics.drawString(this.font, "Gen: " + menu.getGeneratedPerTick() + " gJ/t", 60, 46, 0x404040, false);
        graphics.drawString(this.font, menu.getEnergy() + " / " + menu.getMaxEnergy() + " gJ", 60, 58, 0x404040, false);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderEnergyTooltip(graphics, mouseX, mouseY, 97, 25, 54, 7);
    }
}
