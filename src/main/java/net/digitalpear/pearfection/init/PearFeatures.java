package net.digitalpear.pearfection.init;

import net.digitalpear.pearfection.Pearfection;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.Feature;


public class PearFeatures {

    public static final ResourceKey<Feature> HUGE_LAMPEAR = ResourceKey.create(Registries.FEATURE, Pearfection.id("huge_lampear"));
    public static final ResourceKey<Feature> ENORMOUS_LAMPEAR = ResourceKey.create(Registries.FEATURE, Pearfection.id("enormous_lampear"));

    public static void bootstrap(final BootstrapContext<Feature> context) {
//        context.register(HUGE_LAMPEAR, new HugeLampearFeature())

//        ConfiguredFeatures.register(featureRegisterable, HUGE_LAMPEAR, PearFeatures.HUGE_LAMPEAR,
//                createDefaultConfig(UniformIntProvider.create(3, 4))
//        );
//        ConfiguredFeatures.register(featureRegisterable, ENORMOUS_LAMPEAR, PearFeatures.ENORMOUS_LAMPEAR,
//                createDefaultConfig(UniformIntProvider.create(32, 35))
//        );
    }
//
//    public static HugeLampearFeature createDefaultConfig(IntProvider heightProvider){
//
//        DataPool.Builder<BlockState> LEAVES = new DataPool.Builder<BlockState>()
//                .add(PearBlocks.CALLERY.getLeaves().getDefaultState(), 2)
//                .add(PearBlocks.FLOWERING_CALLERY_LEAVES.getDefaultState(), 1);
//        DataPool.Builder<BlockState> FRUITS = new DataPool.Builder<BlockState>()
//                .add(PearBlocks.LAMPEAR.getDefaultState().with(LampearBlock.HANGING, true), 200)
//                .add(PearBlocks.COPPER_LAMPEAR.getDefaultState().with(LampearBlock.HANGING, true), 1);
//
//        return new HugeLampearFeatureConfig(
//                SimpleBlockStateProvider.of(PearBlocks.CALLERY.getLog()),
//                new WeightedBlockStateProvider(LEAVES),
//                SimpleBlockStateProvider.of(PearBlocks.LAMPEAR_FLESH),
//                new WeightedBlockStateProvider(FRUITS),
//                heightProvider
//        );
//    }

    public static void init(){
    }
}