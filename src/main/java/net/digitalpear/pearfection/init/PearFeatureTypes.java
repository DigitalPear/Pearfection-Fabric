package net.digitalpear.pearfection.init;

import net.digitalpear.pearfection.Pearfection;
import net.digitalpear.pearfection.common.features.EnormousLampearFeature;
import net.digitalpear.pearfection.common.features.HugeLampearFeature;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public class PearFeatureTypes {
    static void bootstrap() {
        Registry.register(BuiltInRegistries.FEATURE_TYPE, Pearfection.id("huge_lampear"), HugeLampearFeature.CODEC);
        Registry.register(BuiltInRegistries.FEATURE_TYPE, Pearfection.id("enormous_lampear"), EnormousLampearFeature.CODEC);
    }

    public static void init() {
        bootstrap();
    }
}
