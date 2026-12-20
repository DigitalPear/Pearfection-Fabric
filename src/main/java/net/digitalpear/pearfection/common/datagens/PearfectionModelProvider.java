package net.digitalpear.pearfection.common.datagens;

import net.digitalpear.pearfection.Pearfection;
import net.digitalpear.pearfection.client.PearTexturedModels;
import net.digitalpear.pearfection.init.PearBlocks;
import net.digitalpear.pearfection.init.PearItems;
import net.digitalpear.pearfection.init.data.PearBlockFamilies;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import static net.minecraft.client.data.models.BlockModelGenerators.*;

public class PearfectionModelProvider extends FabricModelProvider {

    public PearfectionModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        registerLantern(blockModelGenerators, PearBlocks.LAMPEAR);
        registerLantern(blockModelGenerators, PearBlocks.COPPER_LAMPEAR);

        blockModelGenerators.family(PearBlocks.CALLERY_PLANKS).generateFor(PearBlockFamilies.CALLERY_PLANKS);
        blockModelGenerators.createShelf(PearBlocks.CALLERY_SHELF, PearBlocks.STRIPPED_CALLERY_STEM);
        blockModelGenerators.woodProvider(PearBlocks.CALLERY_STEM).logWithHorizontal(PearBlocks.CALLERY_STEM).wood(PearBlocks.CALLERY_WOOD);
        blockModelGenerators.woodProvider(PearBlocks.STRIPPED_CALLERY_STEM).logWithHorizontal(PearBlocks.STRIPPED_CALLERY_STEM).wood(PearBlocks.STRIPPED_CALLERY_WOOD);

        blockModelGenerators.createTrivialCube(PearBlocks.CALLERY_LEAVES);
        blockModelGenerators.createTrivialCube(PearBlocks.FLOWERING_CALLERY_LEAVES);
        blockModelGenerators.createPlantWithDefaultItem(PearBlocks.CALLERY_TWIG, PearBlocks.POTTED_CALLERY_TWIG, PlantType.NOT_TINTED);
        blockModelGenerators.createPlantWithDefaultItem(PearBlocks.CALLERY_SPROUT, PearBlocks.POTTED_CALLERY_SPROUT, PlantType.NOT_TINTED);
        blockModelGenerators.createDoublePlantWithDefaultItem(PearBlocks.CALLERY_VINE, PlantType.NOT_TINTED);

        createLampearFlesh(blockModelGenerators, PearBlocks.LAMPEAR_FLESH);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(PearBlocks.LAMPEAR.asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(PearBlocks.COPPER_LAMPEAR.asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(PearItems.CALLERY_BOAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(PearItems.CALLERY_CHEST_BOAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(PearItems.PEAR_TART, ModelTemplates.FLAT_ITEM);
    }

    /*
        USE BASE MODELS TO GENERATE MODELS
     */
    public final void registerLantern(BlockModelGenerators blockStateModelGenerator, Block lantern){
        MultiVariant hanging = BlockModelGenerators.plainVariant(PearTexturedModels.LAMPEAR_HANGING.createWithSuffix(lantern, "_hanging", blockStateModelGenerator.modelOutput));
        MultiVariant ground = BlockModelGenerators.plainVariant(PearTexturedModels.LAMPEAR.create(lantern, blockStateModelGenerator.modelOutput));
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.dispatch(lantern).with(createBooleanModelDispatch(BlockStateProperties.HANGING, hanging, ground)));
    }

    public final void createLampearFlesh(BlockModelGenerators blockStateModelGenerator, final Block block) {
        Identifier outsideTexture = ModelLocationUtils.getModelLocation(block);
        Identifier insideTexture = ModelLocationUtils.getModelLocation(block, "_inside");
        MultiVariant skin = BlockModelGenerators.plainVariant(ModelTemplates.SINGLE_FACE.create(outsideTexture, TextureMapping.defaultTexture(block), blockStateModelGenerator.modelOutput));
        MultiVariant skinless = BlockModelGenerators.plainVariant(ModelTemplates.SINGLE_FACE.create(insideTexture, TextureMapping.defaultTexture(new Material(insideTexture)), blockStateModelGenerator.modelOutput));
        blockStateModelGenerator.blockStateOutput.accept(MultiPartGenerator.multiPart(block)
                .with(BlockModelGenerators.condition().term(BlockStateProperties.NORTH, true), skin)
                .with(BlockModelGenerators.condition().term(BlockStateProperties.EAST, true), skin.with(BlockModelGenerators.Y_ROT_90).with(UV_LOCK))
                .with(BlockModelGenerators.condition().term(BlockStateProperties.SOUTH, true), skin.with(BlockModelGenerators.Y_ROT_180).with(UV_LOCK))
                .with(condition().term(BlockStateProperties.WEST, true), skin.with(BlockModelGenerators.Y_ROT_270).with(UV_LOCK))
                .with(BlockModelGenerators.condition().term(BlockStateProperties.UP, true), skin.with(X_ROT_270).with(UV_LOCK))
                .with(condition().term(BlockStateProperties.DOWN, true), skin.with(X_ROT_90).with(UV_LOCK))
                .with(condition().term(BlockStateProperties.NORTH, false), skinless).with(condition().term(BlockStateProperties.EAST, false), skinless.with(Y_ROT_90))
                .with(condition().term(BlockStateProperties.SOUTH, false), skinless.with(Y_ROT_180)).with(condition().term(BlockStateProperties.WEST, false), skinless.with(Y_ROT_270)).with(condition().term(BlockStateProperties.UP, false), skinless.with(X_ROT_270))
                .with(condition().term(BlockStateProperties.DOWN, false), skinless.with(X_ROT_90)));
        blockStateModelGenerator.registerSimpleItemModel(block, TexturedModel.CUBE.createWithSuffix(block, "_inventory", blockStateModelGenerator.modelOutput));
    }
}
