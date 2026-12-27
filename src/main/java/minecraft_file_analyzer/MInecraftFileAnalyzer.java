package minecraft_file_analyzer;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class MInecraftFileAnalyzer implements ModInitializer {
    public static final String MOD_ID = "minecraft-file-analyzer";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Minecraft File Analyzer started!");

        Path gameDir = FabricLoader.getInstance().getGameDir();
        Path latestLog = gameDir.resolve("logs").resolve("latest.log");
        Path crashDir = gameDir.resolve("crash-reports");

        LOGGER.info("Checking Minecraft files...");

        LOGGER.info("Latest log exists: {}", Files.exists(latestLog));

        int crashCount = 0;

        if (Files.isDirectory(crashDir)) {
            try (Stream<Path> files = Files.list(crashDir)) {
                crashCount = (int) files
                    .filter(Files::isRegularFile)
                    .filter(path -> path.getFileName().toString().endsWith(".txt"))
                    .count();
            } catch (Exception e) {
                LOGGER.warn("Could not check crash reports folder.", e);
            }
        }

        LOGGER.info("Crash reports found: {}", crashCount);
        LOGGER.info("Local file check complete!");
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
