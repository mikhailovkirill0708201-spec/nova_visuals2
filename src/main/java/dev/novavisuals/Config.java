package dev.novavisuals;

import net.fabricmc.loader.api.FabricLoader;
import java.io.*;
import java.nio.file.*;
import java.util.Properties;

/** config/nova_visuals.properties: бинды, выбранные руды и включённые визуалы. */
public final class Config {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("nova_visuals.properties");
    private static final Properties DATA = new Properties();
    private static boolean restored;

    static void load() {
        if (Files.exists(FILE)) {
            try (Reader in = Files.newBufferedReader(FILE)) {
                DATA.load(in);
            } catch (IOException e) {
                System.err.println("Nova config: " + e.getMessage());
            }
        }
        try {
            ModuleManager.menuKey = Integer.parseInt(DATA.getProperty("menuKey", "74"));
        } catch (NumberFormatException e) {
            ModuleManager.menuKey = 74;
        }
        for (Module m : ModuleManager.MODULES) {
            try {
                m.key = Integer.parseInt(DATA.getProperty("bind." + m.name, "-1"));
            } catch (NumberFormatException e) {
                m.key = -1;
            }
        }
    }

    // Визуалы включаются, когда игрок уже в мире
    static void restore() {
        if (restored || Module.mc.player == null) return;
        restored = true;
        for (Module m : ModuleManager.MODULES) {
            if (!m.cheat && Boolean.parseBoolean(DATA.getProperty("on." + m.name))) m.setEnabled(true);
        }
    }

    static void save() {
        DATA.setProperty("menuKey", String.valueOf(ModuleManager.menuKey));
        for (Module m : ModuleManager.MODULES) {
            DATA.setProperty("bind." + m.name, String.valueOf(m.key));
            if (!m.cheat) DATA.setProperty("on." + m.name, String.valueOf(m.isEnabled()));
        }
    }
}
