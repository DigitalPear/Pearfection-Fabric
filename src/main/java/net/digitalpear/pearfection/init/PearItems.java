package net.digitalpear.pearfection.init;

import net.digitalpear.pearfection.Pearfection;
import net.digitalpear.pearfection.init.data.PearFoodComponents;
import net.digitalpear.pearfection.init.data.Woodset;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.Block;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;


public class PearItems {

    public static Item createItem(String blockID, Item item){
        return Registry.register(Registries.ITEM, Pearfection.id(blockID), item);
    }

    public static Item createSignItem(Block sign, Block wallSign) {
        return new SignItem(new Item.Settings().maxCount(16), sign, wallSign);
    }
    public static Item createHangingSignItem(Block sign, Block wallSign) {
        return new HangingSignItem(sign, wallSign, new Item.Settings().maxCount(16));
    }

    public static final Item PEAR_TART = createItem("pear_tart", new Item(new Item.Settings().food(PearFoodComponents.PEAR_TART)));

    public static void init(){
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.addAfter(Items.MANGROVE_CHEST_BOAT, PearBlocks.CALLERY.getBoatItem(), PearBlocks.CALLERY.getChestBoatItem());
        });
        Woodset.addToBuildingTab(Items.MANGROVE_BUTTON, PearBlocks.CALLERY);


        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {
            entries.addAfter(Items.MANGROVE_PROPAGULE, PearBlocks.CALLERY_TWIG, PearBlocks.CALLERY_SPROUT, PearBlocks.CALLERY_VINE);

            entries.addAfter(Items.RED_MUSHROOM_BLOCK, PearBlocks.LAMPEAR_FLESH);
            entries.addAfter(Items.MANGROVE_LEAVES, PearBlocks.CALLERY.getLeaves(), PearBlocks.FLOWERING_CALLERY_LEAVES);

            entries.addAfter(Items.MANGROVE_LOG, PearBlocks.CALLERY.getLog());
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {
            entries.addBefore(Items.APPLE, PearBlocks.LAMPEAR, PearBlocks.COPPER_LAMPEAR);
            entries.addBefore(Items.PUMPKIN_PIE, PEAR_TART);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {
            entries.addAfter(Items.SOUL_LANTERN, PearBlocks.LAMPEAR, PearBlocks.COPPER_LAMPEAR);

            entries.addAfter(Items.MANGROVE_HANGING_SIGN, PearBlocks.CALLERY.getSignItem(), PearBlocks.CALLERY.getHangingSignItem());
        });

    }
}
