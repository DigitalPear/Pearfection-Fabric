package net.digitalpear.pearfection.mixin;

import net.digitalpear.pearfection.client.PearfectionClient;
import net.minecraft.client.renderer.entity.SnifferRenderer;
import net.minecraft.client.renderer.entity.state.SnifferRenderState;
import net.minecraft.world.entity.animal.sniffer.Sniffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SnifferRenderer.class)
public class SnifferRendererMixin {
    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/animal/sniffer/Sniffer;Lnet/minecraft/client/renderer/entity/state/SnifferRenderState;F)V", at = @At("HEAD"), cancellable = true)
    private void extractRenderState(Sniffer entity, SnifferRenderState state, float partialTicks, CallbackInfo ci) {
        state.setData(PearfectionClient.POUCH, entity.getBodyArmorItem());
    }
}
