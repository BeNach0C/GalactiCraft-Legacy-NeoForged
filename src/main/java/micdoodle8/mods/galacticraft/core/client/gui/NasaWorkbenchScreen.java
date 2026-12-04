/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.gui;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.inventory.NasaWorkbenchMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class NasaWorkbenchScreen extends AbstractContainerScreen<NasaWorkbenchMenu> {
    private static final ResourceLocation TEXTURE = Constants.rl("textures/gui/rocketbench.png");
    private static final String[] SCHEMATIC_PAGES = {
            "Tier 1 Rocket",
            "Moon Buggy",
            "Tier 2 Rocket",
            "Cargo Rocket",
            "Tier 3 Rocket",
            "Astro Miner"
    };

    private int pageIndex = 0;

    public NasaWorkbenchScreen(NasaWorkbenchMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 221;
        this.inventoryLabelY = 127;
    }

    @Override
    protected void init() {
        super.init();
        this.addRenderableWidget(Button.builder(Component.literal("<"), btn -> {
            pageIndex = (pageIndex - 1 + SCHEMATIC_PAGES.length) % SCHEMATIC_PAGES.length;
        }).bounds(this.leftPos + 6, this.topPos + 5, 14, 14).build());

        this.addRenderableWidget(Button.builder(Component.literal(">"), btn -> {
            pageIndex = (pageIndex + 1) % SCHEMATIC_PAGES.length;
        }).bounds(this.leftPos + 156, this.topPos + 5, 14, 14).build());
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(this.font, this.playerInventoryTitle, this.inventoryLabelX, this.inventoryLabelY, 0x404040, false);
        String pageTitle = SCHEMATIC_PAGES[pageIndex] + " (" + (pageIndex + 1) + "/" + SCHEMATIC_PAGES.length + ")";
        int w = this.font.width(pageTitle);
        graphics.drawString(this.font, pageTitle, (this.imageWidth - w) / 2, 8, 0x404040, false);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        graphics.blit(TEXTURE, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        this.renderTooltip(graphics, mouseX, mouseY);
    }
}
