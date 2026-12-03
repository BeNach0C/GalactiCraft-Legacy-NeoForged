/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.gui;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.inventory.OxygenSealerMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class OxygenSealerScreen extends AbstractMachineScreen<OxygenSealerMenu> {
    private static final ResourceLocation TEXTURE = Constants.rl("textures/gui/oxygen_sealer.png");

    public OxygenSealerScreen(OxygenSealerMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title, TEXTURE);
        this.imageWidth = 176;
        this.imageHeight = 200;
        this.inventoryLabelY = 106;
    }

    @Override
    protected void renderMachineOverlays(GuiGraphics graphics, int left, int top) {
        int oxygenFilled = Math.min(54, (int) ((long) menu.getOxygenStored() * 54 / menu.getMaxOxygen()));
        if (oxygenFilled > 0) {
            graphics.blit(TEXTURE, left + 113, top + 24, 197, 7, oxygenFilled, 7);
            graphics.blit(TEXTURE, left + 100, top + 23, 187, 0, 10, 10);
        }
        drawEnergyBar(graphics, left + 113, top + 37, 54, 7, 197, 0);
        if (menu.getEnergy() > 0) {
            graphics.blit(TEXTURE, left + 99, top + 36, 176, 0, 11, 10);
        }
        graphics.blit(TEXTURE, left + 148, top + 60, 176, 14, 10, 27);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        super.renderLabels(graphics, mouseX, mouseY);
        String status = menu.isSealed() ? "Sealed (" + menu.getSealedVolume() + " blks)" : "Unsealed";
        int color = menu.isSealed() ? 0x208020 : 0xAA2020;
        graphics.drawString(this.font, status, 10, 62, color, false);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderEnergyTooltip(graphics, mouseX, mouseY, 113, 37, 54, 7);
        if (isHovering(113, 24, 54, 7, mouseX, mouseY)) {
            graphics.renderTooltip(this.font,
                    Component.literal("Oxygen: " + menu.getOxygenStored() + " / " + menu.getMaxOxygen()), mouseX, mouseY);
        }
    }
}
