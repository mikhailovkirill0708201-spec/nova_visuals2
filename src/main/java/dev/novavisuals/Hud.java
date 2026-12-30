package dev.novavisuals;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import java.util.*;

public final class Hud {
    public static int rainbow(float shift) {
        float hue = ((System.currentTimeMillis() % 4000) / 4000f + shift) % 1f;
        return 0xFF000000 | MathHelper.hsvToRgb(hue, 0.55f, 1f);
    }

    private static LivingEntity target;
    private static long seen, popTime;
    private static float slide;
    private record Hit(Vec3d pos, float amount, long time) {}
    private static final List<Hit> HITS = new ArrayList<>();
    private static final Map<UUID, Integer> POPS = new HashMap<>();

    static void target(DrawContext ctx) {
        var mc = MinecraftClient.getInstance();
        long now = System.currentTimeMillis();
        if (mc.targetedEntity instanceof LivingEntity l) { target = l; seen = now; }
        boolean show = target != null && target.isAlive() && now - seen < 1500;
        slide += ((show ? 1f : 0f) - slide) * 0.15f;
        if (target == null || slide < 0.05f) return;
        int x = ctx.getScaledWindowWidth() / 2 + 14 + (int) ((1 - slide) * 60);
        int y = ctx.getScaledWindowHeight() / 2 + 10;
        ctx.fill(x, y, x + 130, y + 44, (int) (slide * 190) << 24 | 0x11131F);
        ctx.fill(x, y, x + 2, y + 44, rainbow(0));
        ctx.drawTextWithShadow(mc.textRenderer, target.getName(), x + 7, y + 5, 0xFFFFFFFF);
        float part = MathHelper.clamp(target.getHealth() / target.getMaxHealth(), 0, 1);
        ctx.fill(x + 7, y + 17, x + 123, y + 22, 0xFF333850);
        ctx.fill(x + 7, y + 17, x + 7 + (int) (116 * part), y + 22, 0xFF000000 | MathHelper.hsvToRgb(part * 0.33f, 0.8f, 1f));
        String info = String.format("%.1f ❤  броня %d  %.1f м", target.getHealth(), target.getArmor(), mc.player.distanceTo(target));
        ctx.drawTextWithShadow(mc.textRenderer, info, x + 7, y + 29, 0xFFAAB0C8);
    }

    static void damage(Vec3d pos, float amount) {
        HITS.add(new Hit(pos.add(Math.random() * 0.6 - 0.3, 0.2, Math.random() * 0.6 - 0.3), amount, System.currentTimeMillis()));
    }

    static void numbers(DrawContext ctx) {
        var mc = MinecraftClient.getInstance();
        long now = System.currentTimeMillis();
        HITS.removeIf(h -> now - h.time() > 900);
        var camera = mc.gameRenderer.getCamera();
        Vec3d look = Vec3d.fromPolar(camera.getPitch(), camera.getYaw());
        for (Hit h : HITS) {
            Vec3d world = h.pos().add(0, (now - h.time()) / 1200.0, 0);
            if (world.subtract(camera.getCameraPos()).dotProduct(look) <= 0) continue;
            Vec3d p = mc.gameRenderer.project(world);
            int x = (int) ((p.x + 1) / 2 * ctx.getScaledWindowWidth());
            int y = (int) ((1 - p.y) / 2 * ctx.getScaledWindowHeight());
            ctx.drawCenteredTextWithShadow(mc.textRenderer, String.format("-%.1f ❤", h.amount()), x, y, 0xFFFF5566);
        }
    }

    public static void totemPop(LivingEntity who) {
        var mc = MinecraftClient.getInstance();
        int count = POPS.merge(who.getUuid(), 1, Integer::sum);
        if (who == mc.player) popTime = System.currentTimeMillis();
        mc.inGameHud.getChatHud().addMessage(Text.literal("§6[Nova] §f" + who.getName().getString() + ": тотемов сработало " + count));
    }

    static void totem(DrawContext ctx) {
        float age = (System.currentTimeMillis() - popTime) / 1200f;
        if (age >= 1) return;
        var m = ctx.getMatrices();
        m.pushMatrix();
        m.translate(ctx.getScaledWindowWidth() / 2f, ctx.getScaledWindowHeight() * 0.7f - age * 25);
        float scale = 2.5f * (1 - age * age);
        m.scale(scale, scale);
        ctx.drawItem(new ItemStack(Items.TOTEM_OF_UNDYING), -8, -8);
        m.popMatrix();
    }
}
