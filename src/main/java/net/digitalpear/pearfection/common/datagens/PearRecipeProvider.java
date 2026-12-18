package net.digitalpear.pearfection.common.datagens;

import net.digitalpear.pearfection.init.PearBlocks;
import net.digitalpear.pearfection.init.PearItems;
import net.digitalpear.pearfection.init.data.PearBlockFamilies;
import net.digitalpear.pearfection.init.tags.PearBlockItemTags;
import net.digitalpear.pearfection.init.tags.PearItemTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;

import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;

import java.util.concurrent.CompletableFuture;

public class PearRecipeProvider extends FabricRecipeProvider {

    public PearRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                generateRecipes(PearBlockFamilies.CALLERY_PLANKS, FeatureFlags.VANILLA_SET);

                planksFromLogs(PearBlocks.CALLERY_PLANKS, PearBlockItemTags.CALLERY_STEMS.item(), 4);
                woodenBoat(PearItems.CALLERY_BOAT, PearBlocks.CALLERY_PLANKS);
                chestBoat(PearItems.CALLERY_CHEST_BOAT, PearItems.CALLERY_BOAT);

                shapeless(RecipeCategory.MISC, Items.STICK, 2)
                        .requires(PearBlocks.CALLERY_TWIG)
                        .unlockedBy(getHasName(PearBlocks.CALLERY_TWIG), has(PearBlocks.CALLERY_TWIG))
                        .save(output);

                shapeless(RecipeCategory.FOOD, PearItems.PEAR_TART, 2)
                        .requires(PearBlocks.LAMPEAR)
                        .requires(Items.SUGAR)
                        .requires(Items.SNIFFER_EGG)
                        .requires(Items.BREAD)
                        .unlockedBy(getHasName(PearBlocks.LAMPEAR), has(PearBlocks.LAMPEAR))
                        .save(output);

                shaped(RecipeCategory.FOOD, PearBlocks.COPPER_LAMPEAR)
                        .define('L', ConventionalItemTags.STORAGE_BLOCKS_COPPER)
                        .define('P', PearBlocks.LAMPEAR)
                        .define('H', Items.HONEYCOMB)
                        .pattern("LLL")
                        .pattern("LPL")
                        .pattern("LHL")
                        .unlockedBy(getHasName(PearBlocks.LAMPEAR), has(PearBlocks.LAMPEAR)).save(output);
            }
        };
    }
}
