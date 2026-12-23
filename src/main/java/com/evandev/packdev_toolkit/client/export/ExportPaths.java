package com.evandev.packdev_toolkit.client.export;

import com.evandev.packdev_toolkit.client.ClientCompat;
import com.evandev.packdev_toolkit.config.ModConfig;

import java.nio.file.Path;
import java.util.Set;
import java.util.TreeSet;

public class ExportPaths {
    public static void openExportedFolders(Set<Path> exportedDirs, Path packRoot) {
        if (exportedDirs.isEmpty() || !ModConfig.get().openFolderOnExport) {
            return;
        }

        if (ModConfig.get().openEachExportedFolder) {
            for (Path dir : new TreeSet<>(exportedDirs)) {
                ClientCompat.openPath(dir);
            }
        } else {
            ClientCompat.openPath(folderToOpen(exportedDirs, packRoot));
        }
    }

    public static Path folderToOpen(Set<Path> exportedDirs, Path packRoot) {
        Path common = null;
        for (Path dir : exportedDirs) {
            Path normalized = dir.toAbsolutePath().normalize();
            if (common == null) {
                common = normalized;
                continue;
            }
            while (common != null && !normalized.startsWith(common)) {
                common = common.getParent();
            }
        }

        Path root = packRoot.toAbsolutePath().normalize();
        return common != null && common.startsWith(root) ? common : root;
    }

    public static Path assetsRoot(Path baseDir) {
        Path configured = Path.of(ModConfig.get().resourcePackExportDirectory);
        Path resolved = configured.isAbsolute() ? configured : baseDir.resolve(configured);
        return resolved.resolve("assets");
    }

    public static Path dataRoot(Path baseDir) {
        Path configured = Path.of(ModConfig.get().dataPackExportDirectory);
        Path resolved = configured.isAbsolute() ? configured : baseDir.resolve(configured);
        return resolved.resolve("data");
    }

    public static Path queriesRoot(Path baseDir) {
        Path configured = Path.of(ModConfig.get().queriesExportDirectory);
        return configured.isAbsolute() ? configured : baseDir.resolve(configured);
    }
}
