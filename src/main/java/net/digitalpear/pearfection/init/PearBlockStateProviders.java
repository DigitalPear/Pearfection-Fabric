package net.digitalpear.pearfection.init;

import net.digitalpear.pearfection.Pearfection;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;

public class PearBlockStateProviders {
    public static final ResourceKey<BlockStateProvider> CALLERY_LEAVES = key("callery_leaves");
    public static final ResourceKey<BlockStateProvider> LAMPEAR_FRUIT = key("lampear_fruit");

    public static void bootstrap(final BootstrapContext<BlockStateProvider> context) {
        context.register(CALLERY_LEAVES, new WeightedStateProvider(
                WeightedList.<BlockState>builder()
                        .add(PearBlocks.CALLERY_LEAVES.defaultBlockState(), 7)
                        .add(PearBlocks.FLOWERING_CALLERY_LEAVES.defaultBlockState(), 1)
                        .build()
        ));
        context.register(LAMPEAR_FRUIT, new WeightedStateProvider(
                WeightedList.<BlockState>builder()
                        .add(PearBlocks.LAMPEAR.defaultBlockState().setValue(LanternBlock.HANGING, true), 100)
                        .add(PearBlocks.COPPER_LAMPEAR.defaultBlockState().setValue(LanternBlock.HANGING, true), 1)
                        .build()
        ));
    }
    private static ResourceKey<BlockStateProvider> key(final String id) {
        return ResourceKey.create(Registries.BLOCK_STATE_PROVIDER, Pearfection.id(id));
    }
}
