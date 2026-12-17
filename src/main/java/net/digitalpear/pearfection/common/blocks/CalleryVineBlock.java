package net.digitalpear.pearfection.common.blocks;

import net.digitalpear.pearfection.init.PearFeatures;
import net.digitalpear.pearfection.init.tags.PearBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealSource;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class CalleryVineBlock extends DoublePlantBlock implements BonemealableBlock {
    public ResourceKey<Feature> hugePear;
    public ResourceKey<Feature> enormousPear;
    protected static final VoxelShape TOP = Shapes.box(1.0D, 0.0D, 1.0D, 15.0D, 12.0D, 15.0D);
    protected static final VoxelShape BOTTOM = Shapes.box(1.0D, 0.0D, 1.0D, 15.0D, 16.0D, 15.0D);

    public CalleryVineBlock(ResourceKey<Feature> hugePear, ResourceKey<Feature> enormousPear, BlockBehaviour.Properties settings) {
        super(settings);
        this.hugePear = hugePear;
        this.enormousPear = enormousPear;
    }
    public CalleryVineBlock(ResourceKey<Feature> hugePear, Properties settings) {
        super(settings);
        this.hugePear = hugePear;
        this.enormousPear = hugePear;
    }
    public CalleryVineBlock(Properties settings) {
        super(settings);
        this.hugePear = PearFeatures.HUGE_LAMPEAR;
        this.enormousPear = PearFeatures.ENORMOUS_LAMPEAR;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape SHAPE = state.getValue(HALF) == DoubleBlockHalf.UPPER ? TOP : BOTTOM;
        Vec3 vec3d = state.getOffset(pos);
        return SHAPE.move(vec3d.x, vec3d.y, vec3d.z);
    }

    @Override
    protected boolean canBeReplaced(BlockState state, Fluid fluid) {
        return false;
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        BlockState dirt = level.getBlockState(state.getValue(HALF) == DoubleBlockHalf.UPPER ? pos.below(2) : pos.below());
        if (!level.isClientSide() && dirt.is(PearBlockTags.ENORMOUS_PEAR_GROWABLE_ON)) {
            level.levelEvent(3009, pos, 0);
        }
        super.onPlace(state, level, pos, oldState, movedByPiston);
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state, BonemealSource source) {
        return false;
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state, BonemealSource source) {
        BlockState dirt = level.getBlockState(state.getValue(HALF) == DoubleBlockHalf.UPPER ? pos.below(2) : pos.below());
        return dirt.is(PearBlockTags.PEAR_GROWABLE_ON);
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state, BonemealSource source) {
        if (pos.getY() <= level.getMinY() + 1 && pos.getY() + 4 < level.getMaxY()) {
            return;
        }
        BlockState dirt = level.getBlockState(state.getValue(HALF) == DoubleBlockHalf.UPPER ? pos.below(2) : pos.below());
        boolean hasSpaceForEnormous = true;

        BlockPos startingPos = state.getValue(HALF) == DoubleBlockHalf.UPPER ? pos.below() : pos;
        level.setBlock(startingPos, Blocks.AIR.defaultBlockState(), 1);
        level.setBlock(startingPos.above(), Blocks.AIR.defaultBlockState(), 1);

        for (BlockPos pos1 : BlockPos.betweenClosed(pos, pos.offset(1, 10, 1))) {
            if ((level.getBlockState(pos1).is(PearBlockTags.HUGE_PEAR_CANNOT_REPLACE) || level.getBlockState(pos1).getBlock().defaultDestroyTime() >= 1.5 || !level.getFluidState(pos1).is(Fluids.EMPTY))){
                hasSpaceForEnormous = false;
                break;
            }
        }
        if (hasSpaceForEnormous && dirt.is(PearBlockTags.ENORMOUS_PEAR_GROWABLE_ON)){
            generateIt(enormousPear, level, startingPos, random);
        }
        else{
            generateIt(hugePear, level, startingPos, random);
        }
    }
    public void generateIt(final ResourceKey<Feature> featureResourceKey,final ServerLevel level, final BlockPos startingPos, final RandomSource random) {
        level.registryAccess().lookup(Registries.FEATURE).flatMap((registry) ->
                registry.get(featureResourceKey)).ifPresent((reference) ->
                reference.value().place(level, level.getChunkSource().getGenerator(), random, startingPos));
    }
}