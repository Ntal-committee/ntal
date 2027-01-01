package net.ntal.ntal.init.registry;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.HangingSignItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SignItem;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.ntal.ntal.NtalMod;

public class ModBlockItems {

    public static final DeferredRegister.Items BLOCK_ITEMS =
            DeferredRegister.createItems(NtalMod.MODID);

    public static final DeferredItem<BlockItem> CLIMBING_VINE_END_STONE =
            BLOCK_ITEMS.registerSimpleBlockItem("climbing_vine_end_stone", ModBlocks.CLIMBING_VINE_END_STONE::get);
    public static final DeferredItem<BlockItem> VOID_NETTLE_ROOT =
            BLOCK_ITEMS.registerSimpleBlockItem("void_nettle_root", ModBlocks.VOID_NETTLE_ROOT::get);
    public static final DeferredItem<BlockItem> VOID_NETTLE_STEM =
            BLOCK_ITEMS.registerSimpleBlockItem("void_nettle_stem", ModBlocks.VOID_NETTLE_STEM::get);
    public static final DeferredItem<BlockItem> SHALE =
            BLOCK_ITEMS.registerSimpleBlockItem("shale", ModBlocks.SHALE::get);
    public static final DeferredItem<BlockItem> DENSE_SHALE =
            BLOCK_ITEMS.registerSimpleBlockItem("dense_shale", ModBlocks.DENSE_SHALE::get);
    public static final DeferredItem<BlockItem> SHALE_NITRE_ORE =
            BLOCK_ITEMS.registerSimpleBlockItem("shale_nitre_ore", ModBlocks.SHALE_NITRE_ORE::get);
    public static final DeferredItem<BlockItem> DENSE_SHALE_NITRE_ORE =
            BLOCK_ITEMS.registerSimpleBlockItem("dense_shale_nitre_ore", ModBlocks.DENSE_SHALE_NITRE_ORE::get);
    public static final DeferredItem<BlockItem> SHALE_COAL_ORE =
            BLOCK_ITEMS.registerSimpleBlockItem("shale_coal_ore", ModBlocks.SHALE_COAL_ORE::get);
    public static final DeferredItem<BlockItem> DENSE_SHALE_COAL_ORE =
            BLOCK_ITEMS.registerSimpleBlockItem("dense_shale_coal_ore", ModBlocks.DENSE_SHALE_COAL_ORE::get);
    public static final DeferredItem<BlockItem> SHALE_IRON_ORE =
            BLOCK_ITEMS.registerSimpleBlockItem("shale_iron_ore", ModBlocks.SHALE_IRON_ORE::get);
    public static final DeferredItem<BlockItem> DENSE_SHALE_IRON_ORE =
            BLOCK_ITEMS.registerSimpleBlockItem("dense_shale_iron_ore", ModBlocks.DENSE_SHALE_IRON_ORE::get);
    public static final DeferredItem<BlockItem> SHALE_COPPER_ORE =
            BLOCK_ITEMS.registerSimpleBlockItem("shale_copper_ore", ModBlocks.SHALE_COPPER_ORE::get);
    public static final DeferredItem<BlockItem> DENSE_SHALE_COPPER_ORE =
            BLOCK_ITEMS.registerSimpleBlockItem("dense_shale_copper_ore", ModBlocks.DENSE_SHALE_COPPER_ORE::get);
    public static final DeferredItem<BlockItem> SHALE_GOLD_ORE =
            BLOCK_ITEMS.registerSimpleBlockItem("shale_gold_ore", ModBlocks.SHALE_GOLD_ORE::get);
    public static final DeferredItem<BlockItem> DENSE_SHALE_GOLD_ORE =
            BLOCK_ITEMS.registerSimpleBlockItem("dense_shale_gold_ore", ModBlocks.DENSE_SHALE_GOLD_ORE::get);
    public static final DeferredItem<BlockItem> SHALE_REDSTONE_ORE =
            BLOCK_ITEMS.registerSimpleBlockItem("shale_redstone_ore", ModBlocks.SHALE_REDSTONE_ORE::get);
    public static final DeferredItem<BlockItem> DENSE_SHALE_REDSTONE_ORE =
            BLOCK_ITEMS.registerSimpleBlockItem("dense_shale_redstone_ore", ModBlocks.DENSE_SHALE_REDSTONE_ORE::get);
    public static final DeferredItem<BlockItem> SHALE_LAPIS_LAZULI_ORE =
            BLOCK_ITEMS.registerSimpleBlockItem("shale_lapis_lazuli_ore", ModBlocks.SHALE_LAPIS_LAZULI_ORE::get);
    public static final DeferredItem<BlockItem> DENSE_SHALE_LAPIS_LAZULI_ORE =
            BLOCK_ITEMS.registerSimpleBlockItem("dense_shale_lapis_lazuli_ore", ModBlocks.DENSE_SHALE_LAPIS_LAZULI_ORE::get);
    public static final DeferredItem<BlockItem> SHALE_DIAMOND_ORE =
            BLOCK_ITEMS.registerSimpleBlockItem("shale_diamond_ore", ModBlocks.SHALE_DIAMOND_ORE::get);
    public static final DeferredItem<BlockItem> DENSE_SHALE_DIAMOND_ORE =
            BLOCK_ITEMS.registerSimpleBlockItem("dense_shale_diamond_ore", ModBlocks.DENSE_SHALE_DIAMOND_ORE::get);
    public static final DeferredItem<BlockItem> SHALE_EMERALD_ORE =
            BLOCK_ITEMS.registerSimpleBlockItem("shale_emerald_ore", ModBlocks.SHALE_EMERALD_ORE::get);
    public static final DeferredItem<BlockItem> DENSE_SHALE_EMERALD_ORE =
            BLOCK_ITEMS.registerSimpleBlockItem("dense_shale_emerald_ore", ModBlocks.DENSE_SHALE_EMERALD_ORE::get);
    public static final DeferredItem<BlockItem> BLOOD_SILVER_ORE =
            BLOCK_ITEMS.registerSimpleBlockItem("blood_silver_ore", ModBlocks.BLOOD_SILVER_ORE::get);
    public static final DeferredItem<BlockItem> DEEPSLATE_BLOOD_SILVER_ORE =
            BLOCK_ITEMS.registerSimpleBlockItem("deepslate_blood_silver_ore", ModBlocks.DEEPSLATE_BLOOD_SILVER_ORE::get);
    public static final DeferredItem<BlockItem> GRIMY_LEAD_ORE =
            BLOCK_ITEMS.registerSimpleBlockItem("grimy_lead_ore", ModBlocks.GRIMY_LEAD_ORE::get);
    public static final DeferredItem<BlockItem> STEMQUARTZ_SAND =
            BLOCK_ITEMS.registerSimpleBlockItem("stemnquartz_sand", ModBlocks.STEMQUARTZ_SAND::get);
    public static final DeferredItem<BlockItem> BUDDING_STEMQUARTZ =
            BLOCK_ITEMS.registerSimpleBlockItem("budding_stemnquartz", ModBlocks.BUDDING_STEMQUARTZ::get);
    public static final DeferredItem<BlockItem> SMALL_STEMQUARTZ_BUD =
            BLOCK_ITEMS.registerSimpleBlockItem("small_stemnquartz_bud", ModBlocks.SMALL_STEMQUARTZ_BUD::get);
    public static final DeferredItem<BlockItem> LARGE_STEMQUARTZ_BUD =
            BLOCK_ITEMS.registerSimpleBlockItem("large_stemnquartz_bud", ModBlocks.LARGE_STEMQUARTZ_BUD::get);
    public static final DeferredItem<BlockItem> STEMQUARTZ_BUD =
            BLOCK_ITEMS.registerSimpleBlockItem("stemnquartz_bud", ModBlocks.STEMQUARTZ_BUD::get);

