package dev.testmaster7.hitcolor;

import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.Locale;
import java.util.Properties;

public final class Settings {
    public enum Target { PLAYER, ARMOR, BOTH }
    private static final Logger LOG = LoggerFactory.getLogger("Legacy Hit Color");
    public static final Settings INSTANCE = new Settings(FabricLoader.getInstance().getConfigDir()
            .resolve("legacy-hit-color.properties"));

    private final Path file;
    private static final int DEFAULT_OPACITY = 30;
    private final int[] colors = new int[7];
    private final int[] opacities = new int[colors.length];
    public boolean enabled = true;
    public int profile;
    public Target target = Target.BOTH;

    Settings(Path file) {
        this.file = file;
        Arrays.fill(colors, 0xB79CFF);
        Arrays.fill(opacities, DEFAULT_OPACITY);
    }

    public int rgb() { return colors[profile]; }

    public void setRgb(int color) { colors[profile] = color & 0xFFFFFF; }

    public int opacity() { return opacities[profile]; }

    public void setOpacity(int percent) { opacities[profile] = Math.clamp(percent, 0, 100); }

    void load() {
        if (!Files.isRegularFile(file)) return;
        Properties p = new Properties();
        try (Reader input = Files.newBufferedReader(file)) {
            p.load(input);
            enabled = !"false".equalsIgnoreCase(p.getProperty("enabled"));
            profile = parseSlot(p.getProperty("profile"));
            try {
                target = Target.valueOf(p.getProperty("target", "BOTH"));
            } catch (IllegalArgumentException ignored) {
                target = Target.BOTH;
            }
            for (int i = 0; i < colors.length; i++) {
                String value = p.getProperty("color." + (i + 1), "");
                if (value.matches("[0-9a-fA-F]{6}")) colors[i] = Integer.parseInt(value, 16);
                String opacity = p.getProperty("opacity." + (i + 1), "");
                if (opacity.matches("[0-9]{1,2}|100")) opacities[i] = Integer.parseInt(opacity);
            }
        } catch (IOException | IllegalArgumentException ex) {
            LOG.warn("Could not read hit color settings", ex);
        }
    }

    private static int parseSlot(String value) {
        return value != null && value.matches("[1-7]") ? value.charAt(0) - '1' : 0;
    }

    public void save() {
        Properties p = new Properties();
        p.setProperty("enabled", Boolean.toString(enabled));
        p.setProperty("profile", Integer.toString(profile + 1));
        p.setProperty("target", target.name());
        for (int i = 0; i < colors.length; i++) {
            p.setProperty("color." + (i + 1), String.format(Locale.ROOT, "%06X", colors[i]));
            p.setProperty("opacity." + (i + 1), Integer.toString(opacities[i]));
        }
        Path temp = null;
        try {
            Files.createDirectories(file.getParent());
            temp = Files.createTempFile(file.getParent(), "hit-color-", ".tmp");
            try (Writer output = Files.newBufferedWriter(temp)) {
                p.store(output, "Legacy Hit Color");
            }
            try {
                Files.move(temp, file, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException ignored) {
                Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException ex) {
            LOG.warn("Could not save hit color settings", ex);
        } finally {
            if (temp != null) {
                try { Files.deleteIfExists(temp); }
                catch (IOException ex) { LOG.debug("Could not remove temporary settings file", ex); }
            }
        }
    }
}
