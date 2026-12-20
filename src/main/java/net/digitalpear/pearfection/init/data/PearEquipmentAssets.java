package net.digitalpear.pearfection.init.data;

import net.digitalpear.pearfection.Pearfection;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Util;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

import java.util.Map;
import java.util.function.BiConsumer;

public class PearEquipmentAssets {
    public static final ResourceKey<EquipmentAsset> POUCH = createId("pouch");
    public static final Map<DyeColor, ResourceKey<EquipmentAsset>> DYED_POUCH = Util.makeEnumMap(DyeColor.class, (color) -> createId(color.getSerializedName() + "_pouch"));

    static ResourceKey<EquipmentAsset> createId(final String name) {
        return ResourceKey.create(EquipmentAssets.ROOT_ID, Pearfection.id(name));
    }

    public static void bootstrap(BiConsumer<ResourceKey<EquipmentAsset>, EquipmentClientInfo> biConsumer) {
        DYED_POUCH.forEach((color, asset) -> {
            biConsumer.accept(asset, EquipmentClientInfo.builder()
                            .addLayers(EquipmentClientInfo.LayerType.SNIFFER_POUCH,
                                    new EquipmentClientInfo.Layer(Pearfection.id(color.getSerializedName() + "_pouch")))
                    .build());
        });
        biConsumer.accept(POUCH, EquipmentClientInfo.builder()
                .addLayers(EquipmentClientInfo.LayerType.SNIFFER_POUCH,
                        new EquipmentClientInfo.Layer(Pearfection.id("pouch")))
                .build());
    }
}
