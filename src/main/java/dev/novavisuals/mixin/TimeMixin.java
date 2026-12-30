package dev.novavisuals.mixin;

import dev.novavisuals.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
import net.minecraft.client.world.ClientWorld;

@Mixin(ClientWorld.Properties.class)
public class TimeMixin {
    @Inject(method = "getTimeOfDay", at = @At("HEAD"), require = 0, cancellable = true)
    private void nova$getTimeOfDayHead(CallbackInfoReturnable<Long> cir) {
        for (dev.novavisuals.Module m : ModuleManager.MODULES) {
            if (m instanceof Visuals.Sky sky && sky.isEnabled()) cir.setReturnValue(sky.time);
        }
    }
}
