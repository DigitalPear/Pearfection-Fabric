package net.digitalpear.pearfection.init;

import net.digitalpear.pearfection.init.data.PearConsumables;
import net.digitalpear.pearfection.init.data.PearFoods;
import net.digitalpear.pearfection.init.ids.PearBlockItemIds;
import net.digitalpear.pearfection.init.ids.PearItemIds;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.DispenseBehaviorIds;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.item.*;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.function.Function;


public class PearItems {

    private static Item createItem(ResourceKey<Item> blockID, final Function<Item.Properties, Item> itemFactory, Item.Properties item){
        return Items.registerItem(blockID, itemFactory, item);
    }
    private static Item createItem(ResourceKey<Item> blockID, Item.Properties item){
        return createItem(blockID, Item::new, item);
    }
    private static Item registerBoat(final ResourceKey<Item> id, final EntityType<? extends AbstractBoat> type) {
        return createItem(id, BoatItem::new, (new Item.Properties()).cookingFuel(ContextIntProviders.COOKING_TIME_BOATS).stacksTo(1).spawns(type).dispensed(DispenseBehaviorIds.BOAT));
    }
    public static final Item CALLERY_SIGN = Items.registerBlock(PearBlockItemIds.CALLERY_SIGN, PearBlocks.CALLERY_SIGN, ((b, p) -> new StandingAndWallBlockItem(b, PearBlocks.CALLERY_WALL_SIGN, Direction.DOWN, p)), new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_ITEMS_LARGE).stacksTo(16).signText());
    public static final Item CALLERY_HANGING_SIGN = Items.registerBlock(PearBlockItemIds.CALLERY_HANGING_SIGN, PearBlocks.CALLERY_HANGING_SIGN, (b, p) -> new HangingSignItem(b, PearBlocks.CALLERY_HANGING_WALL_SIGN, p), new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_ITEMS_LARGE).stacksTo(16).signText());
    public static final Item CALLERY_STAIRS = Items.registerBlock(PearBlockItemIds.CALLERY_STAIRS, PearBlocks.CALLERY_STAIRS);
    public static final Item CALLERY_SLAB = Items.registerBlock(PearBlockItemIds.CALLERY_SLAB, PearBlocks.CALLERY_SLAB);
    public static final Item PEAR_TART = createItem(PearItemIds.PEAR_TART, new Item.Properties().food(PearFoods.PEAR_TART, PearConsumables.LAMPEAR));
    public static final Item CALLERY_BOAT = registerBoat(PearItemIds.CALLERY_BOAT, PearEntityTypes.CALLERY_BOAT);
    public static final Item CALLERY_CHEST_BOAT = registerBoat(PearItemIds.CALLERY_CHEST_BOAT, PearEntityTypes.CALLERY_CHEST_BOAT);

    public static void init(){
    }
}
