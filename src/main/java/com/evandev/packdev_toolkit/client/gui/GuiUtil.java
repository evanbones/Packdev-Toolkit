package com.evandev.packdev_toolkit.client.gui;

import com.evandev.packdev_toolkit.Constants;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.resources.ResourceLocation;

//? if <26.1 {
import com.mojang.blaze3d.systems.RenderSystem;
//?} else if <26.4 {
/*import net.minecraft.client.renderer.RenderPipelines;
*///?} else {
/*import net.minecraft.client.gui.GuiPipeline;
*///?}

public class GuiUtil {
    public static final ResourceLocation BACKGROUND = ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "textures/gui/background.png");

    public static final ResourceLocation SCROLLBAR_TRACK = ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "widget/scrollbar_track_vanilla");
    public static final ResourceLocation SCROLLBAR_THUMB = ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "widget/scrollbar_thumb_vanilla");
    public static final ResourceLocation HORIZONTAL_SCROLLBAR_TRACK = ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "widget/scrollbar_track_horizontal");
    public static final ResourceLocation HORIZONTAL_SCROLLBAR_THUMB = ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "widget/scrollbar_thumb_horizontal");

    public static final ResourceLocation TEXT_FIELD = ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "widget/text_field");
    public static final ResourceLocation TEXT_FIELD_HIGHLIGHTED = ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "widget/text_field_highlighted");

    public static final int PANEL_PADDING = 7;
    public static final int TEXT_INSET = 3;
    public static final int SCROLLBAR_WIDTH = 8;
    public static final int SCROLLBAR_GAP = 2;
    private static final int SCROLLBAR_SPRITE_WIDTH = 16;
    private static final int SCROLLBAR_SPRITE_INSET = 2;
    public static final int TOP_BAR_HEIGHT = 28;
    public static final int TOP_BAR_COLOR = 0xDD181818;

    public static final int TEXT = 0xFFFFFFFF;
    public static final int SUBTEXT = 0xFFB5B5B5;
    public static final int FOLDER_TEXT = 0xFFE8C35A;
    public static final int ROW_HOVER = 0x22FFFFFF;
    public static final int ROW_SELECTED = 0x44FFFFFF;

    public static final int STATUS_OK = 0xFF55FF55;
    public static final int STATUS_ERROR = 0xFFFF5555;
    public static final int STATUS_PENDING = 0xFFFFCC00;
    public static final int STATUS_NEUTRAL = 0xFFA0A0A0;

    public static void drawNinePatch(GuiGraphics guiGraphics, ResourceLocation texture, int x, int y, int w, int h, int u, int v, int cornerLength, int centerLength) {
        int corcen = cornerLength + centerLength;
        int innerWidth = w - cornerLength * 2;
        int innerHeight = h - cornerLength * 2;
        int coriw = cornerLength + innerWidth;
        int corih = cornerLength + innerHeight;

        blit(guiGraphics, texture, x, y, u, v, cornerLength, cornerLength, cornerLength, cornerLength);
        blit(guiGraphics, texture, x + cornerLength, y, u + cornerLength, v, innerWidth, cornerLength, centerLength, cornerLength);
        blit(guiGraphics, texture, x + coriw, y, u + corcen, v, cornerLength, cornerLength, cornerLength, cornerLength);
        blit(guiGraphics, texture, x, y + cornerLength, u, v + cornerLength, cornerLength, innerHeight, cornerLength, centerLength);
        blit(guiGraphics, texture, x + cornerLength, y + cornerLength, u + cornerLength, v + cornerLength, innerWidth, innerHeight, centerLength, centerLength);
        blit(guiGraphics, texture, x + coriw, y + cornerLength, u + corcen, v + cornerLength, cornerLength, innerHeight, cornerLength, centerLength);
        blit(guiGraphics, texture, x, y + corih, u, v + corcen, cornerLength, cornerLength, cornerLength, cornerLength);
        blit(guiGraphics, texture, x + cornerLength, y + corih, u + cornerLength, v + corcen, innerWidth, cornerLength, centerLength, cornerLength);
        blit(guiGraphics, texture, x + coriw, y + corih, u + corcen, v + corcen, cornerLength, cornerLength, cornerLength, cornerLength);
    }

    private static void blit(GuiGraphics guiGraphics, ResourceLocation texture, int x, int y, int u, int v, int width, int height, int srcWidth, int srcHeight) {
        blit(guiGraphics, texture, x, y, u, v, width, height, srcWidth, srcHeight, 256, 256);
    }

    public static void blit(GuiGraphics guiGraphics, ResourceLocation texture, int x, int y, int u, int v, int width, int height, int srcWidth, int srcHeight, int textureWidth, int textureHeight) {
        //? if <26.1 {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        guiGraphics.blit(texture, x, y, width, height, u, v, srcWidth, srcHeight, textureWidth, textureHeight);
        RenderSystem.disableBlend();
        //?} else if <26.4 {
        /*guiGraphics.blit(RenderPipelines.GUI_TEXTURED, texture, x, y, u, v, width, height, srcWidth, srcHeight, textureWidth, textureHeight);
        *///?} else {
        /*guiGraphics.blit(GuiPipeline.TEXTURED, texture, x, y, u, v, width, height, srcWidth, srcHeight, textureWidth, textureHeight);
        *///?}
    }

    public static void blitIcon(GuiGraphics guiGraphics, ResourceLocation texture, int x, int y, int size) {
        blit(guiGraphics, texture, x, y, 0, 0, size, size, size, size, size, size);
    }

    public static void drawVanillaPanel(GuiGraphics guiGraphics, int x, int y, int width, int height) {
        drawNinePatch(guiGraphics, BACKGROUND, x, y, width, height, 0, 32, 8, 1);
    }

    public static void drawWell(GuiGraphics guiGraphics, int x, int y, int width, int height) {
        blitSprite(guiGraphics, TEXT_FIELD, x, y, width, height);
    }

    public static void drawTopBar(GuiGraphics guiGraphics, int width) {
        guiGraphics.fill(0, 0, width, TOP_BAR_HEIGHT, TOP_BAR_COLOR);
    }

    public static void blitSprite(GuiGraphics guiGraphics, ResourceLocation sprite, int x, int y, int width, int height) {
        //? if <26.1 {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        guiGraphics.blitSprite(sprite, x, y, width, height);
        RenderSystem.disableBlend();
        //?} else if <26.4 {
        /*guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED, sprite, x, y, width, height);
        *///?} else {
        /*guiGraphics.blitSprite(GuiPipeline.TEXTURED, sprite, x, y, width, height);
        *///?}
    }

    public static void drawScrollbar(GuiGraphics guiGraphics, int x, int y, int height, double scrollAmount, int maxScroll) {
        int spriteX = x - SCROLLBAR_SPRITE_INSET;
        blitSprite(guiGraphics, SCROLLBAR_TRACK, spriteX, y, SCROLLBAR_SPRITE_WIDTH, height);
        if (maxScroll <= 0) return;
        int thumbHeight = thumbHeight(height, maxScroll);
        int thumbY = y + (int) ((height - thumbHeight) * (scrollAmount / maxScroll));
        blitSprite(guiGraphics, SCROLLBAR_THUMB, spriteX, thumbY, SCROLLBAR_SPRITE_WIDTH, thumbHeight);
    }

    public static void drawHorizontalScrollbar(GuiGraphics guiGraphics, int x, int y, int width, double scrollAmount, int maxScroll) {
        int spriteY = y - SCROLLBAR_SPRITE_INSET;
        blitSprite(guiGraphics, HORIZONTAL_SCROLLBAR_TRACK, x, spriteY, width, SCROLLBAR_SPRITE_WIDTH);
        if (maxScroll <= 0) return;
        int thumbWidth = thumbHeight(width, maxScroll);
        int thumbX = x + (int) ((width - thumbWidth) * (scrollAmount / maxScroll));
        blitSprite(guiGraphics, HORIZONTAL_SCROLLBAR_THUMB, thumbX, spriteY, thumbWidth, SCROLLBAR_SPRITE_WIDTH);
    }

    public static double scrollAmountFromMouse(double mouseY, int y, int height, int maxScroll) {
        if (maxScroll <= 0) return 0;
        int thumbHeight = thumbHeight(height, maxScroll);
        int travel = height - thumbHeight;
        if (travel <= 0) return 0;
        double fraction = (mouseY - y - thumbHeight / 2.0) / travel;
        return Math.max(0, Math.min(1, fraction)) * maxScroll;
    }

    private static int thumbHeight(int height, int maxScroll) {
        if (maxScroll <= 0) return height;
        float visibleFraction = (float) height / (height + maxScroll);
        return Math.max(16, (int) (height * visibleFraction));
    }

    public static void drawCheckbox(GuiGraphics guiGraphics, int x, int y, int size, boolean checked, boolean partial) {
        guiGraphics.fill(x, y, x + size, y + size, 0xFFA0A0A0);
        guiGraphics.fill(x + 1, y + 1, x + size - 1, y + size - 1, 0xFF1E1E1E);
        if (checked) {
            guiGraphics.fill(x + 2, y + 2, x + size - 2, y + size - 2, 0xFF55C155);
        } else if (partial) {
            guiGraphics.fill(x + 2, y + size / 2 - 1, x + size - 2, y + size / 2 + 1, 0xFFA0A0A0);
        }
    }

    public static void drawCheckerboard(GuiGraphics guiGraphics, int x, int y, int width, int height, int cell) {
        guiGraphics.enableScissor(x, y, x + width, y + height);
        for (int cy = 0; cy < height; cy += cell) {
            for (int cx = 0; cx < width; cx += cell) {
                boolean dark = ((cx / cell) + (cy / cell)) % 2 == 0;
                guiGraphics.fill(x + cx, y + cy, x + cx + cell, y + cy + cell, dark ? 0xFF2B2B2B : 0xFF3A3A3A);
            }
        }
        guiGraphics.disableScissor();
    }

    public static boolean isVisible(AbstractWidget widget) {
        //? if <26.4 {
        return widget.visible;
        //?} else {
        /*return widget.isVisible();
        *///?}
    }

    public static void setVisible(AbstractWidget widget, boolean visible) {
        //? if <26.4 {
        widget.visible = visible;
        //?} else {
        /*widget.setVisible(visible);
        *///?}
    }

    public static String ellipsize(Font font, String text, int maxWidth) {
        if (font.width(text) <= maxWidth) return text;
        return font.plainSubstrByWidth(text, Math.max(0, maxWidth - font.width("..."))) + "...";
    }

    public static String ellipsizeStart(Font font, String text, int maxWidth) {
        if (font.width(text) <= maxWidth) return text;
        return "..." + font.plainSubstrByWidth(text, Math.max(0, maxWidth - font.width("...")), true);
    }
}
