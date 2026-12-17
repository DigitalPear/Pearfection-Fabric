package net.digitalpear.pearfection.common.features;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.digitalpear.pearfection.init.tags.PearBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.*;

import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HugeLampearFeature implements Feature {

    public static final MapCodec<HugeLampearFeature> CODEC = RecordCodecBuilder.mapCodec((instance) ->
            instance.group(
                            BlockStateProvider.CODEC.fieldOf("stem_provider").forGetter((config) -> config.trunkProviders),
                            BlockStateProvider.CODEC.fieldOf("foliage_provider").forGetter((config) -> config.foliageProviders),
                            BlockStateProvider.CODEC.fieldOf("base_block_provider").forGetter((config) -> config.baseBlockProviders),
                            BlockStateProvider.CODEC.fieldOf("fruit_provider").forGetter((config) -> config.fruitProviders),
                            IntProviders.POSITIVE_CODEC.fieldOf("height_provider").forGetter((config) -> config.height),
                            FloatProviders.codec(0.0f).fieldOf("max_grow_through_hardness").orElse(ConstantFloat.of(1.4f)).forGetter(config -> config.maxGrowThroughHardness),
                            FloatProviders.codec(0f, 1.0f).fieldOf("fruit_spawn_chance").orElse(ConstantFloat.of(0.2f)).forGetter(config -> config.fruitSpawnChance))
                    .apply(instance, HugeLampearFeature::new));
    public final Holder<BlockStateProvider> trunkProviders;
    public final Holder<BlockStateProvider> foliageProviders;
    public final Holder<BlockStateProvider> baseBlockProviders;
    public final Holder<BlockStateProvider> fruitProviders;
    public final FloatProvider maxGrowThroughHardness;
    public final FloatProvider fruitSpawnChance;
    public final IntProvider height;

    public HugeLampearFeature(Holder<BlockStateProvider> trunkProviders, Holder<BlockStateProvider> foliageProviders, Holder<BlockStateProvider> baseBlockProviders, Holder<BlockStateProvider> fruitProviders, IntProvider height, FloatProvider maxGrowThroughHardness, FloatProvider fruitSpawnChance) {
        this.trunkProviders = trunkProviders;
        this.foliageProviders = foliageProviders;
        this.baseBlockProviders = baseBlockProviders;
        this.fruitProviders = fruitProviders;
        this.height = height;
        this.maxGrowThroughHardness = maxGrowThroughHardness;
        this.fruitSpawnChance = fruitSpawnChance;
    }
    public HugeLampearFeature(Holder<BlockStateProvider> trunkProviders, Holder<BlockStateProvider> foliageProviders, Holder<BlockStateProvider> baseBlockProviders, Holder<BlockStateProvider> fruitProviders, IntProvider height) {
        this(trunkProviders, foliageProviders, baseBlockProviders, fruitProviders, height, ConstantFloat.of(1.4f), ConstantFloat.of(0.2f));
    }

    public static boolean isReplaceable(Float growThroughToughness, BlockState state) {
        return state.isAir() || state.is(Blocks.WATER) || (!state.is(PearBlockTags.HUGE_PEAR_CANNOT_REPLACE) && state.getBlock().defaultDestroyTime() <= growThroughToughness);
    }


//    @Override
//    public boolean generate(FeatureContext<HugeLampearFeatureConfig> context) {
//        if (placeStem(context)) {
//            placeBase(context);
//            return true;
//        }
//        return false;
//    }


    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {
        if (placeStem(level, chunkGenerator, random, origin)) {
            placeBase(level, chunkGenerator, random, origin);
            return true;
        }
        return false;
    }

    public void placeBase(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin){
        BlockPos blockPos = origin.above();
        int radius = 1;
        int height = random.nextInt(2, 3);
        BlockStateProvider baseBlock = baseBlockProviders.value();


        Map<Iterable<BlockPos>, BlockState> PLACEMENTS = new HashMap<>();
            /*
                Collect smaller pear layer
             */

        PLACEMENTS.put(BlockPos.betweenClosed(blockPos.offset(-radius, -1, -radius),
                blockPos.offset(radius, -height, radius)), baseBlock.getState(level, random, blockPos));
            /*
                Collect bigger pear layer
             */
        PLACEMENTS.put(BlockPos.betweenClosed(blockPos.offset(-(radius + 1), -height - 1, -(radius + 1)),
                blockPos.offset(radius + 1, -(height * 4), radius + 1)), baseBlock.getState(level, random, blockPos));
                    /*
            Place all collected maps
         */
        PLACEMENTS.forEach((iterator, state) -> {
            for (BlockPos currentPos : iterator) {
                if (isReplaceable(maxGrowThroughHardness.sample(random), level.getBlockState(currentPos))) {
                    level.setBlock(currentPos, state, 2);
                }
            }
        });
    }



    public boolean placeStem(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin){
        BlockPos blockPos = origin.above();
        int stemLengthMultiplier = height.sample(random);
        BlockStateProvider stem = trunkProviders.value();
        if (blockPos.getY() <= level.getMinY() + 1 && blockPos.getY() + stemLengthMultiplier + 1 > level.getMaxY()) {
            return false;
        }

        Direction turnDirection = getRandomHorizontalDirection(random, Direction.UP, Direction.DOWN);




        Map<Iterable<BlockPos>, BlockState> PLACEMENTS = new HashMap<>();



        /*
            Collect stems and place foliage
         */
        PLACEMENTS.put(BlockPos.betweenClosed(blockPos, blockPos.relative(Direction.UP, 2)),
                stem.getState(level, random, blockPos).trySetValue(RotatedPillarBlock.AXIS, Direction.Axis.Y));

        placeFoliage(level, random, blockPos.relative(Direction.UP, 2 + stemLengthMultiplier).relative(turnDirection));
        PLACEMENTS.put(BlockPos.betweenClosed(blockPos.relative(Direction.UP, 2).relative(turnDirection), blockPos.relative(Direction.UP, 2 + stemLengthMultiplier).relative(turnDirection)),
                stem.getState(level, random, blockPos).trySetValue(RotatedPillarBlock.AXIS, Direction.Axis.Y));

        BlockPos newPos = blockPos.relative(Direction.UP, 2 + stemLengthMultiplier).relative(turnDirection);
        placeFoliage(level, random, newPos);
        PLACEMENTS.put(BlockPos.betweenClosed(newPos, newPos.relative(turnDirection, 1 + stemLengthMultiplier)), stem.getState(level, random, blockPos).trySetValue(RotatedPillarBlock.AXIS, turnDirection.getAxis()));

        /*
            Place all collected maps
         */
        PLACEMENTS.forEach((iterator, state) -> {
            for (BlockPos currentPos : iterator) {
                if (isReplaceable(maxGrowThroughHardness.sample(random), level.getBlockState(currentPos))) {
                    level.setBlock(currentPos, state, 2);
                }
            }
        });
        BlockPos localPos = newPos.relative(turnDirection, 2 + stemLengthMultiplier).below();
        if (isReplaceable(maxGrowThroughHardness.sample(random), level.getBlockState(localPos))){
            level.setBlock(localPos, stem.getState(level, random, blockPos).trySetValue(RotatedPillarBlock.AXIS, Direction.Axis.Y), 2);
        }
        placeFoliage(level, random, newPos.relative(turnDirection, 2 + stemLengthMultiplier));

        return true;
    }

    public void placeFoliage(WorldGenLevel level, RandomSource random, BlockPos blockPos){
        int x = random.nextIntBetweenInclusive(1, 2);
        int y = 1;
        int z = random.nextIntBetweenInclusive(1, 2);
        float radius = (float)(x + y + z) * 0.333F + 0.5F;


        for (BlockPos currentBlockPos : BlockPos.betweenClosed(blockPos.offset(-x, -y, -z), blockPos.offset(x, y, z))) {
            /*
                Place leaves
            */
            if (currentBlockPos.distSqr(blockPos) <= (double) (radius * radius) && level.getBlockState(currentBlockPos).isAir()) {
                level.setBlock(currentBlockPos, foliageProviders.value().getState(level, random, currentBlockPos), 2);
            }
        }
        for (BlockPos currentBlockPos : BlockPos.betweenClosed(blockPos.offset(-x, -y, -z).below(), blockPos.offset(x, y, z).below())) {
            if (level.getBlockState(currentBlockPos).isAir() && random.nextFloat() < 0.6f) {
                /*
                    Place leaves
                 */
                level.setBlock(currentBlockPos, foliageProviders.value().getState(level, random, currentBlockPos), 2);

                /*
                    Place fruit
                 */
                if (level.getBlockState(currentBlockPos.below()).isAir() && random.nextFloat() < fruitSpawnChance.sample(random)){
                    level.setBlock(currentBlockPos.below(), fruitProviders.value().getState(level, random, currentBlockPos.below()), 2);
                }
            }
        }
    }

    public static Direction getRandomHorizontalDirection(RandomSource random, Direction... disallowedDirections){
        List<Direction> direction = new ArrayList<>(Direction.stream().toList());
        for (Direction i : disallowedDirections){
            direction.remove(i);
        }
        if (direction.isEmpty()){
            return null;
        }
        return direction.get(random.nextInt(direction.size()));
    }

    @Override
    public MapCodec<? extends Feature> codec() {
        return CODEC;
    }
}