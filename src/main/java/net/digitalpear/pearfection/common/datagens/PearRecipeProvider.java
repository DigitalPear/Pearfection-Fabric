package net.digitalpear.pearfection.common.datagens;

import net.digitalpear.pearfection.init.PearBlocks;
import net.digitalpear.pearfection.init.PearItems;
import net.digitalpear.pearfection.init.tags.PearItemTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.block.Block;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.RecipeProvider;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class PearRecipeProvider extends FabricRecipeProvider {


    public PearRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter exporter) {

        PearBlocks.CALLERY.generateRecipes(exporter, PearItemTags.CALLERY_STEMS);

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, Items.STICK, 2)
                        .input(PearBlocks.CALLERY_TWIG)
                .criterion(hasItem(PearBlocks.CALLERY_TWIG), conditionsFromItem(PearBlocks.CALLERY_TWIG)).offerTo(exporter, Registries.ITEM.getId(Items.STICK).withSuffixedPath("_from_callery_twig"));

        ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, PearItems.PEAR_TART, 2)
                .input(PearBlocks.LAMPEAR)
                .input(Items.SUGAR)
                .input(Items.SNIFFER_EGG)
                .input(Items.BREAD)
                .criterion(hasItem(PearBlocks.LAMPEAR), conditionsFromItem(PearBlocks.LAMPEAR)).offerTo(exporter);


        ShapedRecipeJsonBuilder.create(RecipeCategory.FOOD, PearBlocks.COPPER_LAMPEAR)
                .input('L', Items.COPPER_BLOCK)
                .input('P', PearBlocks.LAMPEAR)
                .input('H', Items.HONEYCOMB)
                .pattern("LLL")
                .pattern("LPL")
                .pattern("LHL")
                .criterion(hasItem(PearBlocks.LAMPEAR), conditionsFromItem(PearBlocks.LAMPEAR)).offerTo(exporter);
    }
}
