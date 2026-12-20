package net.digitalpear.pearfection.init.tags;

import net.digitalpear.pearfection.Pearfection;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;


public class PearItemTags {

    public static final TagKey<Item> EATABLE_ON_DISH = compatTag("bountifulfares", "eatable_on_dish");
    public static final TagKey<Item> SNIFFER_POUCHES = tag("sniffer_pouches");

    private static TagKey<Item> tag(String id) {
        return compatTag(Pearfection.MOD_ID, id);
    }
    private static TagKey<Item> commonTag(String id) {
        return compatTag("c", id);
    }

    private static TagKey<Item> compatTag(String namespace, String id){
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(namespace, id));
    }
}
