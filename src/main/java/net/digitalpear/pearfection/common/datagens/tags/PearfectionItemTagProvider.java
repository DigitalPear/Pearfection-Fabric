package net.digitalpear.pearfection.common.datagens.tags;

import net.digitalpear.pearfection.init.ids.PearBlockIds;
import net.digitalpear.pearfection.init.ids.PearBlockItemIds;
import net.digitalpear.pearfection.init.tags.PearBlockItemTags;
import net.digitalpear.pearfection.init.tags.PearItemTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockItemTags;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;

import java.util.concurrent.CompletableFuture;

public class PearfectionItemTagProvider extends FabricTagsProvider.ItemTagsProvider {

    public PearfectionItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture, new PearfectionBlockTagProvider(output, registryLookupFuture));
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(PearBlockItemTags.CALLERY_STEMS.item())
                .add(PearBlockItemIds.CALLERY_STEM.item())
                .add(PearBlockItemIds.STRIPPED_CALLERY_STEM.item())
                .add(PearBlockItemIds.CALLERY_WOOD.item())
                .add(PearBlockItemIds.STRIPPED_CALLERY_WOOD.item());

        tag(ItemTags.LOGS).addTag(PearBlockItemTags.CALLERY_STEMS.item());
        tag(ItemTags.PLANKS).add(PearBlockItemIds.CALLERY_PLANKS.item());
        tag(ItemTags.WOODEN_STAIRS).add(PearBlockItemIds.CALLERY_PLANKS.item());
        tag(ItemTags.WOODEN_SLABS).add(PearBlockItemIds.CALLERY_PLANKS.item());
        tag(ItemTags.WOODEN_FENCES).add(PearBlockItemIds.CALLERY_PLANKS.item());
        tag(ItemTags.FENCE_GATES).add(PearBlockItemIds.CALLERY_PLANKS.item());
        tag(ItemTags.WOODEN_DOORS).add(PearBlockItemIds.CALLERY_PLANKS.item());
        tag(ItemTags.WOODEN_TRAPDOORS).add(PearBlockItemIds.CALLERY_PLANKS.item());
        tag(ItemTags.LEAVES).add(PearBlockItemIds.CALLERY_LEAVES.item()).add(PearBlockItemIds.FLOWERING_CALLERY_LEAVES.item());
        tag(ItemTags.WOODEN_PRESSURE_PLATES).add(PearBlockItemIds.CALLERY_PLANKS.item());
        tag(ItemTags.SIGNS).add(PearBlockItemIds.CALLERY_SIGN.item());
        tag(ItemTags.HANGING_SIGNS).add(PearBlockItemIds.CALLERY_HANGING_SIGN.item());
        tag(ItemTags.SAPLINGS).add(PearBlockItemIds.CALLERY_SPROUT.item());
        tag(ConventionalBlockItemTags.TALL_FLOWERS.item()).add(PearBlockItemIds.CALLERY_VINE.item());

        tag(ConventionalItemTags.FRUIT_FOODS).add(PearBlockItemIds.LAMPEAR.item()).add(PearBlockItemIds.COPPER_LAMPEAR.item());
        tag(PearItemTags.EATABLE_ON_DISH).add(PearBlockItemIds.LAMPEAR.item()).add(PearBlockItemIds.COPPER_LAMPEAR.item());
    }
}
