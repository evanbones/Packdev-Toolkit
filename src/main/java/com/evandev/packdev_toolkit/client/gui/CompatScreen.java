package com.evandev.packdev_toolkit.client.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

//? if >=26.1 {
/*import net.minecraft.client.input.MouseButtonEvent;
*///?}

public abstract class CompatScreen extends Screen {
    protected CompatScreen(Component title) {
        super(title);
    }

    public void showTooltip(GuiGraphics guiGraphics, Component text, int mouseX, int mouseY) {
        //? if <26.1 {
        this.setTooltipForNextRenderPass(text);
        //?} else {
        /*guiGraphics.setTooltipForNextFrame(this.font, text, mouseX, mouseY);
        *///?}
    }

    //? if >=26.1 && <26.4 {
    /*@Override
    public final void extractRenderState(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        render(guiGraphics, mouseX, mouseY, partialTick);
    }

    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(guiGraphics, mouseX, mouseY, partialTick);
    }

    @Override
    public final void extractBackground(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(guiGraphics, mouseX, mouseY, partialTick);
    }

    public void renderBackground(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.extractBackground(guiGraphics, mouseX, mouseY, partialTick);
    }
    *///?}

    //? if >=26.4 {
    /*@Override
    public final void extractRenderState(GuiGraphics guiGraphics) {
        render(guiGraphics, guiGraphics.mouseX(), guiGraphics.mouseY(), guiGraphics.partialTicks());
    }

    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(guiGraphics);
    }

    @Override
    public final void extractBackground(GuiGraphics guiGraphics) {
        renderBackground(guiGraphics, guiGraphics.mouseX(), guiGraphics.mouseY(), guiGraphics.partialTicks());
    }

    public void renderBackground(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.extractBackground(guiGraphics);
    }
    *///?}

    //? if >=26.1 {
    /*private MouseButtonEvent currentEvent;
    private boolean currentDoubleClick;

    @Override
    public final boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        this.currentEvent = event;
        this.currentDoubleClick = doubleClick;
        return mouseClicked(event.x(), event.y(), event.button());
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        return super.mouseClicked(this.currentEvent, this.currentDoubleClick);
    }

    @Override
    public final boolean mouseReleased(MouseButtonEvent event) {
        this.currentEvent = event;
        return mouseReleased(event.x(), event.y(), event.button());
    }

    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        return super.mouseReleased(this.currentEvent);
    }

    @Override
    public final boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        this.currentEvent = event;
        return mouseDragged(event.x(), event.y(), event.button(), dragX, dragY);
    }

    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        return super.mouseDragged(this.currentEvent, dragX, dragY);
    }
    *///?}
}
