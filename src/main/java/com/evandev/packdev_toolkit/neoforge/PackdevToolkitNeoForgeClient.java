package com.evandev.packdev_toolkit.neoforge;

//? if neoforge {
import com.evandev.packdev_toolkit.client.ClientCompat;
import com.evandev.packdev_toolkit.client.ClientTickHandler;
import com.evandev.packdev_toolkit.client.export.ModSelectionScreen;
import com.evandev.packdev_toolkit.client.keybind.ModKeyBindings;
import com.evandev.packdev_toolkit.config.ModConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.Commands;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;

public class PackdevToolkitNeoForgeClient {

    public static void init(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerExtensionPoint(IConfigScreenFactory.class, (container, parent) -> ModConfig.createScreen(parent));
        modEventBus.addListener(PackdevToolkitNeoForgeClient::registerKeyMappings);
        NeoForge.EVENT_BUS.addListener(PackdevToolkitNeoForgeClient::onClientTick);
        NeoForge.EVENT_BUS.addListener(PackdevToolkitNeoForgeClient::registerClientCommands);
    }

    private static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(ModKeyBindings.EXPORT);
        event.register(ModKeyBindings.COPY_TRANSLATION_KEY);
        event.register(ModKeyBindings.EXPORT_DESCRIPTION);
    }

    private static void onClientTick(ClientTickEvent.Post event) {
        ClientTickHandler.onClientTick(Minecraft.getInstance());
    }

    private static void registerClientCommands(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("packdev")
                .then(Commands.literal("browse")
                        .executes(context -> {
                            ClientCompat.setScreenLater(new ModSelectionScreen());
                            return 1;
                        })
                )
        );
    }
}
//?}
