package com.evandev.packdev_toolkit.command;

import com.evandev.packdev_toolkit.client.ClientCompat;
import com.evandev.packdev_toolkit.platform.Services;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.ResourceArgument;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

//? if <26.4 {
import net.minecraft.commands.SharedSuggestionProvider;
//?} else {
/*import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.commands.suggestions.SuggestionProviders;
*///?}

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

class CommandCompat {
    static Predicate<CommandSourceStack> requiresOp() {
        //? if <26.1 {
        return source -> source.hasPermission(Commands.LEVEL_GAMEMASTERS);
        //?} else if <26.4 {
        /*return Commands.hasPermission(Commands.LEVEL_GAMEMASTERS);
        *///?} else {
        /*return Commands.hasPermission(CommandPermissionLevels.LEVEL_GAMEMASTERS);
        *///?}
    }

    static void sendFileMessage(CommandSourceStack source, MutableComponent message, Path file) {
        message.withStyle(ChatFormatting.GREEN);
        ServerPlayer player = source.getPlayer();
        if (player == null || !Services.PLATFORM.isPhysicalClient() || !ClientCompat.isLocalPlayer(player.getUUID())) {
            source.sendSuccess(() -> message, true);
            return;
        }
        message.withStyle(style -> style.withClickEvent(openFile(file)));
        ClientCompat.runOnClient(() -> ClientCompat.sendChatMessage(message));
    }

    private static ClickEvent openFile(Path file) {
        //? if <26.1 {
        return new ClickEvent(ClickEvent.Action.OPEN_FILE, file.toString());
        //?} else {
        /*return new ClickEvent.OpenFile(file.toString());
        *///?}
    }

    static ClickEvent copyToClipboard(String text) {
        //? if <26.1 {
        return new ClickEvent(ClickEvent.Action.COPY_TO_CLIPBOARD, text);
        //?} else {
        /*return new ClickEvent.CopyToClipboard(text);
        *///?}
    }

    static HoverEvent showText(Component text) {
        //? if <26.1 {
        return new HoverEvent(HoverEvent.Action.SHOW_TEXT, text);
        //?} else {
        /*return new HoverEvent.ShowText(text);
        *///?}
    }

    static <T> Optional<Registry<T>> getRegistry(RegistryAccess registries, ResourceKey<? extends Registry<T>> key) {
        //? if <26.1 {
        return registries.registry(key);
        //?} else {
        /*return registries.lookup(key);
        *///?}
    }

    static <T> ArgumentType<?> resource(CommandBuildContext buildContext, ResourceKey<? extends Registry<T>> registry) {
        //? if <26.4 {
        return ResourceArgument.resource(buildContext, registry);
        //?} else {
        /*return ResourceArgument.resource(registry);
        *///?}
    }

    static SuggestionProvider<CommandSourceStack> suggest(IdSupplier ids) {
        //? if <26.4 {
        return (context, builder) -> SharedSuggestionProvider.suggestResource(ids.get(context.getSource().getServer().registryAccess(), context), builder);
        //?} else {
        /*return SuggestionProviders.serverOnly((server, context, builder) -> SuggestionContext.suggestResource(ids.get(server.registryAccess(), context), builder));
        *///?}
    }

    interface IdSupplier {
        List<ResourceLocation> get(RegistryAccess registries, CommandContext<?> context);
    }
}