    public static final DeferredItem<BlockItem> TOUGHNESS_BILLET = item("toughness_billet", ModBlocks.TOUGHNESS_BILLET);
    public static final DeferredItem<BlockItem> TOUGHNESS_SAND_BLOCK = item("toughness_sand_block", ModBlocks.TOUGHNESS_SAND_BLOCK);
    public static final DeferredItem<BlockItem> SLAG_BLOCK = item("slag_block", ModBlocks.SLAG_BLOCK);
    public static final DeferredItem<BlockItem> POLISHED_SHALE = item("polished_shale", ModBlocks.POLISHED_SHALE);
    public static final DeferredItem<BlockItem> SHALE_BRICKS = item("shale_bricks", ModBlocks.SHALE_BRICKS);
    public static final DeferredItem<BlockItem> CHISELED_SHALE_BRICKS = item("chiseled_shale_bircks", ModBlocks.CHISELED_SHALE_BRICKS);
    public static final DeferredItem<BlockItem> POLISHED_DENSE_SHALE = item("polished_dense_shale", ModBlocks.POLISHED_DENSE_SHALE);
    public static final DeferredItem<BlockItem> DENSE_SHALE_BRICKS = item("dense_shale_bircks", ModBlocks.DENSE_SHALE_BRICKS);
    public static final DeferredItem<BlockItem> CHISELED_DENSE_SHALE_BRICKS = item("chiseled_dense_shale_bircks", ModBlocks.CHISELED_DENSE_SHALE_BRICKS);
    public static final DeferredItem<BlockItem> TRACE_FOSSIL = item("trace_fossil", ModBlocks.TRACE_FOSSIL);
    public static final DeferredItem<BlockItem> TEMPERED_GLASS = item("tempered_glass", ModBlocks.TEMPERED_GLASS);

