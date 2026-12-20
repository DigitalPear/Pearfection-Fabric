package net.digitalpear.pearfection.common.datagens;

import net.digitalpear.pearfection.common.datagens.data.CustomEquipmentAssetProvider;
import net.digitalpear.pearfection.init.data.PearEquipmentAssets;
import net.minecraft.data.PackOutput;

public class PearEquipmentAssetProvider extends CustomEquipmentAssetProvider {
    public PearEquipmentAssetProvider(PackOutput output) {
        super(output);
    }

    @Override
    public void generate() {
        PearEquipmentAssets.bootstrap(this::add);
    }
}
