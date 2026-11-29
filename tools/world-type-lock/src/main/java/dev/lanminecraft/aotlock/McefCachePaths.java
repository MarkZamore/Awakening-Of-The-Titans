package dev.lanminecraft.aotlock;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

import net.fabricmc.loader.api.FabricLoader;

import static java.nio.file.LinkOption.NOFOLLOW_LINKS;

/** Mutable MCEF data belongs to this game instance, outside launcher-managed mods. */
public final class McefCachePaths {
    private McefCachePaths() { }

    public static File librariesDirectory() throws IOException {
        return librariesDirectory(FabricLoader.getInstance().getGameDir()).toFile();
    }

    static Path librariesDirectory(Path gameDirectory) throws IOException {
        Path libraries = gameDirectory.resolve("launcher-runtime/mcef/libraries");
        Path checksum = libraries.resolve("windows_amd64.tar.gz.sha256");
        if (!Files.isRegularFile(checksum, NOFOLLOW_LINKS)) return libraries;

        Path realLibraries = libraries.toRealPath();
        if (!realLibraries.startsWith(gameDirectory.toRealPath())) {
            throw new IOException("MCEF library cache points outside the game instance");
        }
        Path platform = realLibraries.resolve("windows_amd64");
        for (Path directory : new Path[] { platform, platform.resolve("locales") }) {
            if (Files.exists(directory, NOFOLLOW_LINKS) && !directory.toRealPath().equals(directory)) {
                throw new IOException("MCEF library directory is redirected: " + directory.getFileName());
            }
        }

        // MCEF saves the checksum before it downloads or extracts the archive.
        // Clear that completion hint so its own downloader can retry safely.
        if (Files.exists(realLibraries.resolve("windows_amd64.tar.gz"), NOFOLLOW_LINKS)
                || !hasCompleteWindowsBundle(platform)) {
            Files.deleteIfExists(realLibraries.resolve(checksum.getFileName()));
            System.getLogger("aot-mcef").log(System.Logger.Level.INFO,
                "Incomplete MCEF cache. The native downloader will retry the Windows bundle.");
        }
        return libraries;
    }

    private static boolean hasCompleteWindowsBundle(Path platform) throws IOException {
        try (var entries = windowsBundleFiles()) {
            while (entries.hasNextLine()) {
                String[] entry = entries.nextLine().split("\t", 2);
                Path file = platform.resolve(entry[0]);
                if (!Files.isRegularFile(file, NOFOLLOW_LINKS) || Files.size(file) != Long.parseLong(entry[1])) {
                    return false;
                }
            }
            return true;
        }
    }

    static Scanner windowsBundleFiles() throws IOException {
        var inventory = McefCachePaths.class.getResourceAsStream("/aot-mcef-windows-amd64-files.tsv");
        if (inventory == null) throw new IOException("The pinned MCEF Windows file inventory is missing");
        return new Scanner(inventory, StandardCharsets.UTF_8);
    }
}