    public static final DeferredItem<BlockItem> PHOENIX_TREE_LOG = item("phoenix_tree_log", ModBlocks.PHOENIX_TREE_LOG);
    public static final DeferredItem<BlockItem> STRIPPED_PHOENIX_TREE_LOG = item("stripped_phoenix_tree_log", ModBlocks.STRIPPED_PHOENIX_TREE_LOG);
    public static final DeferredItem<BlockItem> PHOENIX_TREE_WOOD = item("phoenix_tree_wood", ModBlocks.PHOENIX_TREE_WOOD);
    public static final DeferredItem<BlockItem> STRIPPED_PHOENIX_TREE_WOOD = item("stripped_phoenix_tree_wood", ModBlocks.STRIPPED_PHOENIX_TREE_WOOD);
    public static final DeferredItem<BlockItem> PHOENIX_TREE_PLANKS = item("phoenix_tree_planks", ModBlocks.PHOENIX_TREE_PLANKS);
    public static final DeferredItem<BlockItem> PHOENIX_TREE_LEAVES = item("phoenix_tree_leaves", ModBlocks.PHOENIX_TREE_LEAVES);
    public static final DeferredItem<BlockItem> FLOWERING_PHOENIX_TREE_LEAVES = item("flowering_phoenix_tree_leaves", ModBlocks.FLOWERING_PHOENIX_TREE_LEAVES);
    public static final DeferredItem<BlockItem> PHOENIX_SAPLING = item("phoenix_sapling", ModBlocks.PHOENIX_SAPLING);
    public static final DeferredItem<BlockItem> PHOENIX_TREE_DOOR = item("phoenix_tree_door", ModBlocks.PHOENIX_TREE_DOOR);
    public static final DeferredItem<BlockItem> PHOENIX_TREE_TRAPDOOR = item("phoenix_tree_trapdoor", ModBlocks.PHOENIX_TREE_TRAPDOOR);
    public static final DeferredItem<BlockItem> PHOENIX_TREE_FENCE = item("phoenix_tree_fence", ModBlocks.PHOENIX_TREE_FENCE);
    public static final DeferredItem<BlockItem> PHOENIX_TREE_FENCE_GATE = item("phoenix_tree_fence_gate", ModBlocks.PHOENIX_TREE_FENCE_GATE);
    public static final DeferredItem<BlockItem> PHOENIX_TREE_BUTTON = item("phoenix_tree_button", ModBlocks.PHOENIX_TREE_BUTTON);
    public static final DeferredItem<BlockItem> PHOENIX_TREE_PRESSURE_PLATE = item("phoenix_tree_pressure_plate", ModBlocks.PHOENIX_TREE_PRESSURE_PLATE);
    public static final DeferredItem<BlockItem> PHOENIX_TREE_STAIRS = item("phoenix_tree_stairs", ModBlocks.PHOENIX_TREE_STAIRS);
    public static final DeferredItem<BlockItem> PHOENIX_TREE_SLAB = item("phoenix_tree_slab", ModBlocks.PHOENIX_TREE_SLAB);
    public static final DeferredItem<SignItem> PHOENIX_TREE_SIGN =
            BLOCK_ITEMS.registerItem("phoenix_tree_sign", props ->
                    new SignItem(ModBlocks.PHOENIX_TREE_SIGN.get(), ModBlocks.PHOENIX_TREE_WALL_SIGN.get(), props));
    public static final DeferredItem<HangingSignItem> PHOENIX_TREE_HANGING_SIGN =
            BLOCK_ITEMS.registerItem("phoenix_tree_hanging_sign", props ->
                    new HangingSignItem(ModBlocks.PHOENIX_TREE_HANGING_SIGN.get(), ModBlocks.PHOENIX_TREE_WALL_HANGING_SIGN.get(), props));
    public static final DeferredItem<BlockItem> PHOENIX_TREE_SHELF = item("phoenix_tree_shelf", ModBlocks.PHOENIX_TREE_SHELF);

