package net.digitalpear.pearfection.common.features;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.*;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EnormousLampearFeature implements Feature {
    public Direction branchDisallowedDirection = Direction.UP;

    public static final MapCodec<EnormousLampearFeature> CODEC = RecordCodecBuilder.mapCodec((instance) ->
            instance.group(
                            BlockStateProvider.CODEC.fieldOf("stem_provider").forGetter((config) -> config.trunkProviders),
                            BlockStateProvider.CODEC.fieldOf("foliage_provider").forGetter((config) -> config.foliageProviders),
                            BlockStateProvider.CODEC.fieldOf("base_block_provider").forGetter((config) -> config.baseBlockProviders),
                            BlockStateProvider.CODEC.fieldOf("fruit_provider").forGetter((config) -> config.fruitProviders),
                            IntProviders.POSITIVE_CODEC.fieldOf("height_provider").forGetter((config) -> config.height),
                            FloatProviders.codec(0.0f).fieldOf("max_grow_through_hardness").orElse(ConstantFloat.of(1.4f)).forGetter(config -> config.maxGrowThroughHardness),
                            FloatProviders.codec(0f, 1.0f).fieldOf("fruit_spawn_chance").orElse(ConstantFloat.of(0.2f)).forGetter(config -> config.fruitSpawnChance))
                    .apply(instance, EnormousLampearFeature::new));
    public final Holder<BlockStateProvider> trunkProviders;
    public final Holder<BlockStateProvider> foliageProviders;
    public final Holder<BlockStateProvider> baseBlockProviders;
    public final Holder<BlockStateProvider> fruitProviders;
    public final FloatProvider maxGrowThroughHardness;
    public final FloatProvider fruitSpawnChance;
    public final IntProvider height;

    public EnormousLampearFeature(Holder<BlockStateProvider> trunkProviders, Holder<BlockStateProvider> foliageProviders, Holder<BlockStateProvider> baseBlockProviders, Holder<BlockStateProvider> fruitProviders, IntProvider height, FloatProvider maxGrowThroughHardness, FloatProvider fruitSpawnChance) {
        this.trunkProviders = trunkProviders;
        this.foliageProviders = foliageProviders;
        this.baseBlockProviders = baseBlockProviders;
        this.fruitProviders = fruitProviders;
        this.height = height;
        this.maxGrowThroughHardness = maxGrowThroughHardness;
        this.fruitSpawnChance = fruitSpawnChance;
    }
    public EnormousLampearFeature(Holder<BlockStateProvider> trunkProviders, Holder<BlockStateProvider> foliageProviders, Holder<BlockStateProvider> baseBlockProviders, Holder<BlockStateProvider> fruitProviders, IntProvider height) {
        this(trunkProviders, foliageProviders, baseBlockProviders, fruitProviders, height, ConstantFloat.of(1.4f), ConstantFloat.of(0.2f));
    }

    @Override
    public MapCodec<? extends Feature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos blockPos) {
        BlockPos origin = blockPos.above();

        int baseMaxY = height.sample(random);
        int maxY = origin.getY() < (level.getMaxY() - baseMaxY) ? baseMaxY : level.getMaxY() - origin.getY() - baseMaxY/2;
        int height = random.nextIntBetweenInclusive(maxY/2, maxY);
        int branchChance = 5;
        int foliageChance = 5;

        if (!(origin.getY() > level.getMinY() + 4) && !(origin.getY() < level.getMaxY() - baseMaxY)){
            return false;
        }

        BlockPos currentPos = origin;
        Direction leanDirection = HugeLampearFeature.getRandomHorizontalDirection(random, Direction.UP, Direction.DOWN);

        Map<BlockPos, BlockState> placements = new HashMap<>();
        BlockPos.betweenClosed(origin, origin.offset(1, height/2, 1)).forEach(pos -> {
            if (HugeLampearFeature.isReplaceable(maxGrowThroughHardness.sample(random), level.getBlockState(pos))){
                placements.put(pos, trunkProviders.value().getState(level, random, pos));
            }
        });
        /*
            Place Trunk
         */
        for (int i = 0; i < height/2; i++){
            placeTrunkLayer(Direction.NORTH, Direction.Axis.Y, currentPos, level, random, origin, branchChance, height);

            if (currentPos.getY() > origin.getY() + height/4 && random.nextInt(100) < foliageChance){
                currentPos = currentPos.relative(leanDirection);
                if (random.nextBoolean()){
                    placeFoliage(level, random, currentPos.above(), 1, 1);
                }
            }
            else{
                currentPos = currentPos.above();
            }
        }
        placeFoliage(level, random, currentPos.above(), 2, 3);
        for (int i = 0; i < height/2; i++){
            placeTrunkLayer(Direction.UP, leanDirection.getAxis(), currentPos, level, random, origin, branchChance, height);


            if (random.nextInt(100) < 15){
                currentPos = currentPos.above();
                if (random.nextBoolean()){
                    placeFoliage(level, random, currentPos.above(), 1, 1);
                }
            }
            else{
                currentPos = currentPos.relative(leanDirection);
            }
        }
        currentPos = currentPos.relative(leanDirection);
        placeFoliage(level, random, currentPos, 1, 2);
//        for (BlockPos pos : BlockPos.betweenClosed(currentPos.add(0, -2, 0), currentPos.add(1, -2, 1))) {
//            placeBlock(config, world, pos, config.trunkProviders.get(random, pos));
//        }
        placeTrunkLayer(Direction.NORTH, Direction.Axis.Y, currentPos, level, random, origin, branchChance, height);

        placeFoliage(level, random, currentPos.above(), 2, 3);


        /*
            Place Base
         */
        for (BlockPos pos : BlockPos.betweenClosed(origin.offset(-2, -1, -2), origin.offset(2, -2, 2))) {
            placeBlock(level, random, pos, baseBlockProviders.value().getState(level, random, pos));
        }
        for (BlockPos pos : BlockPos.betweenClosed(origin.offset(-3, -3, -3), origin.offset(3, -7, 3))) {
            placeBlock(level, random, pos, baseBlockProviders.value().getState(level, random, pos));
        }
        return true;
    }


    public void placeTrunkLayer(Direction baseDirection, Direction.Axis rotationAxis, BlockPos currentPos, WorldGenLevel level, RandomSource random, BlockPos origin, int branchChance, int height){

        List<Direction> directions = List.of(
                baseDirection,
                baseDirection.getClockWise(rotationAxis),
                baseDirection.getClockWise(rotationAxis).getClockWise(rotationAxis),
                baseDirection.getClockWise(rotationAxis).getClockWise(rotationAxis).getClockWise(rotationAxis)
        );
        BlockState state = trunkProviders.value().getState(level, random, currentPos).trySetValue(RotatedPillarBlock.AXIS, rotationAxis);
        placeBlock(level, random, currentPos, state);
        for (Direction direction1 : directions) {
            BlockPos pos = currentPos.relative(direction1);
            placeBlock(level, random, pos, state);

            if (currentPos.getY() > origin.getY() + height/4 && random.nextInt(100) < branchChance){
                placeBranch(level, pos, random);
            }
        }
    }


    public void placeBlock(WorldGenLevel world, RandomSource random, BlockPos pos, Holder<BlockStateProvider> holder){
        placeBlock(world, random, pos, holder.value().getState(world, random, pos));
    }
    public void placeBlock(WorldGenLevel world, RandomSource random, BlockPos pos, BlockState state){
        if (HugeLampearFeature.isReplaceable(maxGrowThroughHardness.sample(random), world.getBlockState(pos))){
            world.setBlock(pos, state, 3);
        }
    }
    public void placeBranch(WorldGenLevel level, BlockPos pos, RandomSource random){
        Direction direction = HugeLampearFeature.getRandomHorizontalDirection(random, Direction.UP, Direction.DOWN, branchDisallowedDirection);
        BlockPos currentPos = pos;
        UniformInt branchLength = UniformInt.of(3, 6);

        for (int i = 0; i < branchLength.sample(random); i++){
            placeBlock(level, random, currentPos, trunkProviders.value().getState(level, random, currentPos).trySetValue(RotatedPillarBlock.AXIS, direction.getAxis()));
            if (random.nextFloat() < 0.3){
                currentPos = currentPos.above();
                placeBlock(level, random, currentPos, trunkProviders.value().getState(level, random, currentPos).trySetValue(RotatedPillarBlock.AXIS, direction.getAxis()));
            }
            currentPos = currentPos.relative(direction);
        }
        placeBigPear(level, random, currentPos.below());
    }

    public void placeBigPear(WorldGenLevel world, RandomSource random, BlockPos pos){
        placeBlock(world, random, pos, trunkProviders);
        placeFoliage(world, random, pos, 1, 1);
        placeBlock(world, random, pos.below(), baseBlockProviders);

        for (BlockPos pos1 : BlockPos.betweenClosed(pos.below(1).offset(-1, 0, -1), pos.below(2).offset(1, 0, 1))) {
            placeBlock(world, random, pos1, baseBlockProviders);
        }
    }
    public void placeLeaf(WorldGenLevel world, RandomSource random, BlockPos pos){
        placeBlock(world, random, pos, foliageProviders.value().getState(world, random, pos));
    }

    public void placeFoliage(WorldGenLevel world, RandomSource random, BlockPos blockPos, int min, int max){
        int width = random.nextIntBetweenInclusive(min, max);
        int y = 1;
        float radius = (float)(width + y + width) * 0.333F + 0.5F;


        for (BlockPos currentBlockPos : BlockPos.betweenClosed(blockPos.offset(-width, -y, -width), blockPos.offset(width, y, width))) {
            /*
                Place leaves
            */
            if (currentBlockPos.distSqr(blockPos) <= (double) (radius * radius) && world.getBlockState(currentBlockPos).isAir()) {
                placeLeaf(world, random, currentBlockPos);
            }
        }
        for (BlockPos currentBlockPos : BlockPos.betweenClosed(blockPos.offset(-width, -y, -width).below(), blockPos.offset(width, y, width).below())) {
            if (world.getBlockState(currentBlockPos).isAir() && random.nextFloat() < 0.6f) {
                /*
                    Place leaves
                 */
                placeLeaf(world, random, currentBlockPos);

                /*
                    Place fruit
                 */
                if (random.nextFloat() < 0.4){
                    for (int i = 0; i < random.nextInt(3); i++){
                        if (world.getBlockState(currentBlockPos.below(i)).isAir()){
                            currentBlockPos = currentBlockPos.below(i);
                            placeLeaf(world, random, currentBlockPos);
                        }
                    }
                }
                if (random.nextFloat() < fruitSpawnChance.sample(random)){
                    placeLeaf(world, random, currentBlockPos.below());
                }
            }
        }
    }
}