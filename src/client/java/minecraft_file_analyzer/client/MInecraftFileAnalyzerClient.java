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
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MInecraftFileAnalyzerClient implements ClientModInitializer {

    private record Diagnosis(String problem, String explanation, String fix) {}

    private record ScanResult(
        long errors,
        long warnings,
        long dependencyClues,
        long compatibilityClues,
        List<Diagnosis> diagnoses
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
                                "=== Minecraft File Analyzer v0.3 ==="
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
                                    try (var files = Files.list(crashDir)) {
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
                                    "Dependency clues: " + result.dependencyClues()
                                ));
                                source.sendFeedback(Component.literal(
                                    "Compatibility clues: " + result.compatibilityClues()
                                ));
                                source.sendFeedback(Component.literal(
                                    "Crash reports found: " + crashCount
                                ));

                                if (result.diagnoses().isEmpty()) {
                                    source.sendFeedback(Component.literal(
                                        "No recognized common problems found."
                                    ));
                                } else {
                                    source.sendFeedback(Component.literal(
                                        "=== SMART DIAGNOSIS ==="
                                    ));

                                    for (Diagnosis diagnosis : result.diagnoses()) {
                                        source.sendFeedback(Component.literal(
                                            "Problem: " + diagnosis.problem()
                                        ));
                                        source.sendFeedback(Component.literal(
                                            "Meaning: " + diagnosis.explanation()
                                        ));
                                        source.sendFeedback(Component.literal(
                                            "Suggested fix: " + diagnosis.fix()
                                        ));
                                    }
                                }

                                source.sendFeedback(Component.literal(
                                    "Local scan complete! Log contents were not uploaded."
                                ));

                            } catch (IOException e) {
                                source.sendFeedback(Component.literal(
                                    "Could not read a Minecraft log or crash folder."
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
        long dependencies = 0;
        long compatibility = 0;

        List<Diagnosis> diagnoses = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(logFile)) {
            String line;

            while ((line = reader.readLine()) != null) {
                String text = line.toLowerCase(Locale.ROOT);

                if (text.contains(" error") || text.contains("error:")) {
                    errors++;
                }

                if (text.contains(" warn") || text.contains("warning:")) {
                    warnings++;
                }

                if (containsAny(text,
                    "missing required mod",
                    "could not find required mod",
                    "mod resolution failed",
                    "depends on ")) {
                    dependencies++;
                    addDiagnosis(diagnoses,
                        "Possible missing mod dependency",
                        "A mod may require another mod that is not installed.",
                        "Check the required mod name and install a compatible version.");
                }

                if (containsAny(text,
                    "incompatible",
                    "not compatible",
                    "requires minecraft",
                    "requires fabric loader",
                    "unsupported version")) {
                    compatibility++;
                    addDiagnosis(diagnoses,
                        "Possible version incompatibility",
                        "A mod may not support your Minecraft or Fabric version.",
                        "Check the mod page and use versions that support your Minecraft installation.");
                }

                if (containsAny(text,
                    "outofmemoryerror",
                    "java heap space",
                    "gc overhead limit exceeded")) {
                    addDiagnosis(diagnoses,
                        "Java ran out of memory",
                        "Minecraft may not have enough memory available.",
                        "Close other apps and review the memory allocation in your launcher.");
                }

                if (containsAny(text,
                    "mixin apply failed",
                    "mixin transformation failed",
                    "critical injection failure")) {
                    addDiagnosis(diagnoses,
                        "Mixin application failure",
                        "A mod could not apply an expected change to Minecraft code.",
                        "Check mod compatibility and look for conflicting mods.");
                }

                if (containsAny(text,
                    "noclassdeffounderror",
                    "classnotfoundexception")) {
                    addDiagnosis(diagnoses,
                        "Missing Java class",
                        "A required class may be missing because of a dependency or incorrect mod version.",
                        "Check the named class and verify that required mods are installed.");
                }

                if (containsAny(text,
                    "nosuchmethoderror",
                    "nosuchfielderror")) {
                    addDiagnosis(diagnoses,
                        "Missing method or field",
                        "A mod may be built for a different version of Minecraft or another mod.",
                        "Check mod versions and remove incompatible duplicates.");
                }

                if (text.contains("unsupportedclassversionerror")) {
                    addDiagnosis(diagnoses,
                        "Java version mismatch",
                        "A mod or Minecraft component needs a different Java version.",
                        "Check the Java version required by your Minecraft installation.");
                }
            }
        }

        return new ScanResult(
            errors, warnings, dependencies, compatibility, diagnoses
        );
    }

    private static void addDiagnosis(
        List<Diagnosis> diagnoses,
        String problem,
        String explanation,
        String fix
    ) {
        boolean alreadyAdded = diagnoses.stream()
            .anyMatch(d -> d.problem().equals(problem));

        if (!alreadyAdded) {
            diagnoses.add(new Diagnosis(problem, explanation, fix));
        }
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
