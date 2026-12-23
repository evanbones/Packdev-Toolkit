package com.evandev.packdev_toolkit.client.keybind;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;

//? if >=26.1 {
/*import com.evandev.packdev_toolkit.Constants;
import net.minecraft.resources.ResourceLocation;
*///?}

public class ModKeyBindings {
    //? if <26.1 {
    public static final String CATEGORY = "key.categories.packdev_toolkit";
    //?} else {
    /*public static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "main"));
    *///?}

    //? if <26.2 {
    private static final int DEFAULT_EXPORT_KEY = InputConstants.KEY_O;
    //?} else {
    /*private static final int DEFAULT_EXPORT_KEY = InputConstants.KEY_I;
    *///?}

    public static final KeyMapping EXPORT = new KeyMapping(
            "key.packdev_toolkit.export",
            DEFAULT_EXPORT_KEY,
            CATEGORY
    );

    public static final KeyMapping COPY_TRANSLATION_KEY = new KeyMapping(
            "key.packdev_toolkit.copy_translation_key",
            InputConstants.KEY_J,
            CATEGORY
    );

    public static final KeyMapping EXPORT_DESCRIPTION = new KeyMapping(
            "key.packdev_toolkit.export_description",
            InputConstants.KEY_Z,
            CATEGORY
    );
}
