/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.gui;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.inventory.FuelLoaderMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class FuelLoaderScreen extends AbstractMachineScreen<FuelLoaderMenu> {
    private static final ResourceLocation TEXTURE = Constants.rl("textures/gui/fuel_loader.png");
    private static final int TANK_CAPACITY = 12_000;

    public FuelLoaderScreen(FuelLoaderMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title, TEXTURE);
        this.imageWidth = 176;
        this.imageHeight = 180;
        this.inventoryLabelY = 75;
    }

    @Override
    protected void renderMachineOverlays(GuiGraphics graphics, int left, int top) {
        int fuelScaled = Math.min(38, menu.getFuelAmount() * 38 / TANK_CAPACITY);
        if (fuelScaled > 0) {
            graphics.blit(TEXTURE, left + 7, top + 17 + 54 - fuelScaled, 176, 38 - fuelScaled, 16, fuelScaled);
        }
        if (menu.getEnergy() > 0) {
            graphics.blit(TEXTURE, left + 99, top + 65, 192, 7, 11, 10);
        }
        drawEnergyBar(graphics, left + 113, top + 66, 54, 7, 192, 0);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderEnergyTooltip(graphics, mouseX, mouseY, 113, 66, 54, 7);
        if (isHovering(7, 33, 16, 38, mouseX, mouseY)) {
            graphics.renderTooltip(this.font, Component.literal("Fuel: " + menu.getFuelAmount() + " / " + TANK_CAPACITY + " mB"), mouseX, mouseY);
        }
    }
}
