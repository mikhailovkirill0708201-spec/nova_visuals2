package dev.novavisuals.mixin;

import dev.novavisuals.ModuleManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
import net.minecraft.client.render.fog.FogRenderer;
import org.joml.Vector4f;

@Mixin(FogRenderer.class)
public class FogMixin {
    @Inject(method = "getFogColor", at = @At("RETURN"), require = 0)
    private void nova$fog(CallbackInfoReturnable<Vector4f> cir) {
        if (!ModuleManager.enabled("CustomFog")) return;
        Vector4f c = cir.getReturnValue();
        c.set(c.x * 0.35f + 0.45f, c.y * 0.35f + 0.25f, c.z * 0.35f + 0.55f, c.w);
    }
}
