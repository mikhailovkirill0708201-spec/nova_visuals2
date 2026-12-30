package dev.novavisuals;

import net.minecraft.client.MinecraftClient;

public abstract class Module {
    public enum Category { VISUALS }

    protected static final MinecraftClient mc = MinecraftClient.getInstance();
    public final String name;
    public final Category category;
    public final boolean cheat;
    public int key = -1;
    boolean wasDown;
    private boolean enabled;

    protected Module(String name, Category category, boolean cheat) {
        this.name = name;
        this.category = category;
        this.cheat = cheat;
    }

    public boolean isEnabled() { return enabled; }

    public void setEnabled(boolean value) {
        if (value == enabled || (value && (mc.player == null))) return;
        enabled = value;
        if (value) onEnable(); else onDisable();
        if (ModuleManager.enabled("Notifications")) Visuals.Notifications.push(name, value);
    }

    public void onEnable() {}
    public void onDisable() {}
    public void onTick() {}
}
