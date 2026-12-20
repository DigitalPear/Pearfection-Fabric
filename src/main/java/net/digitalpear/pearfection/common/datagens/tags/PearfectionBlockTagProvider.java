package net.digitalpear.pearfection.common.datagens.tags;

import net.digitalpear.pearfection.init.PearBlocks;
import net.digitalpear.pearfection.init.ids.PearBlockIds;
import net.digitalpear.pearfection.init.ids.PearBlockItemIds;
import net.digitalpear.pearfection.init.tags.PearBlockItemTags;
import net.digitalpear.pearfection.init.tags.PearBlockTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockIds;
import net.minecraft.references.BlockItemId;
import net.minecraft.references.BlockItemIds;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class PearfectionBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {

    public PearfectionBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {

        /*
            VANILLA
         */
        tag(BlockTags.MINEABLE_WITH_HOE).add(PearBlockItemIds.LAMPEAR.block(), PearBlockItemIds.COPPER_LAMPEAR.block(), PearBlockItemIds.LAMPEAR_FLESH.block());

        tag(BlockTags.LOGS).addTag(PearBlockItemTags.CALLERY_STEMS.block());
        tag(BlockTags.PLANKS).add(PearBlockItemIds.CALLERY_PLANKS.block());
        tag(BlockTags.WOODEN_STAIRS).add(PearBlockItemIds.CALLERY_STAIRS.block());
        tag(BlockTags.WOODEN_SLABS).add(PearBlockItemIds.CALLERY_SLAB.block());
        tag(BlockTags.WOODEN_FENCES).add(PearBlockItemIds.CALLERY_FENCE.block());
        tag(BlockTags.FENCE_GATES).add(PearBlockItemIds.CALLERY_FENCE_GATE.block());
        tag(BlockTags.WOODEN_DOORS).add(PearBlockItemIds.CALLERY_DOOR.block());
        tag(BlockTags.WOODEN_TRAPDOORS).add(PearBlockItemIds.CALLERY_TRAPDOOR.block());
        tag(BlockTags.LEAVES).add(PearBlockItemIds.CALLERY_LEAVES.block()).add(PearBlockItemIds.FLOWERING_CALLERY_LEAVES.block());
        tag(BlockTags.WOODEN_PRESSURE_PLATES).add(PearBlockItemIds.CALLERY_PRESSURE_PLATE.block());
        tag(BlockTags.WOODEN_BUTTONS).add(PearBlockItemIds.CALLERY_BUTTON.block());
        tag(BlockTags.WALL_SIGNS).add(PearBlockIds.CALLERY_WALL_SIGN);
        tag(BlockTags.STANDING_SIGNS).add(PearBlockItemIds.CALLERY_SIGN.block());
        tag(BlockTags.CEILING_HANGING_SIGNS).add(PearBlockItemIds.CALLERY_HANGING_SIGN.block());
        tag(BlockTags.WALL_HANGING_SIGNS).add(PearBlockIds.CALLERY_HANGING_WALL_SIGN);
        tag(BlockTags.ALL_HANGING_SIGNS).add(PearBlockItemIds.CALLERY_HANGING_SIGN.block()).add(PearBlockIds.CALLERY_HANGING_WALL_SIGN);
        tag(BlockTags.SAPLINGS).add(PearBlockItemIds.CALLERY_SPROUT.block());
        tag(BlockTags.FLOWER_POTS).add(PearBlockIds.POTTED_CALLERY_TWIG).add(PearBlockIds.POTTED_CALLERY_SPROUT);
        tag(BlockTags.SMALL_FLOWERS).add(PearBlockItemIds.CALLERY_SPROUT.block());
        tag(ConventionalBlockItemTags.TALL_FLOWERS.block()).add(PearBlockItemIds.CALLERY_VINE.block());


//        /*
//            Good idea or no?
//         */
//        tag(BlockTags.DAMPENS_VIBRATIONS).add(PearBlockItemIds.LAMPEAR_FLESH.block());
//        tag(BlockTags.OCCLUDES_VIBRATION_SIGNALS).add(PearBlockItemIds.LAMPEAR_FLESH.block());

        /*
            PEARFECTION
         */
        tag(PearBlockItemTags.CALLERY_STEMS.block())
                .add(PearBlockItemIds.CALLERY_STEM.block())
                .add(PearBlockItemIds.STRIPPED_CALLERY_STEM.block())
                .add(PearBlockItemIds.CALLERY_WOOD.block())
                .add(PearBlockItemIds.STRIPPED_CALLERY_WOOD.block());

        tag(PearBlockTags.HUGE_PEAR_CANNOT_REPLACE)
                .add(BlockItemIds.SCULK_CATALYST.block())
                .add(BlockItemIds.SCULK_SHRIEKER.block())
                .forceAddTag(BlockTags.BEACON_BASE_BLOCKS)
                .forceAddTag(BlockTags.FEATURES_CANNOT_REPLACE);

        tag(PearBlockTags.PEAR_GROWABLE_ON)
                .forceAddTag(BlockTags.DIRT)
                .forceAddTag(PearBlockTags.ENORMOUS_PEAR_GROWABLE_ON)
                .forceAddTag(BlockTags.SAND)
                .add(BlockItemIds.SCULK.block())
                .add(BlockItemIds.FARMLAND.block());

        tag(PearBlockTags.ENORMOUS_PEAR_GROWABLE_ON)
                .add(BlockItemIds.MOSS_BLOCK.block())
                .add(BlockItemIds.PALE_MOSS_BLOCK.block())
                .addOptional(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("biomesoplenty", "glowing_moss_block")));

    }
}
