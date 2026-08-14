package net.ntal.ntal.init.registry;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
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
}
