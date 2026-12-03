/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.gui;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.inventory.RefineryMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class RefineryScreen extends AbstractMachineScreen<RefineryMenu> {
    private static final ResourceLocation TEXTURE = Constants.rl("textures/gui/refinery.png");
    private static final int TANK_CAPACITY = 24_000;

    public RefineryScreen(RefineryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title, TEXTURE);
        this.imageWidth = 176;
        this.imageHeight = 168;
        this.inventoryLabelY = 74;
    }

    @Override
    protected void renderMachineOverlays(GuiGraphics graphics, int left, int top) {
        int oilScaled = Math.min(38, menu.getOilAmount() * 38 / TANK_CAPACITY);
        if (oilScaled > 0) {
            graphics.blit(TEXTURE, left + 7, top + 17 + 49 - oilScaled, 176, 38 - oilScaled, 16, oilScaled);
        }
        int fuelScaled = Math.min(38, menu.getFuelAmount() * 38 / TANK_CAPACITY);
        if (fuelScaled > 0) {
            graphics.blit(TEXTURE, left + 153, top + 17 + 49 - fuelScaled, 192, 38 - fuelScaled, 16, fuelScaled);
        }
        if (menu.getEnergy() > 0) {
            graphics.blit(TEXTURE, left + 49, top + 16, 208, 0, 11, 10);
        }
        drawEnergyBar(graphics, left + 63, top + 17, 54, 7, 176, 38);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderEnergyTooltip(graphics, mouseX, mouseY, 63, 17, 54, 7);
        if (isHovering(7, 28, 16, 38, mouseX, mouseY)) {
            graphics.renderTooltip(this.font, Component.literal("Oil: " + menu.getOilAmount() + " / " + TANK_CAPACITY + " mB"), mouseX, mouseY);
        } else if (isHovering(153, 28, 16, 38, mouseX, mouseY)) {
            graphics.renderTooltip(this.font, Component.literal("Fuel: " + menu.getFuelAmount() + " / " + TANK_CAPACITY + " mB"), mouseX, mouseY);
        }
    }
}
