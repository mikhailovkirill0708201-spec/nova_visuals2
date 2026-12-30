package dev.novavisuals.mixin;

import dev.novavisuals.ModuleManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Arm;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class SwingMixin {
    // Заменяет ванильный взмах мечом на широкий удар в стиле 1.7
    @Inject(method = "swingArm", at = @At("HEAD"), cancellable = true)
    private void nova$swing(float progress, MatrixStack matrices, int armX, Arm arm, CallbackInfo ci) {
        var player = MinecraftClient.getInstance().player;
        if (player == null || !ModuleManager.enabled("SwingAnimation")
                || arm != player.getMainArm() || !player.getMainHandStack().isIn(ItemTags.SWORDS)) return;
        int side = arm == Arm.RIGHT ? 1 : -1;
        float wide = MathHelper.sin(MathHelper.sqrt(progress) * MathHelper.PI);
        float late = MathHelper.sin(progress * progress * MathHelper.PI);
        matrices.translate(side * -0.25f * wide, 0.18f * wide, -0.12f * wide);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(side * (45f - late * 35f)));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(side * wide * -55f));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(wide * -115f));
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(side * -45f));
        ci.cancel();
    }
}
