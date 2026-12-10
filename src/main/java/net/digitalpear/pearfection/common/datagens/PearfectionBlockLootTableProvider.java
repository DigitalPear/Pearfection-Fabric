package net.digitalpear.pearfection.common.datagens;

import net.digitalpear.pearfection.init.PearBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.FlowerPotBlock;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class PearfectionBlockLootTableProvider extends FabricBlockLootTableProvider {


    public PearfectionBlockLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {

        PearBlocks.CALLERY.generateDrops(this);

        addDrop(PearBlocks.LAMPEAR_FLESH);
        addDrop(PearBlocks.LAMPEAR);
        addDrop(PearBlocks.COPPER_LAMPEAR);

        makePottedLootTable((FlowerPotBlock) PearBlocks.POTTED_CALLERY_TWIG);
        makePottedLootTable((FlowerPotBlock) PearBlocks.POTTED_CALLERY_SPROUT);
        addDrop(PearBlocks.CALLERY_VINE, doorDrops(PearBlocks.CALLERY_VINE));


        addDrop(PearBlocks.CALLERY.getLeaves(), leavesDrops(PearBlocks.CALLERY.getLeaves(), PearBlocks.CALLERY_TWIG, 0.05f, 0.0625f, 0.025f, 0.083333336f, 0.1f));
        addDrop(PearBlocks.FLOWERING_CALLERY_LEAVES, leavesDrops(PearBlocks.FLOWERING_CALLERY_LEAVES, PearBlocks.CALLERY_TWIG, 0.05f, 0.0625f, 0.025f, 0.083333336f, 0.1f));
    }
    public void makePottedLootTable(FlowerPotBlock flowerPotBlock){
        addPottedPlantDrops(flowerPotBlock);
        addDrop(flowerPotBlock.getContent());
    }


}
