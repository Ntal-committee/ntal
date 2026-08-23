package net.ntal.ntal.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;

public class PhoenixTreeLeavesBlock extends LeavesBlock {

    public PhoenixTreeLeavesBlock(BlockBehaviour.Properties properties) {
        super(0.01F, properties);
    }

    @Override
    public MapCodec<? extends LeavesBlock> codec() {
        return simpleCodec(PhoenixTreeLeavesBlock::new);
    }

    @Override
    protected void spawnFallingLeavesParticle(Level level, BlockPos pos, RandomSource random) {
        // No custom particle is needed for the Phoenix tree leaves.
    }
}
