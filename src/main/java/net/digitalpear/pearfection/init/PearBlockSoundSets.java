package net.digitalpear.pearfection.init;

import net.digitalpear.pearfection.Pearfection;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.sounds.BlockSoundSet;

public class PearBlockSoundSets {
    public static final ResourceKey<BlockSoundSet> LAMPEAR_FLESH = key("lampear_flesh");

    private static ResourceKey<BlockSoundSet> key(final String id) {
        return ResourceKey.create(Registries.BLOCK_SOUND_SET, Pearfection.id(id));
    }
    public static void bootstrap(final BootstrapContext<BlockSoundSet> context) {
        context.register(LAMPEAR_FLESH, new BlockSoundSet(PearSoundEvents.BLOCK_LAMPEAR));

    }
}
