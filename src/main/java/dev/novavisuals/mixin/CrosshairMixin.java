package dev.novavisuals.mixin;

import dev.novavisuals.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
import net.minecraft.client.gui.hud.InGameHud;

@Mixin(InGameHud.class)
public class CrosshairMixin {
    @Inject(method = "renderCrosshair", at = @At("HEAD"), require = 0, cancellable = true)
    private void nova$renderCrosshairHead(CallbackInfo ci) {
        if (ModuleManager.enabled("Crosshair")) ci.cancel();
    }
}
