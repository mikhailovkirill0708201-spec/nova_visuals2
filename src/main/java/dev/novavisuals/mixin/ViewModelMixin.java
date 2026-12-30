package dev.novavisuals.mixin;

import dev.novavisuals.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Hand;

@Mixin(HeldItemRenderer.class)
public class ViewModelMixin {
    @Inject(method = "renderFirstPersonItem", at = @At("HEAD"), require = 0)
    private void nova$renderFirstPersonItemHead(CallbackInfo ci, @Local(argsOnly = true) MatrixStack matrices, @Local(argsOnly = true) Hand hand) {
        matrices.push();
        if (ModuleManager.enabled("ViewModel")) matrices.translate(hand == Hand.MAIN_HAND ? 0.18f : -0.18f, -0.14f, -0.25f);
    }
    @Inject(method = "renderFirstPersonItem", at = @At("RETURN"), require = 0)
    private void nova$renderFirstPersonItemReturn(CallbackInfo ci, @Local(argsOnly = true) MatrixStack matrices) {
        matrices.pop();
    }
}
