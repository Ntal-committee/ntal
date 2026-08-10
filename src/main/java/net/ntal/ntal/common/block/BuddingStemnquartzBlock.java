package net.ntal.ntal.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.ntal.ntal.init.registry.ModBlocks;

public class BuddingStemnquartzBlock extends Block {

    public static final int GROWTH_CHANCE = 5;
    private static final Direction[] DIRECTIONS = Direction.values();

    public BuddingStemnquartzBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (random.nextInt(GROWTH_CHANCE) != 0) {
            return;
        }

        Direction direction = DIRECTIONS[random.nextInt(DIRECTIONS.length)];
        BlockPos target = pos.relative(direction);
        BlockState current = level.getBlockState(target);
        Block nextBlock = null;

        if (canClusterGrowAtState(current)) {
            nextBlock = ModBlocks.SMALL_STEMQUARTZ_BUD.get();
        } else if (current.is(ModBlocks.SMALL_STEMQUARTZ_BUD.get())
                && current.getValue(AmethystClusterBlock.FACING) == direction) {
            nextBlock = ModBlocks.LARGE_STEMQUARTZ_BUD.get();
        } else if (current.is(ModBlocks.LARGE_STEMQUARTZ_BUD.get())
                && current.getValue(AmethystClusterBlock.FACING) == direction) {
            nextBlock = ModBlocks.STEMQUARTZ_BUD.get();
        }

        if (nextBlock != null) {
            BlockState next = nextBlock.defaultBlockState()
                    .setValue(AmethystClusterBlock.FACING, direction)
                    .setValue(AmethystClusterBlock.WATERLOGGED, current.getFluidState().is(Fluids.WATER));
            level.setBlockAndUpdate(target, next);
        }
    }

    public static boolean canClusterGrowAtState(BlockState state) {
        return state.isAir()
                || (state.getFluidState().is(Fluids.WATER) && state.getFluidState().isSource());
    }
}
