package net.digitalpear.pearfection.init.data;

import net.digitalpear.pearfection.init.PearBlocks;
import net.minecraft.data.BlockFamily;

public class PearBlockFamilies {
    public static final BlockFamily CALLERY_PLANKS = new BlockFamily.Builder(PearBlocks.CALLERY_PLANKS)
            .log(PearBlocks.CALLERY_STEM)
            .strippedLog(PearBlocks.STRIPPED_CALLERY_STEM)
            .stairs(PearBlocks.CALLERY_STAIRS)
            .slab(PearBlocks.CALLERY_SLAB)
            .fence(PearBlocks.CALLERY_FENCE)
            .fenceGate(PearBlocks.CALLERY_FENCE_GATE)
            .door(PearBlocks.CALLERY_DOOR)
            .trapdoor(PearBlocks.CALLERY_TRAPDOOR)
            .sign(PearBlocks.CALLERY_SIGN, PearBlocks.CALLERY_WALL_SIGN)
            .hangingSign(PearBlocks.CALLERY_HANGING_SIGN, PearBlocks.CALLERY_HANGING_WALL_SIGN)
            .button(PearBlocks.CALLERY_BUTTON)
            .pressurePlate(PearBlocks.CALLERY_PRESSURE_PLATE)
            .recipeGroupPrefix("wooden").recipeUnlockedBy("has_planks").getFamily();

    public static void init() {}
}
