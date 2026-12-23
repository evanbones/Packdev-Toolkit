package com.evandev.packdev_toolkit.platform;

//? if fabric {
/*import com.evandev.packdev_toolkit.fabric.FabricPlatformHelper;
*///?} else {
import com.evandev.packdev_toolkit.neoforge.NeoForgePlatformHelper;
//?}

public class Services {
    //? if fabric {
    /*public static final PlatformHelper PLATFORM = new FabricPlatformHelper();
    *///?} else {
    public static final PlatformHelper PLATFORM = new NeoForgePlatformHelper();
    //?}
}
