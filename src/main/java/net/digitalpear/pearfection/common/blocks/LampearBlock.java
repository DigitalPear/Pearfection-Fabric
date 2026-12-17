package net.digitalpear.pearfection.common.blocks;


import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class LampearBlock extends LanternBlock {
    private static final VoxelShape SHAPE_STANDING = Shapes.or(Block.column(4.0F, 6.0F, 9.0F), Block.column(6.0F, 0.0F, 6.0F));

    private static final VoxelShape SHAPE_HANGING = SHAPE_STANDING.move((double)0.0F, (double)0.0625F, (double)0.0F).optimize();

    public LampearBlock(Properties settings) {
        super(settings);
        this.registerDefaultState(this.defaultBlockState().setValue(HANGING, false).setValue(WATERLOGGED, false));
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(HANGING) ? SHAPE_HANGING : SHAPE_STANDING;
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        Direction direction = getConnectedDirection(state).getOpposite();
        return super.canSurvive(state, level, pos) || level.getBlockState(pos.relative(direction)).is(BlockTags.LEAVES);
    }
}
