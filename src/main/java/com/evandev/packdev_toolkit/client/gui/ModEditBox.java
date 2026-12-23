package com.evandev.packdev_toolkit.client.gui;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

//? if >=26.1 {
/*import net.minecraft.client.input.MouseButtonEvent;
*///?}

public class ModEditBox extends EditBox {
    private static final int TEXT_INSET_X = 4;

    public ModEditBox(Font font, int x, int y, int width, int height, Component message) {
        super(font, x, y, width, height, message);
        this.setBordered(false);
    }

    @Override
    public int getInnerWidth() {
        return this.width - TEXT_INSET_X * 2;
    }

    private boolean clearOnRightClick(double mouseX, double mouseY, int button) {
        if (button != InputConstants.MOUSE_BUTTON_RIGHT || !this.isVisible() || !this.isMouseOver(mouseX, mouseY)) {
            return false;
        }
        this.setValue("");
        this.setFocused(true);
        return true;
    }

    private void drawBackground(GuiGraphics guiGraphics) {
        GuiUtil.blitSprite(guiGraphics, this.isFocused() ? GuiUtil.TEXT_FIELD_HIGHLIGHTED : GuiUtil.TEXT_FIELD,
                this.getX(), this.getY(), this.getWidth(), this.getHeight());
    }

    //? if <26.1 {
    @Override
    public void onClick(double mouseX, double mouseY) {
        super.onClick(mouseX - TEXT_INSET_X, mouseY);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        return clearOnRightClick(mouseX, mouseY, button) || super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public void renderWidget(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        if (!this.isVisible()) return;
        drawBackground(guiGraphics);
        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate(TEXT_INSET_X, (this.height - 8) / 2f, 0);
        super.renderWidget(guiGraphics, mouseX, mouseY, partialTicks);
        guiGraphics.pose().popPose();
    }
    //?} else {
    /*private static MouseButtonEvent insetEvent(MouseButtonEvent event) {
        return new MouseButtonEvent(event.x() - TEXT_INSET_X, event.y(), event.buttonInfo());
    }

    @Override
    public void onClick(MouseButtonEvent event, boolean doubleClick) {
        super.onClick(insetEvent(event), doubleClick);
    }

    @Override
    protected void onDrag(MouseButtonEvent event, double dragX, double dragY) {
        super.onDrag(insetEvent(event), dragX, dragY);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        return clearOnRightClick(event.x(), event.y(), event.button()) || super.mouseClicked(event, doubleClick);
    }

    @Override
    //? if <26.4 {
    public void extractWidgetRenderState(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
    //?} else {
    /^public void extractWidgetRenderState(@NotNull GuiGraphics guiGraphics) {
    ^///?}
        if (!this.isVisible()) return;
        drawBackground(guiGraphics);
        guiGraphics.pose().pushMatrix();
        guiGraphics.pose().translate(TEXT_INSET_X, (this.height - 8) / 2f);
        //? if <26.4 {
        super.extractWidgetRenderState(guiGraphics, mouseX, mouseY, partialTicks);
        //?} else {
        /^super.extractWidgetRenderState(guiGraphics);
        ^///?}
        guiGraphics.pose().popMatrix();
    }
    *///?}
}
