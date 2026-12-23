package com.evandev.packdev_toolkit.neoforge;

//? if neoforge {
import com.evandev.packdev_toolkit.CommonClass;
import com.evandev.packdev_toolkit.Constants;
import com.evandev.packdev_toolkit.command.ExportCommand;
import com.evandev.packdev_toolkit.command.QueryCommand;
import com.evandev.packdev_toolkit.command.TagAddCommand;
import com.evandev.packdev_toolkit.platform.Services;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@Mod(Constants.MOD_ID)
public class PackdevToolkitNeoForge {
    public PackdevToolkitNeoForge(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        NeoForge.EVENT_BUS.addListener(this::registerCommands);

        if (Services.PLATFORM.isPhysicalClient()) {
            PackdevToolkitNeoForgeClient.init(modEventBus, modContainer);
        }
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        CommonClass.init();
    }

    private void registerCommands(final RegisterCommandsEvent event) {
        QueryCommand.register(event.getDispatcher(), event.getBuildContext());
        ExportCommand.register(event.getDispatcher(), event.getBuildContext());
        TagAddCommand.register(event.getDispatcher(), event.getBuildContext());
    }
}
//?}
