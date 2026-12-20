package net.digitalpear.pearfection;

import net.digitalpear.pearfection.common.datagens.*;
import net.digitalpear.pearfection.common.datagens.tags.PearfectionBlockTagProvider;
import net.digitalpear.pearfection.common.datagens.tags.PearfectionItemTagProvider;
import net.digitalpear.pearfection.common.datagens.PearDynamicRegistriesProvider;
import net.digitalpear.pearfection.init.PearBlockSoundSets;
import net.digitalpear.pearfection.init.PearBlockStateProviders;
import net.digitalpear.pearfection.init.PearFeatures;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class PearfectionDatagens implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        fabricDataGenerator.createPack().addProvider(PearfectionModelProvider::new);
        fabricDataGenerator.createPack().addProvider(PearfectionLanguageProvider::new);
        fabricDataGenerator.createPack().addProvider((output, registriesFuture) -> new PearEquipmentAssetProvider(output));

        fabricDataGenerator.createPack().addProvider(PearfectionBlockLoot::new);
        fabricDataGenerator.createPack().addProvider(PearRecipeProvider::new);

        fabricDataGenerator.createPack().addProvider(PearDynamicRegistriesProvider::new);

        fabricDataGenerator.createPack().addProvider(PearfectionBlockTagProvider::new);
        fabricDataGenerator.createPack().addProvider(PearfectionItemTagProvider::new);
    }

    @Override
    public void buildRegistry(RegistrySetBuilder registryBuilder) {
        registryBuilder.add(Registries.BLOCK_STATE_PROVIDER, PearBlockStateProviders::bootstrap);
        registryBuilder.add(Registries.FEATURE, PearFeatures::bootstrap);
        registryBuilder.add(Registries.BLOCK_SOUND_SET, PearBlockSoundSets::bootstrap);
    }
}
