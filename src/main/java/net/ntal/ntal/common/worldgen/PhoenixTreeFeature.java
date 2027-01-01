package net.ntal.ntal.common.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.ntal.ntal.init.registry.ModBlocks;

/**
 * 青桐树：树干 5~8 格高的竖直青桐原木，顶部为球状树冠，
 * 树冠由青桐树叶与开花青桐树叶混合组成。
 */
public class PhoenixTreeFeature extends Feature<NoneFeatureConfiguration> {

    private static final int MIN_TRUNK_HEIGHT = 5;
    private static final int MAX_TRUNK_HEIGHT = 8;
    private static final double CANOPY_RADIUS = 2.6D;
    private static final float FLOWERING_LEAF_CHANCE = 0.3F;

    public PhoenixTreeFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();
        int height = MIN_TRUNK_HEIGHT + random.nextInt(MAX_TRUNK_HEIGHT - MIN_TRUNK_HEIGHT + 1);

        // 树冠会在树干顶端再向上延伸 2 格
        if (origin.getY() + height + 2 > level.getMaxY()) {
            return false;
        }

        // 树干必须没有阻挡
        for (int i = 0; i < height; i++) {
            if (!TreeFeature.validTreePos(level, origin.above(i))) {
                return false;
            }
        }

        // 放置树干
        BlockState log = ModBlocks.PHOENIX_TREE_LOG.get().defaultBlockState()
                .setValue(RotatedPillarBlock.AXIS, Direction.Axis.Y);
        for (int i = 0; i < height; i++) {
            this.setBlock(level, origin.above(i), log);
        }

        // 放置球状树冠
        BlockState normalLeaves = ModBlocks.PHOENIX_TREE_LEAVES.get().defaultBlockState()
                .setValue(LeavesBlock.PERSISTENT, false);
        BlockState floweringLeaves = ModBlocks.FLOWERING_PHOENIX_TREE_LEAVES.get().defaultBlockState()
                .setValue(LeavesBlock.PERSISTENT, false);

        BlockPos center = origin.above(height - 1);
        int radius = (int) Math.floor(CANOPY_RADIUS);
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                for (int dy = -radius; dy <= radius; dy++) {
                    if (dx * dx + dy * dy + dz * dz > CANOPY_RADIUS * CANOPY_RADIUS) {
                        continue;
                    }
                    BlockPos pos = center.offset(dx, dy, dz);
                    // 树干位置保持为原木
                    if (pos.getX() == origin.getX() && pos.getZ() == origin.getZ()
                            && pos.getY() >= origin.getY() && pos.getY() < origin.getY() + height) {
                        continue;
                    }
                    // 只替换可被树替换的方块或已有树叶
                    if (!TreeFeature.validTreePos(level, pos) && !TreeFeature.isAirOrLeaves(level, pos)) {
                        continue;
                    }
                    BlockState leaves = random.nextFloat() < FLOWERING_LEAF_CHANCE ? floweringLeaves : normalLeaves;
                    this.setBlock(level, pos, leaves.setValue(LeavesBlock.DISTANCE, 1));
                }
            }
        }
        return true;
    }
}
