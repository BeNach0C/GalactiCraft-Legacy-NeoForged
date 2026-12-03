/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.gui;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.inventory.OxygenStorageModuleMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class OxygenStorageModuleScreen extends AbstractMachineScreen<OxygenStorageModuleMenu> {
    private static final ResourceLocation TEXTURE = Constants.rl("textures/gui/oxygen_storage_module.png");

    public OxygenStorageModuleScreen(OxygenStorageModuleMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title, TEXTURE);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    protected void renderMachineOverlays(GuiGraphics graphics, int left, int top) {
        int filled = Math.min(75, (int) ((long) menu.getOxygenStored() * 75 / menu.getMaxOxygen()));
        if (filled > 0) {
            graphics.blit(TEXTURE, left + 52, top + 52, 176, 0, filled, 3);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        super.renderLabels(graphics, mouseX, mouseY);
        graphics.drawString(this.font, menu.getOxygenStored() + " / " + menu.getMaxOxygen() + " O2", 52, 32, 0x404040, false);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        if (isHovering(52, 48, 75, 11, mouseX, mouseY)) {
            graphics.renderTooltip(this.font,
                    Component.literal("Oxygen: " + menu.getOxygenStored() + " / " + menu.getMaxOxygen()), mouseX, mouseY);
        }
    }
}
