package net.digitalpear.pearfection.mixin;

import net.minecraft.client.resources.model.EquipmentClientInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(EquipmentClientInfo.LayerType.class)
enum LayerTypeExtension {
    SNIFFER_POUCH("sniffer_pouch");

    @Shadow
    LayerTypeExtension(String id) {
    }
}
