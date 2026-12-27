package minecraft_file_analyzer.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class MInecraftFileAnalyzerClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
            dispatcher.register(
                ClientCommandManager.literal("analyzer")
                    .then(ClientCommandManager.literal("scan")
                        .executes(context -> {

                            Path gameDir = FabricLoader.getInstance().getGameDir();
                            Path latestLog = gameDir.resolve("logs").resolve("latest.log");
                            Path crashDir = gameDir.resolve("crash-reports");

                            boolean logExists = Files.isRegularFile(latestLog);
                            long crashCount = 0;

                            if (Files.isDirectory(crashDir)) {
                                try (Stream<Path> files = Files.list(crashDir)) {
                                    crashCount = files
                                        .filter(Files::isRegularFile)
                                        .filter(path -> path.getFileName()
                                            .toString().endsWith(".txt"))
                                        .count();
                                } catch (Exception e) {
                                    context.getSource().sendFeedback(
                                        Component.literal("Could not check crash reports folder.")
                                    );
                                }
                            }

                            context.getSource().sendFeedback(
                                Component.literal("=== Minecraft File Analyzer ===")
                            );

                            context.getSource().sendFeedback(
                                Component.literal("Latest log found: " + logExists)
                            );

                            context.getSource().sendFeedback(
                                Component.literal("Crash reports found: " + crashCount)
                            );

                            context.getSource().sendFeedback(
                                Component.literal("Local scan complete!")
                            );

                            return 1;
                        })
                    )
            )
        );
    }
}
