package com.evandev.packdev_toolkit.neoforge;

//? if neoforge {
import com.evandev.packdev_toolkit.platform.ModJarInfo;
import com.evandev.packdev_toolkit.platform.PlatformHelper;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.fml.loading.FMLPaths;

//? if >=26.1 {
/*import com.evandev.packdev_toolkit.Constants;

import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.Map;
*///?}

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class NeoForgePlatformHelper implements PlatformHelper {

    @Override
    public String getPlatformName() {
        return "NeoForge";
    }

    @Override
    public boolean isModLoaded(String modId) {
        return ModList.get().isLoaded(modId);
    }

    @Override
    public boolean isDevelopmentEnvironment() {
        //? if <26.1 {
        return !FMLEnvironment.production;
        //?} else {
        /*return !FMLEnvironment.isProduction();
        *///?}
    }

    @Override
    public Path getConfigDirectory() {
        return FMLPaths.CONFIGDIR.get();
    }

    @Override
    public boolean isPhysicalClient() {
        //? if <26.1 {
        return FMLEnvironment.dist.isClient();
        //?} else {
        /*return FMLEnvironment.getDist().isClient();
        *///?}
    }

    @Override
    public List<ModJarInfo> getLoadedMods() {
        List<ModJarInfo> mods = new ArrayList<>();
        for (var mi : ModList.get().getMods()) {
            var fileInfo = mi.getOwningFile();
            List<Path> rootPaths = new ArrayList<>();
            if (fileInfo != null) {
                var file = fileInfo.getFile();
                if (file != null) {
                    //? if <26.1 {
                    rootPaths.add(file.findResource(""));
                    //?} else {
                    /*for (Path contentRoot : file.getContents().getContentRoots()) {
                        addRootPath(rootPaths, contentRoot);
                    }
                    *///?}
                }
            }
            mods.add(new ModJarInfo(
                    mi.getModId(),
                    mi.getDisplayName(),
                    mi.getVersion().toString(),
                    rootPaths
            ));
        }
        mods.sort(Comparator.comparing(m -> m.name().toLowerCase(Locale.ROOT)));
        return mods;
    }

    //? if >=26.1 {
    /*private static final Map<Path, FileSystem> JAR_FILE_SYSTEMS = new HashMap<>();

    private static void addRootPath(List<Path> rootPaths, Path contentRoot) {
        if (Files.isDirectory(contentRoot)) {
            rootPaths.add(contentRoot);
            return;
        }
        try {
            FileSystem fileSystem = JAR_FILE_SYSTEMS.get(contentRoot);
            if (fileSystem == null) {
                fileSystem = FileSystems.newFileSystem(contentRoot);
                JAR_FILE_SYSTEMS.put(contentRoot, fileSystem);
            }
            rootPaths.add(fileSystem.getPath("/"));
        } catch (Exception e) {
            Constants.LOG.error("Failed to open mod file {}", contentRoot, e);
        }
    }
    *///?}
}
//?}
