package net.digitalpear.pearfection.init.tags;

import net.digitalpear.pearfection.Pearfection;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockItemTagId;

public class PearBlockItemTags {
    public static final BlockItemTagId CALLERY_STEMS = create("callery_stems");

    public static BlockItemTagId create(final String name) {
        Identifier id = Pearfection.id(name);
        return BlockItemTagId.create(id, id);
    }
}
