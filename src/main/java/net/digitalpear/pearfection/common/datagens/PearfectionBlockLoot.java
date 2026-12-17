package net.digitalpear.pearfection.common.datagens;

import net.digitalpear.pearfection.init.PearBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.packs.VanillaBlockLoot;
import net.minecraft.world.level.block.FlowerPotBlock;

import java.util.concurrent.CompletableFuture;

public class PearfectionBlockLoot extends FabricBlockLootSubProvider {

    public PearfectionBlockLoot(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {

        dropSelf(PearBlocks.CALLERY_PLANKS);
        dropSelf(PearBlocks.CALLERY_STAIRS);
        add(PearBlocks.CALLERY_SLAB, createSlabItemTable(PearBlocks.CALLERY_SLAB));
        dropSelf(PearBlocks.CALLERY_FENCE);
        dropSelf(PearBlocks.CALLERY_FENCE_GATE);
        add(PearBlocks.CALLERY_DOOR, createDoorTable(PearBlocks.CALLERY_DOOR));
        dropSelf(PearBlocks.CALLERY_TRAPDOOR);
        add(PearBlocks.CALLERY_LEAVES, createLeavesDrops(PearBlocks.CALLERY_LEAVES, PearBlocks.CALLERY_SPROUT, VanillaBlockLoot.NORMAL_LEAVES_SAPLING_CHANCES));
        add(PearBlocks.FLOWERING_CALLERY_LEAVES, createLeavesDrops(PearBlocks.FLOWERING_CALLERY_LEAVES, PearBlocks.CALLERY_SPROUT, VanillaBlockLoot.NORMAL_LEAVES_SAPLING_CHANCES));
        dropSelf(PearBlocks.CALLERY_PRESSURE_PLATE);
        dropSelf(PearBlocks.CALLERY_BUTTON);
        dropSelf(PearBlocks.CALLERY_STEM);
        dropSelf(PearBlocks.STRIPPED_CALLERY_STEM);
        dropSelf(PearBlocks.CALLERY_WOOD);
        dropSelf(PearBlocks.STRIPPED_CALLERY_WOOD);

        dropSelf(PearBlocks.LAMPEAR_FLESH);
        dropSelf(PearBlocks.LAMPEAR);
        dropSelf(PearBlocks.COPPER_LAMPEAR);

        add(PearBlocks.CALLERY_VINE, createDoorTable(PearBlocks.CALLERY_VINE));
        makePottedLootTable((FlowerPotBlock) PearBlocks.POTTED_CALLERY_TWIG);
        makePottedLootTable((FlowerPotBlock) PearBlocks.POTTED_CALLERY_SPROUT);
    }
    public void makePottedLootTable(FlowerPotBlock flowerPotBlock){
        dropPottedContents(flowerPotBlock);
        dropSelf(flowerPotBlock.getPotted());
    }


}