    public static final DeferredItem<BlockItem> SHALE_STAIRS = item("shale_stairs", ModBlocks.SHALE_STAIRS);
    public static final DeferredItem<BlockItem> SHALE_SLAB = item("shale_slab", ModBlocks.SHALE_SLAB);
    public static final DeferredItem<BlockItem> SHALE_WALL = item("shale_wall", ModBlocks.SHALE_WALL);
    public static final DeferredItem<BlockItem> POLISHED_SHALE_STAIRS = item("polished_shale_stairs", ModBlocks.POLISHED_SHALE_STAIRS);
    public static final DeferredItem<BlockItem> POLISHED_SHALE_SLAB = item("polished_shale_slab", ModBlocks.POLISHED_SHALE_SLAB);
    public static final DeferredItem<BlockItem> POLISHED_SHALE_WALL = item("polished_shale_wall", ModBlocks.POLISHED_SHALE_WALL);
    public static final DeferredItem<BlockItem> SHALE_BRICKS_STAIRS = item("shale_bricks_stairs", ModBlocks.SHALE_BRICKS_STAIRS);
    public static final DeferredItem<BlockItem> SHALE_BRICKS_SLAB = item("shale_bricks_slab", ModBlocks.SHALE_BRICKS_SLAB);
    public static final DeferredItem<BlockItem> SHALE_BRICKS_WALL = item("shale_bricks_wall", ModBlocks.SHALE_BRICKS_WALL);
    public static final DeferredItem<BlockItem> CHISELED_SHALE_BRICKS_STAIRS = item("chiseled_shale_bircks_stairs", ModBlocks.CHISELED_SHALE_BRICKS_STAIRS);
    public static final DeferredItem<BlockItem> CHISELED_SHALE_BRICKS_SLAB = item("chiseled_shale_bircks_slab", ModBlocks.CHISELED_SHALE_BRICKS_SLAB);
    public static final DeferredItem<BlockItem> CHISELED_SHALE_BRICKS_WALL = item("chiseled_shale_bircks_wall", ModBlocks.CHISELED_SHALE_BRICKS_WALL);
    public static final DeferredItem<BlockItem> DENSE_SHALE_STAIRS = item("dense_shale_stairs", ModBlocks.DENSE_SHALE_STAIRS);
    public static final DeferredItem<BlockItem> DENSE_SHALE_SLAB = item("dense_shale_slab", ModBlocks.DENSE_SHALE_SLAB);
    public static final DeferredItem<BlockItem> DENSE_SHALE_WALL = item("dense_shale_wall", ModBlocks.DENSE_SHALE_WALL);
    public static final DeferredItem<BlockItem> POLISHED_DENSE_SHALE_STAIRS = item("polished_dense_shale_stairs", ModBlocks.POLISHED_DENSE_SHALE_STAIRS);
    public static final DeferredItem<BlockItem> POLISHED_DENSE_SHALE_SLAB = item("polished_dense_shale_slab", ModBlocks.POLISHED_DENSE_SHALE_SLAB);
    public static final DeferredItem<BlockItem> POLISHED_DENSE_SHALE_WALL = item("polished_dense_shale_wall", ModBlocks.POLISHED_DENSE_SHALE_WALL);
    public static final DeferredItem<BlockItem> DENSE_SHALE_BRICKS_STAIRS = item("dense_shale_bircks_stairs", ModBlocks.DENSE_SHALE_BRICKS_STAIRS);
    public static final DeferredItem<BlockItem> DENSE_SHALE_BRICKS_SLAB = item("dense_shale_bircks_slab", ModBlocks.DENSE_SHALE_BRICKS_SLAB);
    public static final DeferredItem<BlockItem> DENSE_SHALE_BRICKS_WALL = item("dense_shale_bircks_wall", ModBlocks.DENSE_SHALE_BRICKS_WALL);
    public static final DeferredItem<BlockItem> CHISELED_DENSE_SHALE_BRICKS_STAIRS = item("chiseled_dense_shale_bircks_stairs", ModBlocks.CHISELED_DENSE_SHALE_BRICKS_STAIRS);
    public static final DeferredItem<BlockItem> CHISELED_DENSE_SHALE_BRICKS_SLAB = item("chiseled_dense_shale_bircks_slab", ModBlocks.CHISELED_DENSE_SHALE_BRICKS_SLAB);
    public static final DeferredItem<BlockItem> CHISELED_DENSE_SHALE_BRICKS_WALL = item("chiseled_dense_shale_bircks_wall", ModBlocks.CHISELED_DENSE_SHALE_BRICKS_WALL);

    private static DeferredItem<BlockItem> item(String name, DeferredBlock<? extends Block> block) {
        return BLOCK_ITEMS.registerSimpleBlockItem(name, block::get);
    }
}
