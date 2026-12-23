package com.evandev.packdev_toolkit.client;

import com.evandev.packdev_toolkit.client.export.DescriptionExportManager;
import com.evandev.packdev_toolkit.client.export.ExportManager;
import com.evandev.packdev_toolkit.client.export.TranslationCopyManager;
import com.evandev.packdev_toolkit.client.keybind.ModKeyBindings;
import com.evandev.packdev_toolkit.mixin.client.KeyMappingAccessor;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;

public class ClientTickHandler {
    private static boolean exportWasDown = false;
    private static boolean copyWasDown = false;
    private static boolean descriptionWasDown = false;

    public static void onClientTick(Minecraft mc) {
        boolean exportDown = isPhysicallyDown(ModKeyBindings.EXPORT);
        if (exportDown && !exportWasDown && !isTypingInField()) {
            ExportManager.handleExportKeyPress(mc, ClientCompat.hasShiftDown());
        }
        exportWasDown = exportDown;

        boolean copyDown = isPhysicallyDown(ModKeyBindings.COPY_TRANSLATION_KEY);
        if (copyDown && !copyWasDown && !isTypingInField()) {
            TranslationCopyManager.handleCopyKeyPress(mc);
        }
        copyWasDown = copyDown;

        boolean descriptionDown = isPhysicallyDown(ModKeyBindings.EXPORT_DESCRIPTION);
        if (descriptionDown && !descriptionWasDown && !isTypingInField()) {
            DescriptionExportManager.handleExportDescription(mc);
        }
        descriptionWasDown = descriptionDown;
    }

    private static boolean isPhysicallyDown(KeyMapping mapping) {
        InputConstants.Key key = ((KeyMappingAccessor) mapping).packdev_toolkit$getKey();
        if (key.getValue() == InputConstants.UNKNOWN.getValue()) return false;
        //? if <26.1 {
        return key.getType() == InputConstants.Type.KEYSYM
                && InputConstants.isKeyDown(Minecraft.getInstance().getWindow().getWindow(), key.getValue());
        //?} else if <26.3 {
        /*return key.getType() == InputConstants.Type.KEYSYM
                && InputConstants.isKeyDown(Minecraft.getInstance().getWindow(), key.getValue());
        *///?} else {
        /*return key.getType() == InputConstants.Type.KEYBOARD
                && InputConstants.isKeyDown(key.getValue());
        *///?}
    }

    private static boolean isTypingInField() {
        Screen screen = ClientCompat.getScreen();
        return screen != null && screen.getFocused() instanceof EditBox editBox && editBox.canConsumeInput();
    }
}
