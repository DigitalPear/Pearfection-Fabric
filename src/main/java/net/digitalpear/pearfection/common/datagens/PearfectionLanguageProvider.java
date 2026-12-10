package net.digitalpear.pearfection.common.datagens;

import net.digitalpear.pearfection.init.PearBlocks;
import net.digitalpear.pearfection.init.PearItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class PearfectionLanguageProvider extends FabricLanguageProvider {

    public PearfectionLanguageProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }


    @Override
    public void generateTranslations(RegistryWrapper.WrapperLookup registryLookup, TranslationBuilder translationBuilder) {
        /*
            Lampears
         */
        translationBuilder.add(PearBlocks.LAMPEAR, "Lampear");
        translationBuilder.add(PearBlocks.COPPER_LAMPEAR, "Copper Lampear");

        translationBuilder.add(PearBlocks.LAMPEAR_FLESH, "Lampear Flesh");

        /*
            Plants
         */
        translationBuilder.add(PearBlocks.CALLERY_VINE, "Callery Vine");

        translationBuilder.add(PearBlocks.CALLERY_SPROUT, "Callery Sprout");
        translationBuilder.add(PearBlocks.POTTED_CALLERY_SPROUT, "Potted Callery Sprout");

        translationBuilder.add(PearBlocks.CALLERY_TWIG, "Callery Twig");
        translationBuilder.add(PearBlocks.POTTED_CALLERY_TWIG, "Potted Callery Twig");



        /*
            Callery Woodset
         */
        PearBlocks.CALLERY.generateTranslations(translationBuilder);
        translationBuilder.add(PearBlocks.FLOWERING_CALLERY_LEAVES, "Flowering Callery Leaves");

        /*
            Misc
         */
        translationBuilder.add("subtitles.block.lampear_flesh.step", "Footsteps");

        translationBuilder.add(PearItems.PEAR_TART, "Pear Tart");
    }
}
