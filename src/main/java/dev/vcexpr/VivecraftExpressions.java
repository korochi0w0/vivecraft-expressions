package dev.vcexpr;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class VivecraftExpressions implements ClientModInitializer {
    public static final String MOD_ID = "vivecraft_expressions";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    /** Master switch. */
    public static boolean enabled = true;
    /**
     * Also apply EMF models to Vivecraft's "split arms" / "split arms and legs" body styles.
     * Turn off if a resource pack that reshapes arms/legs looks wrong on those styles.
     */
    public static boolean applyToSplitModels = true;
    /** Log every VR model that gets passed to EMF. */
    public static boolean debugLogging = false;

    private static boolean configLoaded = false;

    @Override
    public void onInitializeClient() {
        loadConfig();
        LOGGER.info("[Vivecraft x Just Expressions] loaded (enabled={}, applyToSplitModels={})",
            enabled, applyToSplitModels);
    }

    /** Safe to call more than once; the mixin may run before the entrypoint. */
    public static synchronized void loadConfig() {
        if (configLoaded) return;
        configLoaded = true;

        Path file = FabricLoader.getInstance().getConfigDir().resolve(MOD_ID + ".properties");
        Properties props = new Properties();
        if (Files.exists(file)) {
            try (Reader r = Files.newBufferedReader(file)) {
                props.load(r);
            } catch (IOException e) {
                LOGGER.warn("Could not read {}, using defaults", file, e);
            }
        }
        enabled = Boolean.parseBoolean(props.getProperty("enabled", "true"));
        applyToSplitModels = Boolean.parseBoolean(props.getProperty("applyToSplitModels", "true"));
        debugLogging = Boolean.parseBoolean(props.getProperty("debugLogging", "false"));

        if (!Files.exists(file)) {
            props.setProperty("enabled", String.valueOf(enabled));
            props.setProperty("applyToSplitModels", String.valueOf(applyToSplitModels));
            props.setProperty("debugLogging", String.valueOf(debugLogging));
            try (Writer w = Files.newBufferedWriter(file)) {
                props.store(w, "Vivecraft x Just Expressions. Changes apply after F3+T or a restart.");
            } catch (IOException e) {
                LOGGER.warn("Could not write {}", file, e);
            }
        }
    }
}
