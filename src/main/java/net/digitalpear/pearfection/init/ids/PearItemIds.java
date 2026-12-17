package net.digitalpear.pearfection.init.ids;

import net.digitalpear.pearfection.Pearfection;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class PearItemIds {
    public static final ResourceKey<Item> CALLERY_BOAT = create("callery_boat");
    public static final ResourceKey<Item> CALLERY_CHEST_BOAT = create("callery_chest_boat");
    public static final ResourceKey<Item> PEAR_TART = create("pear_tart");

    private static ResourceKey<Item> create(final String name) {
        return ResourceKey.create(Registries.ITEM, Pearfection.id(name));
    }
}