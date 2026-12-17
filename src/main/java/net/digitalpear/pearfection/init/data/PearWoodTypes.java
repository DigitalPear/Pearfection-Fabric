package net.digitalpear.pearfection.init.data;

import net.digitalpear.pearfection.Pearfection;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

public class PearWoodTypes {
    public static final WoodType CALLERY = WoodTypeBuilder.copyOf(WoodType.CHERRY).build(Pearfection.id("callery"), BlockSetType.CHERRY);
}
