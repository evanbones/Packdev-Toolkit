package com.evandev.packdev_toolkit.client.gui;

import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.network.chat.Component;

//? if >=26.1 {
/*import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.input.MouseButtonEvent;
*///?}

public abstract class CompatWidget extends AbstractWidget {
    protected CompatWidget(int x, int y, int width, int height, Component message) {
        super(x, y, width, height, message);
    }

    //? if >=26.1 && <26.4 {
    /*@Override
    protected final void extractWidgetRenderState(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        renderWidget(guiGraphics, mouseX, mouseY, partialTick);
    }
    *///?}

    //? if >=26.4 {
    /*@Override
    protected final void extractWidgetRenderState(GuiGraphics guiGraphics) {
        renderWidget(guiGraphics, guiGraphics.mouseX(), guiGraphics.mouseY(), guiGraphics.partialTicks());
    }
    *///?}

    //? if >=26.1 {
    /*protected abstract void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick);

    @Override
    public final boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        return mouseClicked(event.x(), event.y(), event.button());
    }

    public abstract boolean mouseClicked(double mouseX, double mouseY, int button);

    @Override
    public final boolean mouseReleased(MouseButtonEvent event) {
        return mouseReleased(event.x(), event.y(), event.button());
    }

    public abstract boolean mouseReleased(double mouseX, double mouseY, int button);

    @Override
    public final boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        return mouseDragged(event.x(), event.y(), event.button(), dragX, dragY);
    }

    public abstract boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY);
    *///?}
}
