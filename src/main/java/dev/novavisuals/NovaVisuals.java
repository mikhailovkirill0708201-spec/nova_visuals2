package dev.novavisuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Identifier;
import java.util.Collections;

public class NovaVisuals implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Collections.addAll(ModuleManager.MODULES,
            new Visuals.Notifications(), new Visuals.Flag("ItemPhysics"), new Visuals.Flag("GlowSword"), new Visuals.Cape(), new Visuals.Wings(),
            new Visuals.CooldownHud(), new Visuals.Weather("Snowfall", net.minecraft.particle.ParticleTypes.SNOWFLAKE),
            new Visuals.Weather("Sakura", net.minecraft.particle.ParticleTypes.CHERRY_LEAVES),
            new Visuals.Flag("LowFire"), new Visuals.Flag("NoHurtCam"), new Visuals.Flag("SwingAnimation"), new Visuals.Flag("CustomFog"),
            new Visuals.KillEffects(), new Visuals.ArmorHud(), new Visuals.Keystrokes(), new Visuals.BlockOverlay(),
            new Visuals.ArmorAlert(), new Visuals.Zoom(), new Visuals.AutoSprint(), new Visuals.Fullbright(),
            new Visuals.Fireflies(), new Visuals.HitParticles(),
            new Visuals.ChinaHat(), new Visuals.JumpCircles(), new Visuals.Trail(),
            new Visuals.Crosshair(), new Visuals.HitBoxes(), new Visuals.TargetHud(), new Visuals.DamageNumbers(),
            new Visuals.TotemPops(), new Visuals.ViewModel(), new Visuals.Sky("Sunset", 12500), new Visuals.Sky("Night", 18000), new Visuals.Buffs(), new Visuals.Info());
        Config.load();
        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            Config.restore();
            ModuleManager.tick(mc);
        });
        HudElementRegistry.addLast(Identifier.of("nova_visuals", "hud"), (ctx, counter) -> {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null || mc.options.hudHidden) return;
            for (Module m : ModuleManager.MODULES) {
                if (m instanceof Visuals.Visual v && v.isEnabled()) v.hud(ctx);
            }
        });
    }
}
