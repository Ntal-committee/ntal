package net.ntal.ntal.init.registry;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.CeilingHangingSignBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.MagmaBlock;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.ShelfBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.WallHangingSignBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.ntal.ntal.NtalMod;
import net.ntal.ntal.common.block.BuddingStemnquartzBlock;
import net.ntal.ntal.common.block.ClimbingVineEndStoneBlock;
import net.ntal.ntal.common.block.StemquartzSandBlock;
import net.ntal.ntal.common.block.TemperedGlassBlock;
import net.ntal.ntal.common.block.TraceFossilBlock;
import net.ntal.ntal.common.block.VoidNettleRootBlock;
import net.ntal.ntal.common.block.VoidNettleStemBlock;
import net.ntal.ntal.common.block.PhoenixTreeLeavesBlock;

import java.util.function.Supplier;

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
    public static final DeferredBlock<Block> GRIMY_LEAD_ORE =
            BLOCKS.registerSimpleBlock("grimy_lead_ore", () -> stone(3.0F, 3.0F));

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

    public static final DeferredBlock<Block> TOUGHNESS_BILLET =
            BLOCKS.registerSimpleBlock("toughness_billet",
                    () -> BlockBehaviour.Properties.of()
                            .mapColor(MapColor.COLOR_GRAY)
                            .strength(2.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops());

    public static final DeferredBlock<Block> TOUGHNESS_SAND_BLOCK =
            BLOCKS.registerSimpleBlock("toughness_sand_block",
                    () -> BlockBehaviour.Properties.of()
                            .mapColor(MapColor.SAND)
                            .strength(0.5F)
                            .sound(SoundType.SAND));

    public static final DeferredBlock<MagmaBlock> SLAG_BLOCK =
            BLOCKS.registerBlock("slag_block",
                    MagmaBlock::new,
                    () -> BlockBehaviour.Properties.of()
                            .mapColor(MapColor.COLOR_BLACK)
                            .strength(0.5F)
                            .sound(SoundType.STONE)
                            .lightLevel(state -> 3));

    public static final DeferredBlock<Block> POLISHED_SHALE =
            BLOCKS.registerSimpleBlock("polished_shale", () -> stone(1.5F, 6.0F));
    public static final DeferredBlock<Block> SHALE_BRICKS =
            BLOCKS.registerSimpleBlock("shale_bricks", () -> stone(1.5F, 6.0F));
    public static final DeferredBlock<Block> CHISELED_SHALE_BRICKS =
            BLOCKS.registerSimpleBlock("chiseled_shale_bircks", () -> stone(1.5F, 6.0F));

    public static final DeferredBlock<Block> POLISHED_DENSE_SHALE =
            BLOCKS.registerSimpleBlock("polished_dense_shale", () -> denseStone(3.0F, 6.0F));
    public static final DeferredBlock<Block> DENSE_SHALE_BRICKS =
            BLOCKS.registerSimpleBlock("dense_shale_bircks", () -> denseStone(3.0F, 6.0F));
    public static final DeferredBlock<Block> CHISELED_DENSE_SHALE_BRICKS =
            BLOCKS.registerSimpleBlock("chiseled_dense_shale_bircks", () -> denseStone(3.0F, 6.0F));

    public static final DeferredBlock<TraceFossilBlock> TRACE_FOSSIL =
            BLOCKS.registerBlock("trace_fossil",
                    TraceFossilBlock::new,
                    () -> BlockBehaviour.Properties.of()
                            .mapColor(MapColor.SAND)
                            .strength(0.25F)
                            .sound(SoundType.SUSPICIOUS_SAND)
                            .pushReaction(PushReaction.DESTROY));

    public static final DeferredBlock<TemperedGlassBlock> TEMPERED_GLASS =
            BLOCKS.registerBlock("tempered_glass",
                    TemperedGlassBlock::new,
                    () -> BlockBehaviour.Properties.of()
                            .mapColor(MapColor.COLOR_LIGHT_BLUE)
                            .strength(30.0F, 1.2F)
                            .requiresCorrectToolForDrops()
                            .noOcclusion()
                            .sound(SoundType.GLASS));

    // C19-C26: Phoenix tree wood set.
    public static final DeferredBlock<RotatedPillarBlock> PHOENIX_TREE_LOG =
            BLOCKS.registerBlock("phoenix_tree_log", RotatedPillarBlock::new, ModBlocks::wood);
    public static final DeferredBlock<RotatedPillarBlock> STRIPPED_PHOENIX_TREE_LOG =
            BLOCKS.registerBlock("stripped_phoenix_tree_log", RotatedPillarBlock::new, ModBlocks::wood);
    public static final DeferredBlock<RotatedPillarBlock> PHOENIX_TREE_WOOD =
            BLOCKS.registerBlock("phoenix_tree_wood", RotatedPillarBlock::new, ModBlocks::wood);
    public static final DeferredBlock<RotatedPillarBlock> STRIPPED_PHOENIX_TREE_WOOD =
            BLOCKS.registerBlock("stripped_phoenix_tree_wood", RotatedPillarBlock::new, ModBlocks::wood);
    public static final DeferredBlock<Block> PHOENIX_TREE_PLANKS =
            BLOCKS.registerSimpleBlock("phoenix_tree_planks", ModBlocks::wood);
    public static final DeferredBlock<LeavesBlock> PHOENIX_TREE_LEAVES =
            BLOCKS.registerBlock("phoenix_tree_leaves", PhoenixTreeLeavesBlock::new, ModBlocks::leaves);
    public static final DeferredBlock<LeavesBlock> FLOWERING_PHOENIX_TREE_LEAVES =
            BLOCKS.registerBlock("flowering_phoenix_tree_leaves", PhoenixTreeLeavesBlock::new, ModBlocks::leaves);
    public static final DeferredBlock<SaplingBlock> PHOENIX_SAPLING =
            BLOCKS.registerBlock("phoenix_sapling", props -> new SaplingBlock(TreeGrower.OAK, props), ModBlocks::sapling);
    public static final DeferredBlock<DoorBlock> PHOENIX_TREE_DOOR =
            BLOCKS.registerBlock("phoenix_tree_door", props -> new DoorBlock(BlockSetType.OAK, props), ModBlocks::wood);
    public static final DeferredBlock<TrapDoorBlock> PHOENIX_TREE_TRAPDOOR =
            BLOCKS.registerBlock("phoenix_tree_trapdoor", props -> new TrapDoorBlock(BlockSetType.OAK, props), ModBlocks::wood);
    public static final DeferredBlock<FenceBlock> PHOENIX_TREE_FENCE =
            BLOCKS.registerBlock("phoenix_tree_fence", FenceBlock::new, ModBlocks::wood);
    public static final DeferredBlock<FenceGateBlock> PHOENIX_TREE_FENCE_GATE =
            BLOCKS.registerBlock("phoenix_tree_fence_gate", props -> new FenceGateBlock(WoodType.OAK, props), ModBlocks::wood);
    public static final DeferredBlock<ButtonBlock> PHOENIX_TREE_BUTTON =
            BLOCKS.registerBlock("phoenix_tree_button", props -> new ButtonBlock(BlockSetType.OAK, 30, props), ModBlocks::wood);
    public static final DeferredBlock<PressurePlateBlock> PHOENIX_TREE_PRESSURE_PLATE =
            BLOCKS.registerBlock("phoenix_tree_pressure_plate", props -> new PressurePlateBlock(BlockSetType.OAK, props), ModBlocks::wood);
    public static final DeferredBlock<StairBlock> PHOENIX_TREE_STAIRS =
            stairs("phoenix_tree_stairs", PHOENIX_TREE_PLANKS, ModBlocks::wood);
    public static final DeferredBlock<SlabBlock> PHOENIX_TREE_SLAB =
            slab("phoenix_tree_slab", ModBlocks::wood);
    public static final DeferredBlock<StandingSignBlock> PHOENIX_TREE_SIGN =
            BLOCKS.registerBlock("phoenix_tree_sign",
                    props -> new StandingSignBlock(ModWoodTypes.PHOENIX_TREE, props), ModBlocks::woodSign);
    public static final DeferredBlock<WallSignBlock> PHOENIX_TREE_WALL_SIGN =
            BLOCKS.registerBlock("phoenix_tree_wall_sign",
                    props -> new WallSignBlock(ModWoodTypes.PHOENIX_TREE, props), ModBlocks::woodSign);
    public static final DeferredBlock<CeilingHangingSignBlock> PHOENIX_TREE_HANGING_SIGN =
            BLOCKS.registerBlock("phoenix_tree_hanging_sign",
                    props -> new CeilingHangingSignBlock(ModWoodTypes.PHOENIX_TREE, props), ModBlocks::hangingSign);
    public static final DeferredBlock<WallHangingSignBlock> PHOENIX_TREE_WALL_HANGING_SIGN =
            BLOCKS.registerBlock("phoenix_tree_wall_hanging_sign",
                    props -> new WallHangingSignBlock(ModWoodTypes.PHOENIX_TREE, props), ModBlocks::hangingSign);
    public static final DeferredBlock<ShelfBlock> PHOENIX_TREE_SHELF =
            BLOCKS.registerBlock("phoenix_tree_shelf", ShelfBlock::new, ModBlocks::shelf);

    public static final DeferredBlock<StairBlock> SHALE_STAIRS =
            stairs("shale_stairs", SHALE, () -> stone(1.5F, 6.0F));
    public static final DeferredBlock<SlabBlock> SHALE_SLAB =
            slab("shale_slab", () -> stone(1.5F, 6.0F));
    public static final DeferredBlock<WallBlock> SHALE_WALL =
            wall("shale_wall", () -> stone(1.5F, 6.0F));

    public static final DeferredBlock<StairBlock> POLISHED_SHALE_STAIRS =
            stairs("polished_shale_stairs", POLISHED_SHALE, () -> stone(1.5F, 6.0F));
    public static final DeferredBlock<SlabBlock> POLISHED_SHALE_SLAB =
            slab("polished_shale_slab", () -> stone(1.5F, 6.0F));
    public static final DeferredBlock<WallBlock> POLISHED_SHALE_WALL =
            wall("polished_shale_wall", () -> stone(1.5F, 6.0F));

    public static final DeferredBlock<StairBlock> SHALE_BRICKS_STAIRS =
            stairs("shale_bricks_stairs", SHALE_BRICKS, () -> stone(1.5F, 6.0F));
    public static final DeferredBlock<SlabBlock> SHALE_BRICKS_SLAB =
            slab("shale_bricks_slab", () -> stone(1.5F, 6.0F));
    public static final DeferredBlock<WallBlock> SHALE_BRICKS_WALL =
            wall("shale_bricks_wall", () -> stone(1.5F, 6.0F));

    public static final DeferredBlock<StairBlock> CHISELED_SHALE_BRICKS_STAIRS =
            stairs("chiseled_shale_bircks_stairs", CHISELED_SHALE_BRICKS, () -> stone(1.5F, 6.0F));
    public static final DeferredBlock<SlabBlock> CHISELED_SHALE_BRICKS_SLAB =
            slab("chiseled_shale_bircks_slab", () -> stone(1.5F, 6.0F));
    public static final DeferredBlock<WallBlock> CHISELED_SHALE_BRICKS_WALL =
            wall("chiseled_shale_bircks_wall", () -> stone(1.5F, 6.0F));

    public static final DeferredBlock<StairBlock> DENSE_SHALE_STAIRS =
            stairs("dense_shale_stairs", DENSE_SHALE, () -> denseStone(3.0F, 6.0F));
    public static final DeferredBlock<SlabBlock> DENSE_SHALE_SLAB =
            slab("dense_shale_slab", () -> denseStone(3.0F, 6.0F));
    public static final DeferredBlock<WallBlock> DENSE_SHALE_WALL =
            wall("dense_shale_wall", () -> denseStone(3.0F, 6.0F));

    public static final DeferredBlock<StairBlock> POLISHED_DENSE_SHALE_STAIRS =
            stairs("polished_dense_shale_stairs", POLISHED_DENSE_SHALE, () -> denseStone(3.0F, 6.0F));
    public static final DeferredBlock<SlabBlock> POLISHED_DENSE_SHALE_SLAB =
            slab("polished_dense_shale_slab", () -> denseStone(3.0F, 6.0F));
    public static final DeferredBlock<WallBlock> POLISHED_DENSE_SHALE_WALL =
            wall("polished_dense_shale_wall", () -> denseStone(3.0F, 6.0F));

    public static final DeferredBlock<StairBlock> DENSE_SHALE_BRICKS_STAIRS =
            stairs("dense_shale_bircks_stairs", DENSE_SHALE_BRICKS, () -> denseStone(3.0F, 6.0F));
    public static final DeferredBlock<SlabBlock> DENSE_SHALE_BRICKS_SLAB =
            slab("dense_shale_bircks_slab", () -> denseStone(3.0F, 6.0F));
    public static final DeferredBlock<WallBlock> DENSE_SHALE_BRICKS_WALL =
            wall("dense_shale_bircks_wall", () -> denseStone(3.0F, 6.0F));

    public static final DeferredBlock<StairBlock> CHISELED_DENSE_SHALE_BRICKS_STAIRS =
            stairs("chiseled_dense_shale_bircks_stairs", CHISELED_DENSE_SHALE_BRICKS, () -> denseStone(3.0F, 6.0F));
    public static final DeferredBlock<SlabBlock> CHISELED_DENSE_SHALE_BRICKS_SLAB =
            slab("chiseled_dense_shale_bircks_slab", () -> denseStone(3.0F, 6.0F));
    public static final DeferredBlock<WallBlock> CHISELED_DENSE_SHALE_BRICKS_WALL =
            wall("chiseled_dense_shale_bircks_wall", () -> denseStone(3.0F, 6.0F));

    private static DeferredBlock<StairBlock> stairs(String name, DeferredBlock<? extends Block> base, Supplier<BlockBehaviour.Properties> properties) {
        return BLOCKS.registerBlock(name, props -> new StairBlock(base.get().defaultBlockState(), props), properties);
    }

    private static DeferredBlock<SlabBlock> slab(String name, Supplier<BlockBehaviour.Properties> properties) {
        return BLOCKS.registerBlock(name, SlabBlock::new, properties);
    }

    private static DeferredBlock<WallBlock> wall(String name, Supplier<BlockBehaviour.Properties> properties) {
        return BLOCKS.registerBlock(name, WallBlock::new, properties);
    }

    private static BlockBehaviour.Properties deepslate(float hardness, float resistance) {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.DEEPSLATE)
                .strength(hardness, resistance)
                .sound(SoundType.DEEPSLATE)
                .requiresCorrectToolForDrops();
    }

    private static BlockBehaviour.Properties wood() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.WOOD)
                .strength(2.0F)
                .sound(SoundType.WOOD);
    }

    private static BlockBehaviour.Properties woodSign() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.WOOD)
                .forceSolidOn()
                .instrument(NoteBlockInstrument.BASS)
                .noCollision()
                .strength(1.0F)
                .ignitedByLava();
    }

    private static BlockBehaviour.Properties hangingSign() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.WOOD)
                .forceSolidOn()
                .instrument(NoteBlockInstrument.BASS)
                .noCollision()
                .strength(1.0F)
                .ignitedByLava();
    }

    private static BlockBehaviour.Properties shelf() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.WOOD)
                .instrument(NoteBlockInstrument.BASS)
                .sound(SoundType.SHELF)
                .ignitedByLava()
                .strength(2.0F, 3.0F);
    }

    private static BlockBehaviour.Properties leaves() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT)
                .strength(0.2F)
                .sound(SoundType.GRASS)
                .noOcclusion()
                .randomTicks();
    }

    private static BlockBehaviour.Properties sapling() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT)
                .noCollision()
                .randomTicks()
                .instabreak()
                .sound(SoundType.GRASS);
    }
}
