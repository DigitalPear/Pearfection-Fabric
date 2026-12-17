package net.digitalpear.pearfection.init.ids;

import net.digitalpear.pearfection.Pearfection;
import net.minecraft.references.BlockItemId;

public class PearBlockItemIds {
    public static final BlockItemId CALLERY_TWIG = create("callery_twig");
    public static final BlockItemId CALLERY_SPROUT = create("callery_sprout");
    public static final BlockItemId CALLERY_VINE = create("callery_vine");

    public static final BlockItemId LAMPEAR = create("lampear");
    public static final BlockItemId COPPER_LAMPEAR = create("copper_lampear");
    public static final BlockItemId LAMPEAR_FLESH = create("lampear_flesh");

    public static final BlockItemId CALLERY_STEM = create("callery_stem");
    public static final BlockItemId STRIPPED_CALLERY_STEM = create("stripped_callery_stem");
    public static final BlockItemId CALLERY_WOOD = create("callery_wood");
    public static final BlockItemId STRIPPED_CALLERY_WOOD = create("stripped_callery_wood");
    public static final BlockItemId CALLERY_LEAVES = create("callery_leaves");
    public static final BlockItemId FLOWERING_CALLERY_LEAVES = create("flowering_callery_leaves");
    public static final BlockItemId CALLERY_PLANKS = create("callery_planks");
    public static final BlockItemId CALLERY_STAIRS = create("callery_stairs");
    public static final BlockItemId CALLERY_SLAB = create("callery_slab");
    public static final BlockItemId CALLERY_FENCE = create("callery_fence");
    public static final BlockItemId CALLERY_FENCE_GATE = create("callery_fence_gate");
    public static final BlockItemId CALLERY_DOOR = create("callery_door");
    public static final BlockItemId CALLERY_TRAPDOOR = create("callery_trapdoor");
    public static final BlockItemId CALLERY_BUTTON = create("callery_button");
    public static final BlockItemId CALLERY_PRESSURE_PLATE = create("callery_pressure_plate");
    public static final BlockItemId CALLERY_SIGN = create("callery_sign");
    public static final BlockItemId CALLERY_HANGING_SIGN = create("callery_hanging_sign");
    public static final BlockItemId CALLERY_SHELF = create("callery_shelf");

    private static BlockItemId create(String id) {
        return BlockItemId.create(Pearfection.id(id), Pearfection.id(id));
    }
}
