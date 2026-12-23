package com.evandev.packdev_toolkit.platform;

import java.nio.file.Path;
import java.util.List;

public interface PlatformHelper {

    String getPlatformName();

    boolean isModLoaded(String modId);

    boolean isDevelopmentEnvironment();

    default String getEnvironmentName() {
        return isDevelopmentEnvironment() ? "development" : "production";
    }

    Path getConfigDirectory();

    boolean isPhysicalClient();

    List<ModJarInfo> getLoadedMods();
}
