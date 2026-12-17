package net.digitalpear.pearfection.init.ids;

import net.digitalpear.pearfection.Pearfection;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;

public class PearBlockIds {
    public static final ResourceKey<Block> CALLERY_WALL_SIGN = create("callery_wall_sign");
    public static final ResourceKey<Block> CALLERY_HANGING_WALL_SIGN = create("callery_hanging_wall_sign");
    public static final ResourceKey<Block> POTTED_CALLERY_SPROUT = create("potted_callery_sprout");
    public static final ResourceKey<Block> POTTED_CALLERY_TWIG = create("potted_callery_twig");

    private static ResourceKey<Block> create(final String name) {
        return ResourceKey.create(Registries.BLOCK, Pearfection.id(name));
    }
}
