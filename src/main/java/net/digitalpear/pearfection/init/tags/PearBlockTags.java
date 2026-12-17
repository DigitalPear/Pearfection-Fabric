package net.digitalpear.pearfection.init.tags;

import net.digitalpear.pearfection.Pearfection;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;


public class PearBlockTags {
    public static final TagKey<Block> HUGE_PEAR_CANNOT_REPLACE = tag("huge_pear_cannot_replace");
    public static final TagKey<Block> PEAR_GROWABLE_ON = tag("pear_growable_on");
    public static final TagKey<Block> ENORMOUS_PEAR_GROWABLE_ON = tag("enormous_pear_growable_on");

    private static TagKey<Block> tag(String id) {
        return compatTag(Pearfection.MOD_ID, id);
    }
    private static TagKey<Block> commonTag(String id) {
        return compatTag("c", id);
    }

    private static TagKey<Block> compatTag(String namespace, String id){
        return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(namespace, id));
    }
}
