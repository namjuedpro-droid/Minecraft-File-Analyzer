package minecraft_file_analyzer.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.stream.Stream;

public class MInecraftFileAnalyzerClient implements ClientModInitializer {

    private record ScanResult(
        long errors,
        long warnings,
        long dependencyClues,
        long compatibilityClues
    ) {}

    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
            dispatcher.register(
                ClientCommandManager.literal("analyzer")
                    .then(ClientCommandManager.literal("scan")
                        .executes(context -> {

                            var source = context.getSource();

                            Path gameDir = FabricLoader.getInstance().getGameDir();
                            Path latestLog = gameDir.resolve("logs").resolve("latest.log");
                            Path crashDir = gameDir.resolve("crash-reports");

                            source.sendFeedback(Component.literal(
                                "=== Minecraft File Analyzer v0.2 ==="
                            ));

                            if (!Files.isRegularFile(latestLog)) {
                                source.sendFeedback(Component.literal(
                                    "ERROR: latest.log was not found!"
                                ));
                                return 1;
                            }

                            try {
                                ScanResult result = analyzeLog(latestLog);

                                long crashCount = 0;

                                if (Files.isDirectory(crashDir)) {
                                    try (Stream<Path> files = Files.list(crashDir)) {
                                        crashCount = files
                                            .filter(Files::isRegularFile)
                                            .filter(path -> path.getFileName()
                                                .toString().endsWith(".txt"))
                                            .count();
                                    }
                                }

                                source.sendFeedback(Component.literal(
                                    "Errors detected: " + result.errors()
                                ));

                                source.sendFeedback(Component.literal(
                                    "Warnings detected: " + result.warnings()
                                ));

                                source.sendFeedback(Component.literal(
                                    "Possible missing dependency clues: "
                                        + result.dependencyClues()
                                ));

                                source.sendFeedback(Component.literal(
                                    "Possible compatibility clues: "
                                        + result.compatibilityClues()
                                ));

                                source.sendFeedback(Component.literal(
                                    "Crash reports found: " + crashCount
                                ));

                                if (result.dependencyClues() > 0) {
                                    source.sendFeedback(Component.literal(
                                        "Possible fix: Check whether required mods are installed."
                                    ));
                                }

                                if (result.compatibilityClues() > 0) {
                                    source.sendFeedback(Component.literal(
                                        "Possible fix: Check Minecraft, Fabric Loader and mod versions."
                                    ));
                                }

                                if (result.errors() > 0 &&
                                    result.dependencyClues() == 0 &&
                                    result.compatibilityClues() == 0) {
                                    source.sendFeedback(Component.literal(
                                        "Suggestion: Review the errors in latest.log to identify their cause."
                                    ));
                                }

                                if (result.errors() == 0 &&
                                    result.dependencyClues() == 0 &&
                                    result.compatibilityClues() == 0) {
                                    source.sendFeedback(Component.literal(
                                        "No matching error or dependency patterns found."
                                    ));
                                }

                                source.sendFeedback(Component.literal(
                                    "Local scan complete!"
                                ));

                            } catch (IOException e) {
                                source.sendFeedback(Component.literal(
                                    "Could not read latest.log."
                                ));
                            }

                            return 1;
                        })
                    )
            )
        );
    }

    private static ScanResult analyzeLog(Path logFile) throws IOException {
        long errors = 0;
        long warnings = 0;
        long dependencyClues = 0;
        long compatibilityClues = 0;

        try (BufferedReader reader = Files.newBufferedReader(logFile)) {
            String line;

            while ((line = reader.readLine()) != null) {
                String text = line.toLowerCase(Locale.ROOT);

                if (text.contains("error")) {
                    errors++;
                }

                if (text.contains("warn")) {
                    warnings++;
                }

                if (containsAny(text,
                    "missing required mod",
                    "could not find required mod",
                    "required mod",
                    "depends on ",
                    "mod resolution failed")) {
                    dependencyClues++;
                }

                if (containsAny(text,
                    "incompatible",
                    "not compatible",
                    "requires minecraft",
                    "requires fabric loader",
                    "requires java",
                    "unsupported version")) {
                    compatibilityClues++;
                }
            }
        }

        return new ScanResult(
            errors,
            warnings,
            dependencyClues,
            compatibilityClues
        );
    }

    private static boolean containsAny(String text, String... patterns) {
        for (String pattern : patterns) {
            if (text.contains(pattern)) {
                return true;
            }
        }
        return false;
    }
}
