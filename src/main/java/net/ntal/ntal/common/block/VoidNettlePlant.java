package net.ntal.ntal.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.Direction;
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
        ((ServerLevel) level).levelEvent(null, LevelEvent.PARTICLES_AND_SOUND_PLANT_GROWTH, pos, 0);
        return true;
    }

    public static void growPlantNaturally(Level level, BlockPos pos, RandomSource random) {
        if (level.isClientSide()) {
            return;
        }

        int up = random.nextInt(MAX_ROOT_HEIGHT + 1);
        int down = random.nextInt(MAX_STEM_HEIGHT + 1);

        growRoots(level, pos, up);
        growStems(level, pos, down);
    }

    private static void growRoots(Level level, BlockPos pos, int maxGrowth) {
        BlockPos cursor = pos;
        while (level.getBlockState(cursor).is(ModBlocks.VOID_NETTLE_ROOT.get())) {
            cursor = cursor.above();
        }
        cursor = cursor.above();

        BlockPos previousTop = null;
        if (level.getBlockState(cursor.below()).is(ModBlocks.VOID_NETTLE_ROOT.get())) {
            previousTop = cursor.below();
        }

        BlockPos placed = null;
        for (int i = 0; i < maxGrowth && level.isEmptyBlock(cursor); i++) {
            level.setBlock(
                    cursor,
                    ModBlocks.VOID_NETTLE_ROOT.get().defaultBlockState()
                            .setValue(VoidNettleRootBlock.TOP, false)
                            .setValue(VoidNettleRootBlock.GROWTH, 0),
                    3
            );
            placed = cursor;
            cursor = cursor.above();
        }

        if (placed != null) {
            if (previousTop != null) {
                level.setBlock(previousTop, level.getBlockState(previousTop).setValue(VoidNettleRootBlock.TOP, false), 3);
            }
            level.setBlock(placed, level.getBlockState(placed).setValue(VoidNettleRootBlock.TOP, true), 3);
        }
    }

    private static void growStems(Level level, BlockPos pos, int maxGrowth) {
        BlockPos cursor = pos;
        while (level.getBlockState(cursor).is(ModBlocks.VOID_NETTLE_STEM.get())) {
            cursor = cursor.below();
        }
        cursor = cursor.below();

        BlockPos previousTop = null;
        if (level.getBlockState(cursor.above()).is(ModBlocks.VOID_NETTLE_STEM.get())) {
            previousTop = cursor.above();
        }

        BlockPos placed = null;
        for (int i = 0; i < maxGrowth && level.isEmptyBlock(cursor); i++) {
            level.setBlock(
                    cursor,
                    ModBlocks.VOID_NETTLE_STEM.get().defaultBlockState()
                            .setValue(VoidNettleStemBlock.TOP, false),
                    3
            );
            placed = cursor;
            cursor = cursor.below();
        }

        if (placed != null) {
            if (previousTop != null) {
                level.setBlock(previousTop, level.getBlockState(previousTop).setValue(VoidNettleStemBlock.TOP, false), 3);
            }
            level.setBlock(placed, level.getBlockState(placed).setValue(VoidNettleStemBlock.TOP, true), 3);
        }
    }

    public static void naturalSpread(Level level, BlockPos pos) {
        if (level.isClientSide() || level.getRandom().nextFloat() > 0.35F) {
            return;
        }

        for (Direction direction : Direction.values()) {
            BlockPos neighbor = pos.relative(direction);
            if (level.getBlockState(neighbor).is(Blocks.END_STONE)) {
                level.setBlock(neighbor, ModBlocks.CLIMBING_VINE_END_STONE.get().defaultBlockState(), 3);
                return;
            }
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
