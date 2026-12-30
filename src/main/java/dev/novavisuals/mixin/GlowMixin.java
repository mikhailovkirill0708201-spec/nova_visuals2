package dev.novavisuals.mixin;

import dev.novavisuals.ModuleManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;

@Mixin(ItemStack.class)
public class GlowMixin {
    @Inject(method = "hasGlint", at = @At("HEAD"), cancellable = true)
    private void nova$glow(CallbackInfoReturnable<Boolean> cir) {
        if (((ItemStack) (Object) this).isIn(ItemTags.SWORDS) && ModuleManager.enabled("GlowSword")) cir.setReturnValue(true);
    }
}
