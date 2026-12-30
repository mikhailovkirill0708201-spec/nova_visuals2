package dev.novavisuals.mixin;

import dev.novavisuals.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;

@Mixin(ClientPlayNetworkHandler.class)
public class TotemMixin {
    @Inject(method = "onEntityStatus", at = @At("TAIL"), require = 0)
    private void nova$onEntityStatusTail(CallbackInfo ci, @Local(argsOnly = true) EntityStatusS2CPacket packet) {
        var world = MinecraftClient.getInstance().world;
        if (packet.getStatus() == 35 && ModuleManager.enabled("TotemPops") && world != null
                && packet.getEntity(world) instanceof LivingEntity l) Hud.totemPop(l);
    }
}
