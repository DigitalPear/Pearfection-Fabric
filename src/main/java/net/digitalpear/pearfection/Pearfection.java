package net.digitalpear.pearfection;

import net.digitalpear.pearfection.init.*;
import net.digitalpear.pearfection.init.data.PearBlockFamilies;
import net.digitalpear.pearfection.init.data.PearData;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Pearfection implements ModInitializer {
    public static final String MOD_ID = "pearfection";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

    public static Identifier id(String name){
        return Identifier.fromNamespaceAndPath(MOD_ID, name);
    }

    @Override
    public void onInitialize() {
        PearBlocks.init();
        PearItems.init();
        PearEntityTypes.init();
        PearSoundEvents.init();
        PearFeatureTypes.init();
        PearFeatures.init();
        PearData.init();
        PearBlockFamilies.init();

        LOGGER.info(MOD_ID + " has been initialized.");
    }
}
