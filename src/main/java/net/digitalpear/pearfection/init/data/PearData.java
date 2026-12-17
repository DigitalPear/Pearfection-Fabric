package net.digitalpear.pearfection.init.data;

import net.digitalpear.pearfection.init.PearBlocks;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.entries.LootItem;

public class PearData {
    public static void registerFlammableBlock(){
        FlammableBlockRegistry instance = FlammableBlockRegistry.getDefaultInstance();
        instance.add(PearBlocks.LAMPEAR, 30, 40);
        instance.add(PearBlocks.LAMPEAR_FLESH, 7, 7);
        instance.add(PearBlocks.CALLERY_STEM, 5, 5);
        instance.add(PearBlocks.STRIPPED_CALLERY_STEM, 5, 5);
        instance.add(PearBlocks.CALLERY_WOOD, 5, 5);
        instance.add(PearBlocks.STRIPPED_CALLERY_WOOD, 5, 5);
        instance.add(PearBlocks.CALLERY_PLANKS, 5, 15);
        instance.add(PearBlocks.CALLERY_STAIRS, 5, 20);
        instance.add(PearBlocks.CALLERY_SLAB, 5, 20);
        instance.add(PearBlocks.CALLERY_FENCE, 5, 20);
        instance.add(PearBlocks.CALLERY_FENCE_GATE, 5, 20);
        instance.add(PearBlocks.CALLERY_LEAVES, 30, 60);
        instance.add(PearBlocks.FLOWERING_CALLERY_LEAVES, 35, 55);

        instance.add(PearBlocks.CALLERY_TWIG, 30, 40);
        instance.add(PearBlocks.CALLERY_SPROUT, 30, 40);
        instance.add(PearBlocks.CALLERY_VINE, 30, 40);
    }

//    public static void registerStrippables(){
//        StrippableBlockRegistry.register(PearBlocks.CALLERY_STEM, PearBlocks.STRIPPED_CALLERY_STEM);
//        StrippableBlockRegistry.register(PearBlocks.CALLERY_WOOD, PearBlocks.STRIPPED_CALLERY_WOOD);
//    }

//    public static void registerFuels(){
//        FuelRegistry registry = FuelRegistry.INSTANCE;
//
//        registry.add(PearBlocks.LAMPEAR_FLESH, 2000);
//        registry.add(PearBlocks.CALLERY_VINE, 200);
//        registry.add(PearBlocks.CALLERY_SPROUT, 150);
//        registry.add(PearBlocks.CALLERY_TWIG, 100);
//    }



    public static void init(){
        registerFlammableBlock();


        /*
            Adds the callery twig to the sniffers loot table (Adds to the existing pool instead of creating a new pool).
            I'd recommend using this method if you want to add new drops quickly.
         */
        LootTableEvents.MODIFY.register((key, tableBuilder, source, wrapperLookup) -> {
            if (BuiltInLootTables.SNIFFER_DIGGING.equals(key)) {
                tableBuilder.modifyPools(builder -> builder.add(LootItem.lootTableItem(PearBlocks.CALLERY_TWIG)));
            }
        });
    }
}
