/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.gui;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.inventory.CircuitFabricatorMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class CircuitFabricatorScreen extends AbstractMachineScreen<CircuitFabricatorMenu> {
    private static final ResourceLocation TEXTURE = Constants.rl("textures/gui/circuit_fabricator.png");

    public CircuitFabricatorScreen(CircuitFabricatorMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title, TEXTURE);
        this.imageWidth = 176;
        this.imageHeight = 192;
        this.inventoryLabelY = 98;
    }

    @Override
    protected void renderMachineOverlays(GuiGraphics graphics, int left, int top) {
        graphics.blit(TEXTURE, left + 5, top + 68, 176, 47, 18, 18);
        graphics.blit(TEXTURE, left + 5, top + 89, 194, 47, 9, 8);
        graphics.blit(TEXTURE, left + 17, top + 88, 176, 65, 56, 9);
        drawEnergyBar(graphics, left + 18, top + 89, 54, 7, 176, 0);
        if (menu.getEnergy() > 0) {
            graphics.blit(TEXTURE, left + 4, top + 88, 176, 7, 11, 10);
        }
        if (menu.getMaxProcess() > 0 && menu.getProcess() > 0) {
            int scale = Math.min(51, menu.getProcess() * 51 / menu.getMaxProcess());
            graphics.blit(TEXTURE, left + 88, top + 20, 176, 17, scale, 10);
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderEnergyTooltip(graphics, mouseX, mouseY, 18, 89, 54, 7);
    }
}
