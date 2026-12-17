package net.digitalpear.pearfection.common.blocks;

import com.mojang.serialization.MapCodec;
import net.digitalpear.pearfection.init.PearBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;


public class CallerySrpoutBlock extends VegetationBlock implements BonemealableBlock {

    protected static final VoxelShape SHAPE = Shapes.create(2.0D, 0.0D, 2.0D, 14.0D, 12.0D, 14.0D);

    public CallerySrpoutBlock(Properties settings) {
        super(settings);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        Vec3 vec3d = state.getOffset(pos);
        return SHAPE.move(vec3d.x, vec3d.y, vec3d.z);
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state, BonemealSource source) {
        return level.getBlockState(pos.above()).isAir();
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state, BonemealSource source) {
        return false;
    }


    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state, BonemealSource source) {
        DoublePlantBlock.placeAt(level, PearBlocks.CALLERY_VINE.defaultBlockState(), pos, 3);
        level.setBlock(pos.below(), Blocks.ROOTED_DIRT.defaultBlockState(), 3);
    }
}
