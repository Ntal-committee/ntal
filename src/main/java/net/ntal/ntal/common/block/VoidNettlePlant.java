package net.ntal.ntal.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.ntal.ntal.init.registry.ModBlocks;

public final class VoidNettlePlant {

    public static final int MAX_END_STONE_THICKNESS = 3;
    public static final int MAX_ROOT_HEIGHT = 3;
    public static final int MAX_STEM_HEIGHT = 9;
    public static final int CHUNK_NO_SPREAD_THRESHOLD = 50;

    private VoidNettlePlant() {
    }

    public static boolean canBonemeal(LevelReader level, BlockPos pos) {
        var state = level.getBlockState(pos);
        return state.is(ModBlocks.CLIMBING_VINE_END_STONE.get())
                || state.is(ModBlocks.VOID_NETTLE_ROOT.get())
                || state.is(ModBlocks.VOID_NETTLE_STEM.get());
    }

    public static boolean bonemealPlant(Level level, BlockPos pos, RandomSource random) {
        if (level.isClientSide()) {
            return false;
        }
        growPlantNaturally(level, pos, random);
        ((ServerLevel) level).levelEvent(2005, pos, 0);
        return true;
    }

    public static void growPlantNaturally(Level level, BlockPos pos, RandomSource random) {
        if (level.isClientSide()) {
            return;
        }

        int up = random.nextInt(MAX_ROOT_HEIGHT + 1);
        int down = random.nextInt(MAX_STEM_HEIGHT + 1);

        BlockPos cursor = pos.above();
        for (int i = 0; i < up; i++) {
            if (!level.isEmptyBlock(cursor)) {
                break;
            }
            level.setBlock(cursor, ModBlocks.VOID_NETTLE_ROOT.get().defaultBlockState(), 3);
            cursor = cursor.above();
        }

        cursor = pos.below();
        for (int i = 0; i < down; i++) {
            if (!level.isEmptyBlock(cursor)) {
                break;
            }
            level.setBlock(cursor, ModBlocks.VOID_NETTLE_STEM.get().defaultBlockState(), 3);
            cursor = cursor.below();
        }
    }

    public static void breakRootChain(Level level, BlockPos pos) {
        BlockPos cursor = pos;
        for (int i = 0; i < MAX_ROOT_HEIGHT; i++) {
            BlockPos above = cursor.above();
            if (level.getBlockState(above).is(ModBlocks.VOID_NETTLE_ROOT.get())) {
                level.destroyBlock(above, false);
                cursor = above;
            } else {
                break;
            }
        }
    }

    public static void breakStemChain(Level level, BlockPos pos) {
        BlockPos cursor = pos;
        for (int i = 0; i < MAX_STEM_HEIGHT; i++) {
            BlockPos below = cursor.below();
            if (level.getBlockState(below).is(ModBlocks.VOID_NETTLE_STEM.get())) {
                level.destroyBlock(below, false);
                cursor = below;
            } else {
                break;
            }
        }
    }
}
