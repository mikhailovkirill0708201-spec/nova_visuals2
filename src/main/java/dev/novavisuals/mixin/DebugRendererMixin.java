package dev.novavisuals.mixin;

import dev.novavisuals.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.debug.DebugRenderer;

@Mixin(DebugRenderer.class)
public class DebugRendererMixin {
    @Inject(method = "render", at = @At("HEAD"), require = 0)
    private void nova$renderHead(CallbackInfo ci) {
        ModuleManager.drawVisuals(MinecraftClient.getInstance().getRenderTickCounter().getTickProgress(false));
    }
}
