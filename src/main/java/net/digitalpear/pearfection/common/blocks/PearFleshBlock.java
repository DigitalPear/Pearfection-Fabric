package net.digitalpear.pearfection.common.blocks;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HugeMushroomBlock;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

import java.util.Map;

public class PearFleshBlock extends HugeMushroomBlock {
    public PearFleshBlock(Properties settings) {
        super(settings);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        Map<Direction, BooleanProperty> PROPERTIES = Map.of(
                Direction.DOWN, PipeBlock.DOWN,
                Direction.UP, PipeBlock.UP,
                Direction.NORTH, PipeBlock.NORTH,
                Direction.SOUTH, PipeBlock.SOUTH,
                Direction.EAST, PipeBlock.EAST,
                Direction.WEST, PipeBlock.WEST
        );
        if (stack.is(ItemTags.AXES) && state.getValue(PROPERTIES.get(hitResult.getDirection()))){
            level.setBlock(pos, state.setValue(PROPERTIES.get(hitResult.getDirection()), false), 3);
            player.swing(hand, SwingAnimation.DEFAULT, true);
            stack.hurtAndBreak(1, player, hand.asEquipmentSlot());
            level.playSound(player, pos, SoundEvents.AXE_STRIP, SoundSource.BLOCKS);
            return InteractionResult.SUCCESS;
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
    }
}
