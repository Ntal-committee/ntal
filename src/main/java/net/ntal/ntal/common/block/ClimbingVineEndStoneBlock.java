package net.ntal.ntal.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;

public class ClimbingVineEndStoneBlock extends Block {

    public static final IntegerProperty GROWTH_COUNT = IntegerProperty.create("growth", 0, 2);
    private static final int SPREAD_INTERVAL_TICKS = 1000;

    public ClimbingVineEndStoneBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(GROWTH_COUNT, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(GROWTH_COUNT);
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        level.scheduleTick(pos, this, SPREAD_INTERVAL_TICKS);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int growth = state.getValue(GROWTH_COUNT);
        if (growth >= 2) {
            level.setBlock(pos, state.setValue(GROWTH_COUNT, 0), 3);
            VoidNettlePlant.growPlantNaturally(level, pos, random);
        } else {
            level.setBlock(pos, state.setValue(GROWTH_COUNT, growth + 1), 3);
        }
        level.scheduleTick(pos, this, SPREAD_INTERVAL_TICKS);
    }

    @Override
    protected InteractionResult useItemOn(
            ItemStack stack,
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            InteractionHand hand,
            BlockHitResult hitResult
    ) {
        if (!stack.is(Items.BONE_MEAL)) {
            return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
        }
        if (level.isClientSide()) {
            return VoidNettlePlant.canBonemeal(level, pos) ? InteractionResult.CONSUME : InteractionResult.PASS;
        }
        if (VoidNettlePlant.bonemealPlant(level, pos, level.getRandom())) {
            stack.shrink(1);
            player.swing(hand);
            return InteractionResult.CONSUME;
        }
        return InteractionResult.PASS;
    }

    @Override
    public void destroy(LevelAccessor level, BlockPos pos, BlockState state) {
        super.destroy(level, pos, state);
        if (level instanceof Level realLevel) {
            VoidNettlePlant.breakStemChain(realLevel, pos);
        }
    }
}
