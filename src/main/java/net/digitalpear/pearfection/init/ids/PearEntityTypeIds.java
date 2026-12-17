package net.digitalpear.pearfection.init.ids;

import net.digitalpear.pearfection.Pearfection;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;

public class PearEntityTypeIds {
    public static final ResourceKey<EntityType<?>> CALLERY_BOAT = create("callery_boat");
    public static final ResourceKey<EntityType<?>> CALLERY_CHEST_BOAT = create("callery_chest_boat");

    private static ResourceKey<EntityType<?>> create(final String name) {
        return ResourceKey.create(Registries.ENTITY_TYPE, Pearfection.id(name));
    }
}
