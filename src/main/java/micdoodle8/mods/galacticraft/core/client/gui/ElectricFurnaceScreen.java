/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.gui;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.inventory.ElectricFurnaceMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class ElectricFurnaceScreen extends AbstractMachineScreen<ElectricFurnaceMenu> {
    private static final ResourceLocation TEXTURE_T1 = Constants.rl("textures/gui/electric_furnace.png");
    private static final ResourceLocation TEXTURE_T2 = Constants.rl("textures/gui/electric_arc_furnace.png");

    private final ResourceLocation activeTexture;

    public ElectricFurnaceScreen(ElectricFurnaceMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title, menu.getMachine().isArc() ? TEXTURE_T2 : TEXTURE_T1);
        this.activeTexture = menu.getMachine().isArc() ? TEXTURE_T2 : TEXTURE_T1;
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    protected void renderMachineOverlays(GuiGraphics graphics, int left, int top) {
        drawEnergyBar(graphics, left + 40, top + 53, 54, 7, 176, 15);
        if (menu.getEnergy() > 0) {
            graphics.blit(activeTexture, left + 26, top + 52, 176, 22, 11, 10);
        }
        if (menu.getMaxProcess() > 0 && menu.getProcess() > 0) {
            int progress = Math.min(23, menu.getProcess() * 23 / menu.getMaxProcess());
            graphics.blit(activeTexture, left + 78, top + 24, 176, 0, progress, 15);
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderEnergyTooltip(graphics, mouseX, mouseY, 40, 53, 54, 7);
    }
}
