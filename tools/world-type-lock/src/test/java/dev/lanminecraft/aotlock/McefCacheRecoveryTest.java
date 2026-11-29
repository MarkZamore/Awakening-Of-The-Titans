package dev.lanminecraft.aotlock;

import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;

import static java.nio.file.StandardOpenOption.CREATE_NEW;
import static java.nio.file.StandardOpenOption.SPARSE;
import static java.nio.file.StandardOpenOption.WRITE;

public final class McefCacheRecoveryTest {
    public static void main(String[] args) throws Exception {
        Path game = Files.createTempDirectory(Path.of(args[0]), "mcef-recovery-");
        try {
            Path libraries = McefCachePaths.librariesDirectory(game);
            Path checksum = libraries.resolve("windows_amd64.tar.gz.sha256");
            Path archive = libraries.resolve("windows_amd64.tar.gz");
            Path platform = libraries.resolve("windows_amd64");
            Path browser = libraries.getParent().resolve("browser-cache/profile");
            Files.createDirectories(libraries);
            Files.createDirectories(browser.getParent());
            Files.writeString(browser, "player profile");

            Files.writeString(checksum, "official checksum");
            Files.writeString(archive, "interrupted download");
            McefCachePaths.librariesDirectory(game);
            require(Files.notExists(checksum), "Interrupted download must invalidate its checksum");
            require(Files.readString(archive).equals("interrupted download"), "The native downloader owns the archive");
            Files.delete(archive);

            try (var inventory = McefCachePaths.windowsBundleFiles()) {
                while (inventory.hasNextLine()) {
                    String[] entry = inventory.nextLine().split("\t", 2);
                    Path file = platform.resolve(entry[0]);
                    Files.createDirectories(file.getParent());
                    try (var output = Files.newByteChannel(file, CREATE_NEW, WRITE, SPARSE)) {
                        output.position(Long.parseLong(entry[1]) - 1);
                        output.write(ByteBuffer.wrap(new byte[1]));
                    }
                }
            }
            Files.writeString(checksum, "official checksum");
            McefCachePaths.librariesDirectory(game);
            require(Files.readString(checksum).equals("official checksum"), "Complete cache must retain its checksum");

            Files.writeString(platform.resolve("locales/zh-TW.pak"), "truncated extraction");
            McefCachePaths.librariesDirectory(game);
            require(Files.notExists(checksum), "Truncated extraction must also be retried");
            Files.writeString(checksum, "official checksum");
            Files.delete(platform.resolve("d3dcompiler_47.dll"));
            McefCachePaths.librariesDirectory(game);
            require(Files.notExists(checksum), "Missing native DLL must invalidate the checksum");
            require(Files.readString(browser).equals("player profile"), "Browser profile must stay intact");
            System.out.println("PASS MCEF interrupted download, truncated extraction, missing DLL and warm cache");
        } finally {
            try (var tree = Files.walk(game)) {
                for (Path path : tree.sorted(Comparator.reverseOrder()).toList()) Files.delete(path);
            }
        }
    }

    private static void require(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
