package net.digitalpear.pearfection.common.datagens;

import net.digitalpear.pearfection.init.PearBlocks;
import net.digitalpear.pearfection.init.PearEntityTypes;
import net.digitalpear.pearfection.init.PearItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.client.color.item.Potion;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;

import java.util.concurrent.CompletableFuture;

public class PearfectionLanguageProvider extends FabricLanguageProvider {


    public PearfectionLanguageProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(packOutput, registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registryLookup, TranslationBuilder translationBuilder) {
        /*
            Lampears
         */
        autoName(translationBuilder, PearBlocks.LAMPEAR);
        autoName(translationBuilder, PearBlocks.COPPER_LAMPEAR);
        autoName(translationBuilder, PearBlocks.LAMPEAR_FLESH);

        /*
            Plants
         */
        autoName(translationBuilder, PearBlocks.CALLERY_VINE);
        autoName(translationBuilder, PearBlocks.CALLERY_SPROUT);
        autoName(translationBuilder, PearBlocks.POTTED_CALLERY_SPROUT);
        autoName(translationBuilder, PearBlocks.CALLERY_TWIG);
        autoName(translationBuilder, PearBlocks.POTTED_CALLERY_TWIG);



        /*
            Callery Woodset
         */
        autoName(translationBuilder, PearBlocks.CALLERY_STEM);
        autoName(translationBuilder, PearBlocks.STRIPPED_CALLERY_STEM);
        autoName(translationBuilder, PearBlocks.CALLERY_WOOD);
        autoName(translationBuilder, PearBlocks.STRIPPED_CALLERY_WOOD);

        autoName(translationBuilder, PearBlocks.CALLERY_PLANKS);
        autoName(translationBuilder, PearBlocks.CALLERY_STAIRS);
        autoName(translationBuilder, PearBlocks.CALLERY_SLAB);
        autoName(translationBuilder, PearBlocks.CALLERY_FENCE);
        autoName(translationBuilder, PearBlocks.CALLERY_FENCE_GATE);
        autoName(translationBuilder, PearBlocks.CALLERY_DOOR);
        autoName(translationBuilder, PearBlocks.CALLERY_TRAPDOOR);
        autoName(translationBuilder, PearBlocks.CALLERY_PRESSURE_PLATE);
        autoName(translationBuilder, PearBlocks.CALLERY_BUTTON);
        autoName(translationBuilder, PearBlocks.CALLERY_SHELF);
        autoName(translationBuilder, PearBlocks.CALLERY_LEAVES);
        autoName(translationBuilder, PearBlocks.FLOWERING_CALLERY_LEAVES);
        autoName(translationBuilder, PearItems.CALLERY_BOAT);
        autoName(translationBuilder, PearItems.CALLERY_CHEST_BOAT);
        autoName(translationBuilder, PearBlocks.CALLERY_SIGN);
        autoName(translationBuilder, PearBlocks.CALLERY_HANGING_SIGN);

        autoName(translationBuilder, PearEntityTypes.CALLERY_BOAT);
        autoName(translationBuilder, PearEntityTypes.CALLERY_CHEST_BOAT);


        /*
            Misc
         */
        translationBuilder.add("subtitles.block.lampear_flesh.step", "Footsteps");

        autoName(translationBuilder, PearItems.PEAR_TART);
    }




    private void autoName(TranslationBuilder translationBuilder, Block block) {
        translationBuilder.add(block, autoNameInner(BuiltInRegistries.BLOCK.getKey(block).getPath()));
    }
    private void autoName(TranslationBuilder translationBuilder, Item item) {
        translationBuilder.add(item, autoNameInner(BuiltInRegistries.ITEM.getKey(item).getPath()));
    }
    private void autoName(TranslationBuilder translationBuilder, EntityType<?> entityType) {
        translationBuilder.add(entityType, autoNameInner(BuiltInRegistries.ENTITY_TYPE.getKey(entityType).getPath()));
    }

    private void autoName(TranslationBuilder translationBuilder, ItemLike convertible, String lore){
        makeLoreTranslation(translationBuilder, convertible, lore);
        autoName(translationBuilder, convertible.asItem());
    }

    private void nameTag(TranslationBuilder translationBuilder, TagKey<?> tTagKey){
        translationBuilder.add(tTagKey, autoNameInner(tTagKey.location().getPath()));
    }
    private void makeLoreTranslation(TranslationBuilder translationBuilder, ItemLike item, String lore){
        translationBuilder.add("lore." + BuiltInRegistries.ITEM.getKey(item.asItem()).toLanguageKey(), lore);
    }

    private String autoNameInner(String id) {
        StringBuilder name = new StringBuilder();
        String[] split = id.split("_");
        for(String str : split) {
            if(!name.isEmpty()) {
                name.append(" ");
            }
            name.append(capitalize(str));
        }
        return name.toString();
    }

    public static String capitalize(String inputString) {

        // get the first character of the inputString
        char firstLetter = inputString.charAt(0);

        // return the output string by updating
        //the first char of the input string
        return inputString.replaceFirst(String.valueOf(firstLetter), String.valueOf(firstLetter).toUpperCase());
    }
}
