package net.digitalpear.pearfection.init;

import net.digitalpear.pearfection.Pearfection;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class PearSoundEvents {
    public static final SoundEvent BLOCK_LAMPEAR_FLESH_BREAK = register("block.lampear_flesh.break");
    public static final SoundEvent BLOCK_LAMPEAR_FLESH_STEP = register("block.lampear_flesh.step");
    public static final SoundEvent BLOCK_LAMPEAR_FLESH_HIT = register("block.lampear_flesh.hit");
    public static final SoundEvent BLOCK_LAMPEAR_FLESH_PLACE = register("block.lampear_flesh.place");

    public static final BlockSoundGroup BLOCK_SOUND_PEAR = new BlockSoundGroup(2.0F, 1.0F, BLOCK_LAMPEAR_FLESH_BREAK, BLOCK_LAMPEAR_FLESH_STEP,
            BLOCK_LAMPEAR_FLESH_PLACE, BLOCK_LAMPEAR_FLESH_HIT, BLOCK_LAMPEAR_FLESH_HIT);


    private static SoundEvent register(String id) {
        return Registry.register(Registries.SOUND_EVENT, Pearfection.id(id), SoundEvent.of(Pearfection.id(id)));
    }
}
