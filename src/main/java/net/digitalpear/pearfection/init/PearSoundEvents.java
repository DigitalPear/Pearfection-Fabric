package net.digitalpear.pearfection.init;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.sounds.BlockSoundCollection;
import net.minecraft.world.level.block.sounds.BlockSoundSet;

import java.util.Optional;

public class PearSoundEvents {
    public static final BlockSoundCollection<Optional<Holder<SoundEvent>>> BLOCK_LAMPEAR = registerForBlockSoundSet(PearBlockSoundSets.LAMPEAR_FLESH);

    private static BlockSoundCollection<Optional<Holder<SoundEvent>>> registerForBlockSoundSet(final ResourceKey<BlockSoundSet> blockSoundSet) {
        return registerForBlockSoundCollection(BlockSoundCollection.createIdsForBlockSoundSet(blockSoundSet));
    }
    private static BlockSoundCollection<Optional<Holder<SoundEvent>>> registerForBlockSoundCollection(final BlockSoundCollection<Identifier> ids) {
        return ids.map((id) -> Optional.of(registerForHolder(id, id)));
    }
    private static Holder<SoundEvent> registerForHolder(final Identifier id, final Identifier soundId) {
        return Registry.registerForHolder(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(soundId));
    }

    public static void init() {

    }
}
