package dev.novavisuals;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import java.util.*;

public final class ModuleManager {
    public static final List<Module> MODULES = new ArrayList<>();
    private static boolean menuDown;
    static int menuKey = 74; // J

    static void tick(MinecraftClient mc) {
        if (mc.player == null || mc.world == null) return;
        boolean j = InputUtil.isKeyPressed(mc.getWindow(), menuKey);
        if (j && !menuDown && mc.currentScreen == null) mc.setScreen(new ClickGui());
        menuDown = j;
        for (Module m : MODULES) {
            boolean down = m.key != -1 && InputUtil.isKeyPressed(mc.getWindow(), m.key);
            if (down && !m.wasDown && mc.currentScreen == null) m.setEnabled(!m.isEnabled());
            m.wasDown = down;
            if (m.isEnabled()) m.onTick();
        }
    }

    public static boolean enabled(String name) {
        return MODULES.stream().anyMatch(m -> m.isEnabled() && m.name.equals(name));
    }

    public static void drawVisuals(float delta) {
        if (MinecraftClient.getInstance().player == null) return;
        for (Module m : MODULES) if (m instanceof Visuals.Visual v && v.isEnabled()) v.draw(delta);
    }
}
