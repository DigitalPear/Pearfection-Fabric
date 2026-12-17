package net.digitalpear.pearfection.init;

import net.digitalpear.pearfection.Pearfection;
import net.digitalpear.pearfection.common.features.EnormousLampearFeature;
import net.digitalpear.pearfection.common.features.HugeLampearFeature;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;


public class PearFeatures {

    public static final ResourceKey<Feature> HUGE_LAMPEAR = ResourceKey.create(Registries.FEATURE, Pearfection.id("huge_lampear"));
    public static final ResourceKey<Feature> ENORMOUS_LAMPEAR = ResourceKey.create(Registries.FEATURE, Pearfection.id("enormous_lampear"));

    public static void bootstrap(final BootstrapContext<Feature> context) {
        HolderGetter<BlockStateProvider> providerHolderGetter = context.lookup(Registries.BLOCK_STATE_PROVIDER);
        context.register(HUGE_LAMPEAR, new HugeLampearFeature(
                BlockStateProvider.holderOf(PearBlocks.CALLERY_STEM),
                providerHolderGetter.getOrThrow(PearBlockStateProviders.CALLERY_LEAVES),
                BlockStateProvider.holderOf(PearBlocks.LAMPEAR_FLESH),
                providerHolderGetter.getOrThrow(PearBlockStateProviders.LAMPEAR_FRUIT),
                UniformInt.of(3, 4)
        ));

        context.register(ENORMOUS_LAMPEAR, new EnormousLampearFeature(
                BlockStateProvider.holderOf(PearBlocks.CALLERY_STEM),
                providerHolderGetter.getOrThrow(PearBlockStateProviders.CALLERY_LEAVES),
                BlockStateProvider.holderOf(PearBlocks.LAMPEAR_FLESH),
                providerHolderGetter.getOrThrow(PearBlockStateProviders.LAMPEAR_FRUIT),
                UniformInt.of(32, 35)
        ));
    }

    public static void init(){}
}