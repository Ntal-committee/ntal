package net.ntal.ntal.init.registry;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.ntal.ntal.NtalMod;
import net.ntal.ntal.common.block.BuddingStemnquartzBlock;
import net.ntal.ntal.common.block.ClimbingVineEndStoneBlock;
import net.ntal.ntal.common.block.StemquartzSandBlock;
import net.ntal.ntal.common.block.VoidNettleRootBlock;
import net.ntal.ntal.common.block.VoidNettleStemBlock;

public class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(NtalMod.MODID);

    private static BlockBehaviour.Properties stone(float hardness, float resistance) {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.STONE)
                .strength(hardness, resistance)
                .sound(SoundType.STONE)
                .requiresCorrectToolForDrops();
    }

    private static BlockBehaviour.Properties denseStone(float hardness, float resistance) {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.DEEPSLATE)
                .strength(hardness, resistance)
                .sound(SoundType.DEEPSLATE)
                .requiresCorrectToolForDrops();
    }

    private static BlockBehaviour.Properties plant() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT)
                .noCollision()
                .instabreak()
                .replaceable();
    }

    private static BlockBehaviour.Properties crystal() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_LIGHT_BLUE)
                .noCollision()
                .strength(1.5F)
                .sound(SoundType.STONE);
    }

    public static final DeferredBlock<ClimbingVineEndStoneBlock> CLIMBING_VINE_END_STONE =
            BLOCKS.registerBlock("climbing_vine_end_stone",
                    ClimbingVineEndStoneBlock::new,
                    () -> stone(3.0F, 9.0F));

    public static final DeferredBlock<VoidNettleRootBlock> VOID_NETTLE_ROOT =
            BLOCKS.registerBlock("void_nettle_root", VoidNettleRootBlock::new, () -> plant());

    public static final DeferredBlock<VoidNettleStemBlock> VOID_NETTLE_STEM =
            BLOCKS.registerBlock("void_nettle_stem", VoidNettleStemBlock::new, () -> plant());

    public static final DeferredBlock<Block> SHALE = BLOCKS.registerSimpleBlock("shale", () -> stone(1.5F, 6.0F));
    public static final DeferredBlock<Block> DENSE_SHALE = BLOCKS.registerSimpleBlock("dense_shale", () -> denseStone(3.0F, 6.0F));

    public static final DeferredBlock<Block> SHALE_NITRE_ORE = BLOCKS.registerSimpleBlock("shale_nitre_ore", () -> stone(3.0F, 3.0F));
    public static final DeferredBlock<Block> DENSE_SHALE_NITRE_ORE = BLOCKS.registerSimpleBlock("dense_shale_nitre_ore", () -> denseStone(4.5F, 3.0F));
    public static final DeferredBlock<Block> SHALE_COAL_ORE = BLOCKS.registerSimpleBlock("shale_coal_ore", () -> stone(3.0F, 3.0F));
    public static final DeferredBlock<Block> DENSE_SHALE_COAL_ORE = BLOCKS.registerSimpleBlock("dense_shale_coal_ore", () -> denseStone(4.5F, 3.0F));
    public static final DeferredBlock<Block> SHALE_IRON_ORE = BLOCKS.registerSimpleBlock("shale_iron_ore", () -> stone(3.0F, 3.0F));
    public static final DeferredBlock<Block> DENSE_SHALE_IRON_ORE = BLOCKS.registerSimpleBlock("dense_shale_iron_ore", () -> denseStone(4.5F, 3.0F));
    public static final DeferredBlock<Block> SHALE_COPPER_ORE = BLOCKS.registerSimpleBlock("shale_copper_ore", () -> stone(3.0F, 3.0F));
    public static final DeferredBlock<Block> DENSE_SHALE_COPPER_ORE = BLOCKS.registerSimpleBlock("dense_shale_copper_ore", () -> denseStone(4.5F, 3.0F));
    public static final DeferredBlock<Block> SHALE_GOLD_ORE = BLOCKS.registerSimpleBlock("shale_gold_ore", () -> stone(3.0F, 3.0F));
    public static final DeferredBlock<Block> DENSE_SHALE_GOLD_ORE = BLOCKS.registerSimpleBlock("dense_shale_gold_ore", () -> denseStone(4.5F, 3.0F));
    public static final DeferredBlock<Block> SHALE_REDSTONE_ORE = BLOCKS.registerSimpleBlock("shale_redstone_ore", () -> stone(3.0F, 3.0F));
    public static final DeferredBlock<Block> DENSE_SHALE_REDSTONE_ORE = BLOCKS.registerSimpleBlock("dense_shale_redstone_ore", () -> denseStone(4.5F, 3.0F));
    public static final DeferredBlock<Block> SHALE_LAPIS_LAZULI_ORE = BLOCKS.registerSimpleBlock("shale_lapis_lazuli_ore", () -> stone(3.0F, 3.0F));
    public static final DeferredBlock<Block> DENSE_SHALE_LAPIS_LAZULI_ORE = BLOCKS.registerSimpleBlock("dense_shale_lapis_lazuli_ore", () -> denseStone(4.5F, 3.0F));
    public static final DeferredBlock<Block> SHALE_DIAMOND_ORE = BLOCKS.registerSimpleBlock("shale_diamond_ore", () -> stone(3.0F, 3.0F));
    public static final DeferredBlock<Block> DENSE_SHALE_DIAMOND_ORE = BLOCKS.registerSimpleBlock("dense_shale_diamond_ore", () -> denseStone(4.5F, 3.0F));
    public static final DeferredBlock<Block> SHALE_EMERALD_ORE = BLOCKS.registerSimpleBlock("shale_emerald_ore", () -> stone(3.0F, 3.0F));
    public static final DeferredBlock<Block> DENSE_SHALE_EMERALD_ORE = BLOCKS.registerSimpleBlock("dense_shale_emerald_ore", () -> denseStone(4.5F, 3.0F));
    public static final DeferredBlock<Block> BLOOD_SILVER_ORE =
            BLOCKS.registerSimpleBlock("blood_silver_ore", () -> stone(3.0F, 3.0F));
    public static final DeferredBlock<Block> DEEPSLATE_BLOOD_SILVER_ORE =
            BLOCKS.registerSimpleBlock("deepslate_blood_silver_ore", () -> deepslate(4.5F, 3.0F));

    public static final DeferredBlock<StemquartzSandBlock> STEMQUARTZ_SAND =
            BLOCKS.registerBlock("stemnquartz_sand",
                    StemquartzSandBlock::new,
                    () -> BlockBehaviour.Properties.of()
                            .mapColor(MapColor.SAND)
                            .strength(0.6F)
                            .sound(SoundType.SAND));

    public static final DeferredBlock<BuddingStemnquartzBlock> BUDDING_STEMQUARTZ =
            BLOCKS.registerBlock("budding_stemnquartz",
                    BuddingStemnquartzBlock::new,
                    () -> BlockBehaviour.Properties.of()
                            .mapColor(MapColor.COLOR_LIGHT_BLUE)
                            .strength(1.5F)
                            .sound(SoundType.STONE)
                            .randomTicks());

    public static final DeferredBlock<AmethystClusterBlock> SMALL_STEMQUARTZ_BUD =
            BLOCKS.registerBlock("small_stemnquartz_bud",
                    props -> new AmethystClusterBlock(3.0F, 4.0F, props),
                    () -> crystal());

    public static final DeferredBlock<AmethystClusterBlock> LARGE_STEMQUARTZ_BUD =
            BLOCKS.registerBlock("large_stemnquartz_bud",
                    props -> new AmethystClusterBlock(5.0F, 3.0F, props),
                    () -> crystal());

    public static final DeferredBlock<AmethystClusterBlock> STEMQUARTZ_BUD =
            BLOCKS.registerBlock("stemnquartz_bud",
                    props -> new AmethystClusterBlock(7.0F, 3.0F, props),
                    () -> crystal());
    private static BlockBehaviour.Properties deepslate(float hardness, float resistance) {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.DEEPSLATE)
                .strength(hardness, resistance)
                .sound(SoundType.DEEPSLATE)
                .requiresCorrectToolForDrops();
    }
}
