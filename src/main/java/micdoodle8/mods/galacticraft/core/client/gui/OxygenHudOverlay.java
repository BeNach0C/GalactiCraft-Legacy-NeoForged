/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.gui;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.client.ClientOxygenHudState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

/**
 * Renders Legacy-style dual oxygen tank meters and breathable/warning status in vacuum or when gear is worn.
 */
public final class OxygenHudOverlay {
    private static final ResourceLocation HUD_TEXTURE = Constants.rl("textures/gui/gui.png");

    private OxygenHudOverlay() {
    }

    public static void render(GuiGraphics graphics) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.options.hideGui) {
            return;
        }
        boolean show = !ClientOxygenHudState.breathable
                || ClientOxygenHudState.tank1Max > 0
                || ClientOxygenHudState.tank2Max > 0
                || ClientOxygenHudState.hasGear;
        if (!show) {
            return;
        }

        int screenWidth = mc.getWindow().getGuiScaledWidth();
        int x1 = screenWidth - 46;
        int x2 = screenWidth - 26;
        int y = 6;

        // Tank backgrounds (19x42 in Legacy gui.png: u=66, v=47)
        graphics.blit(HUD_TEXTURE, x1, y, 66, 47, 19, 42);
        graphics.blit(HUD_TEXTURE, x2, y, 66, 47, 19, 42);

        drawTankFill(graphics, x1 + 1, y + 1, ClientOxygenHudState.tank1, ClientOxygenHudState.tank1Max);
        drawTankFill(graphics, x2 + 1, y + 1, ClientOxygenHudState.tank2, ClientOxygenHudState.tank2Max);

        String label;
        int color;
        if (!ClientOxygenHudState.breathable) {
            boolean hasO2 = ClientOxygenHudState.hasGear && (ClientOxygenHudState.tank1 > 0 || ClientOxygenHudState.tank2 > 0);
            label = hasO2 ? "Oxygen OK" : "NO OXYGEN!";
            color = hasO2 ? 0xFF55FFFF : 0xFFFF4444;
        } else {
            label = "Breathable";
            color = 0xFF55FF55;
        }
        int textWidth = mc.font.width(label);
        graphics.drawString(mc.font, label, screenWidth - textWidth - 6, y + 46, color, true);
    }

    private static void drawTankFill(GuiGraphics graphics, int x, int y, int amount, int max) {
        if (max <= 0 || amount <= 0) {
            return;
        }
        int height = Math.min(40, Math.round(40.0F * amount / max));
        if (height > 0) {
            graphics.blit(HUD_TEXTURE, x, y + (40 - height), 85, 47 + (40 - height), 17, height);
        }
    }
}
