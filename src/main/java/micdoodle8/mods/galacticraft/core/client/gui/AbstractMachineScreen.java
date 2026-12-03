/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.gui;

import micdoodle8.mods.galacticraft.core.inventory.AbstractMachineMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public abstract class AbstractMachineScreen<M extends AbstractMachineMenu<?>> extends AbstractContainerScreen<M> {
    private final ResourceLocation texture;

    protected AbstractMachineScreen(M menu, Inventory playerInventory, Component title, ResourceLocation texture) {
        super(menu, playerInventory, title);
        this.texture = texture;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = this.leftPos;
        int y = this.topPos;
        graphics.blit(texture, x, y, 0, 0, this.imageWidth, this.imageHeight);
        renderMachineOverlays(graphics, x, y);
    }

    protected void renderMachineOverlays(GuiGraphics graphics, int left, int top) {
    }

    protected void drawEnergyBar(GuiGraphics graphics, int x, int y, int width, int height, int u, int v) {
        int max = menu.getMaxEnergy();
        int energy = menu.getEnergy();
        if (max > 0 && energy > 0) {
            int filled = (int) ((long) energy * width / max);
            graphics.blit(texture, x, y, u, v, filled, height);
        }
    }

    protected void renderEnergyTooltip(GuiGraphics graphics, int mouseX, int mouseY, int barX, int barY, int width, int height) {
        if (isHovering(barX, barY, width, height, mouseX, mouseY)) {
            graphics.renderTooltip(
                    this.font,
                    Component.literal(menu.getEnergy() + " / " + menu.getMaxEnergy() + " gJ"),
                    mouseX,
                    mouseY);
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        this.renderTooltip(graphics, mouseX, mouseY);
    }
}
