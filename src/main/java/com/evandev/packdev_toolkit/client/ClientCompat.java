package com.evandev.packdev_toolkit.client;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

//? if >=26.4 {
/*import net.minecraft.client.renderer.texture.ExternalTextureProvider;
import net.minecraft.client.renderer.texture.TextureResources;

import java.util.HashMap;
import java.util.Map;
*///?} else {
import net.minecraft.client.renderer.texture.DynamicTexture;
//?}

//? if <26.3 {
import net.minecraft.Util;
//?} else {
/*import com.mojang.blaze3d.Blaze3D;
*///?}

import java.nio.file.Path;
import java.util.UUID;

public class ClientCompat {
    //? if >=26.4 {
    /*private static final Map<ResourceLocation, TextureResources> TEXTURES = new HashMap<>();
    *///?}

    public static @Nullable Screen getScreen() {
        //? if <26.2 {
        return Minecraft.getInstance().screen;
        //?} else {
        /*return Minecraft.getInstance().gui.screen();
        *///?}
    }

    public static void setScreen(@Nullable Screen screen) {
        //? if <26.2 {
        Minecraft.getInstance().setScreen(screen);
        //?} else {
        /*Minecraft.getInstance().gui.setScreen(screen);
        *///?}
    }

    public static void setScreenLater(Screen screen) {
        //? if <26.1 {
        Minecraft.getInstance().tell(() -> setScreen(screen));
        //?} else {
        /*Minecraft.getInstance().schedule(() -> setScreen(screen));
        *///?}
    }

    public static boolean hasShiftDown() {
        //? if <26.1 {
        return Screen.hasShiftDown();
        //?} else {
        /*return Minecraft.getInstance().hasShiftDown();
        *///?}
    }

    public static boolean hasControlDown() {
        //? if <26.1 {
        return Screen.hasControlDown();
        //?} else {
        /*return Minecraft.getInstance().hasControlDown();
        *///?}
    }

    public static void sendChatMessage(String message) {
        sendChatMessage(Component.literal(message));
    }

    public static void sendChatMessage(Component message) {
        var player = Minecraft.getInstance().player;
        if (player == null) return;
        //? if <26.1 {
        player.displayClientMessage(message, false);
        //?} else {
        /*player.sendSystemMessage(message);
        *///?}
    }

    public static boolean isLocalPlayer(UUID id) {
        var player = Minecraft.getInstance().player;
        return player != null && player.getUUID().equals(id);
    }

    public static void runOnClient(Runnable task) {
        Minecraft.getInstance().execute(task);
    }

    public static void sendActionBarMessage(String message) {
        var player = Minecraft.getInstance().player;
        if (player == null) return;
        //? if <26.1 {
        player.displayClientMessage(Component.literal(message), true);
        //?} else {
        /*player.sendOverlayMessage(Component.literal(message));
        *///?}
    }

    public static void registerTexture(ResourceLocation id, NativeImage image) {
        var textureManager = Minecraft.getInstance().getTextureManager();
        //? if <26.1 {
        textureManager.register(id, new DynamicTexture(image));
        //?} else if <26.4 {
        /*textureManager.register(id, new DynamicTexture(id::toString, image));
        *///?} else {
        /*try (image) {
            TextureResources texture = TextureResources.from2dImage(id::toString, image);
            textureManager.registerProvider(id, new ExternalTextureProvider(texture));
            TEXTURES.put(id, texture);
        }
        *///?}
    }

    public static void releaseTexture(ResourceLocation id) {
        Minecraft.getInstance().getTextureManager().release(id);
        //? if >=26.4 {
        /*TextureResources texture = TEXTURES.remove(id);
        if (texture != null) {
            texture.close();
        }
        *///?}
    }

    public static void openPath(Path path) {
        //? if <26.3 {
        Util.getPlatform().openUri(path.toUri());
        //?} else {
        /*Blaze3D.openPath(path);
        *///?}
    }
}
