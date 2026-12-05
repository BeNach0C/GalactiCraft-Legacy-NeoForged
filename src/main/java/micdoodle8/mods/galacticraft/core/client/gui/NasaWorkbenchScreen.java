/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.gui;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.GCItems;
import micdoodle8.mods.galacticraft.core.inventory.NasaWorkbenchMenu;
import micdoodle8.mods.galacticraft.planets.mars.MarsItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Item;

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

    private boolean isPageUnlocked(int idx) {
        if (idx == 0) {
            return true;
        }
        var player = Minecraft.getInstance().player;
        if (player == null || player.isCreative()) {
            return true;
        }
        Item req = switch (idx) {
            case 1 -> GCItems.SCHEMATIC_BUGGY.get();
            case 2 -> GCItems.SCHEMATIC_ROCKET_T2.get();
            case 3 -> MarsItems.SCHEMATIC_CARGO_ROCKET.get();
            case 4 -> MarsItems.SCHEMATIC_ROCKET_T3.get();
            case 5 -> MarsItems.SCHEMATIC_ASTRO_MINER.get();
            default -> null;
        };
        return req != null && player.getInventory().contains(req.getDefaultInstance());
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(this.font, this.playerInventoryTitle, this.inventoryLabelX, this.inventoryLabelY, 0x404040, false);
        boolean unlocked = isPageUnlocked(pageIndex);
        String pageTitle = SCHEMATIC_PAGES[pageIndex] + (unlocked ? "" : " (Locked)");
        int w = this.font.width(pageTitle);
        graphics.drawString(this.font, pageTitle, (this.imageWidth - w) / 2, 8, unlocked ? 0x404040 : 0xAA0000, false);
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
