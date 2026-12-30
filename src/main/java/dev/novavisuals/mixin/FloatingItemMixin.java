package dev.novavisuals.mixin;

import dev.novavisuals.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
import net.minecraft.client.render.GameRenderer;

@Mixin(GameRenderer.class)
public class FloatingItemMixin {
    @Inject(method = "showFloatingItem", at = @At("HEAD"), require = 0, cancellable = true)
    private void nova$showFloatingItemHead(CallbackInfo ci) {
        if (ModuleManager.enabled("TotemPops")) ci.cancel();
    }

    @Inject(method = "tiltViewWhenHurt", at = @At("HEAD"), require = 0, cancellable = true)
    private void nova$noHurtCam(CallbackInfo ci) {
        if (ModuleManager.enabled("NoHurtCam")) ci.cancel();
    }
}
