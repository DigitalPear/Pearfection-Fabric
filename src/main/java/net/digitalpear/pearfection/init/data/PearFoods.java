package net.digitalpear.pearfection.init.data;


import net.minecraft.world.food.FoodProperties;


public class PearFoods {

    public static final FoodProperties LAMPEAR = new FoodProperties.Builder().nutrition(4).saturationModifier(0.3F).build();

    public static final FoodProperties COPPER_LAMPEAR = new FoodProperties.Builder().nutrition(6).saturationModifier(0.8F)
            .alwaysEdible().build();

    public static final FoodProperties PEAR_TART = new FoodProperties.Builder().nutrition(8).saturationModifier(1.0F).build();
}
