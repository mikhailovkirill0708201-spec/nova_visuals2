package dev.novavisuals.mixin;

import dev.novavisuals.ModuleManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.render.entity.ItemEntityRenderer;
import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

@Mixin(ItemEntityRenderer.class)
public class ItemPhysicsMixin {
    private static final String RENDER = "render(Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V";

    @Inject(method = RENDER, at = @At("HEAD"))
    private void nova$flat(CallbackInfo ci, @Local(argsOnly = true) ItemEntityRenderState state, @Local(argsOnly = true) MatrixStack matrices) {
        matrices.push();
        if (!ModuleManager.enabled("ItemPhysics")) return;
        // у каждого предмета свой угол, но без вращения и покачивания
        float angle = state.uniqueOffset > -100 ? state.uniqueOffset : (-MathHelper.HALF_PI - state.uniqueOffset);
        state.age = angle * 20f;
        state.uniqueOffset = -MathHelper.HALF_PI - state.age / 10f;
        if (!state.itemRenderState.isSideLit()) {
            matrices.translate(0f, 0.03f, 0f);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90f));
        }
    }

    @Inject(method = RENDER, at = @At("RETURN"))
    private void nova$restore(CallbackInfo ci, @Local(argsOnly = true) MatrixStack matrices) {
        matrices.pop();
    }
}
