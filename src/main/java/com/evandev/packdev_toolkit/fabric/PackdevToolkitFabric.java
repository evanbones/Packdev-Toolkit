package com.evandev.packdev_toolkit.fabric;

//? if fabric {
/*import com.evandev.packdev_toolkit.CommonClass;
import com.evandev.packdev_toolkit.command.ExportCommand;
import com.evandev.packdev_toolkit.command.QueryCommand;
import com.evandev.packdev_toolkit.command.TagAddCommand;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;

public class PackdevToolkitFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        CommonClass.init();

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            QueryCommand.register(dispatcher, registryAccess);
            ExportCommand.register(dispatcher, registryAccess);
            TagAddCommand.register(dispatcher, registryAccess);
        });
    }
}
*///?}
