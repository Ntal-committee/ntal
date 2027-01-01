package net.ntal.ntal.init.data.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.IntrinsicHolderTagsProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.ntal.ntal.NtalMod;
import net.ntal.ntal.init.registry.ModBlockItems;
import net.ntal.ntal.init.registry.ModBlocks;
import net.ntal.ntal.init.registry.ModItems;

import java.util.concurrent.CompletableFuture;

/**
 * Ntal 标签 Provider。
 *
 * <p>模仿 {@code AvaritiaTagProvider}：同时维护物品标签和方块标签两个
 * {@code IntrinsicHolderTagsProvider}，输出到
 * {@code data/ntal/tags/} 以及原版标签命名空间下。</p>
 */
public class NtalTagProvider implements DataProvider {

    private final IntrinsicHolderTagsProvider<Item> itemTags;
    private final IntrinsicHolderTagsProvider<Block> blockTags;

    public NtalTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup) {
        this.itemTags = new IntrinsicHolderTagsProvider<>(
                output,
                Registries.ITEM,
                lookup,
                item -> item.builtInRegistryHolder().key(),
                NtalMod.MODID
        ) {
            @Override
            protected void addTags(HolderLookup.Provider provider) {
                // 秽铅工具的修复材料标签（GrimyLeadToolMaterial 使用）
                tag(TagKey.create(Registries.ITEM,
                        Identifier.fromNamespaceAndPath(NtalMod.MODID, "repairs_grimy_lead_tools")))
                        .add(ModItems.GRIMY_LEAD_INGOT.get());

                // 青桐木系列标签
                TagKey<Item> phoenixTreeLogs = TagKey.create(Registries.ITEM,
                        Identifier.fromNamespaceAndPath(NtalMod.MODID, "phoenix_tree_logs"));
                tag(phoenixTreeLogs).add(
                        ModBlockItems.PHOENIX_TREE_LOG.get(),
                        ModBlockItems.STRIPPED_PHOENIX_TREE_LOG.get(),
                        ModBlockItems.PHOENIX_TREE_WOOD.get(),
                        ModBlockItems.STRIPPED_PHOENIX_TREE_WOOD.get()
                );
                tag(ItemTags.LOGS_THAT_BURN).addTag(phoenixTreeLogs);
                tag(ItemTags.PLANKS).add(ModBlockItems.PHOENIX_TREE_PLANKS.get());
                tag(ItemTags.WOODEN_STAIRS).add(ModBlockItems.PHOENIX_TREE_STAIRS.get());
                tag(ItemTags.WOODEN_SLABS).add(ModBlockItems.PHOENIX_TREE_SLAB.get());
                tag(ItemTags.WOODEN_FENCES).add(ModBlockItems.PHOENIX_TREE_FENCE.get());
                tag(ItemTags.FENCE_GATES).add(ModBlockItems.PHOENIX_TREE_FENCE_GATE.get());
                tag(ItemTags.WOODEN_DOORS).add(ModBlockItems.PHOENIX_TREE_DOOR.get());
                tag(ItemTags.WOODEN_TRAPDOORS).add(ModBlockItems.PHOENIX_TREE_TRAPDOOR.get());
                tag(ItemTags.WOODEN_PRESSURE_PLATES).add(ModBlockItems.PHOENIX_TREE_PRESSURE_PLATE.get());
                tag(ItemTags.WOODEN_BUTTONS).add(ModBlockItems.PHOENIX_TREE_BUTTON.get());
                tag(ItemTags.SIGNS).add(ModBlockItems.PHOENIX_TREE_SIGN.get());
                tag(ItemTags.HANGING_SIGNS).add(ModBlockItems.PHOENIX_TREE_HANGING_SIGN.get());
                tag(ItemTags.WOODEN_SHELVES).add(ModBlockItems.PHOENIX_TREE_SHELF.get());
                tag(ItemTags.LEAVES).add(
                        ModBlockItems.PHOENIX_TREE_LEAVES.get(),
                        ModBlockItems.FLOWERING_PHOENIX_TREE_LEAVES.get()
                );
                tag(ItemTags.SAPLINGS).add(ModBlockItems.PHOENIX_SAPLING.get());

                TagKey<Item> bloodSilverWeapons = TagKey.create(
                        Registries.ITEM,
                        Identifier.fromNamespaceAndPath(NtalMod.MODID, "blood_silver_weapons")
                );
                tag(bloodSilverWeapons)
                        .add(
                                ModItems.BLOOD_SILVER_SWORD.get(),
                                ModItems.BLOOD_SILVER_PICKAXE.get(),
                                ModItems.BLOOD_SILVER_AXE.get(),
                                ModItems.BLOOD_SILVER_SHOVEL.get(),
                                ModItems.BLOOD_SILVER_HOE.get(),
                                ModItems.BLOOD_SILVER_SPEAR.get(),
                                ModItems.BLOOD_SILVER_WHIP.get()
                        );

                tag(ItemTags.SWORDS).add(ModItems.BLOOD_SILVER_SWORD.get(), ModItems.GRIMY_LEAD_SWORD.get());
                tag(ItemTags.PICKAXES).add(ModItems.BLOOD_SILVER_PICKAXE.get(), ModItems.GRIMY_LEAD_PICKAXE.get());
                tag(ItemTags.AXES).add(ModItems.BLOOD_SILVER_AXE.get(), ModItems.GRIMY_LEAD_AXE.get());
                tag(ItemTags.SHOVELS).add(ModItems.BLOOD_SILVER_SHOVEL.get(), ModItems.GRIMY_LEAD_SHOVEL.get());
                tag(ItemTags.HOES).add(ModItems.BLOOD_SILVER_HOE.get(), ModItems.GRIMY_LEAD_HOE.get());
                tag(ItemTags.SPEARS).add(ModItems.BLOOD_SILVER_SPEAR.get());

                tag(ItemTags.HEAD_ARMOR)
                        .add(ModItems.BLOOD_SILVER_HELMET.get(), ModItems.TOUGHNESS_HELMET.get());
                tag(ItemTags.CHEST_ARMOR)
                        .add(ModItems.BLOOD_SILVER_CHESTPLATE.get(), ModItems.TOUGHNESS_CHESTPLATE.get());
                tag(ItemTags.LEG_ARMOR)
                        .add(ModItems.BLOOD_SILVER_LEGGINGS.get(), ModItems.TOUGHNESS_LEGGINGS.get());
                tag(ItemTags.FOOT_ARMOR)
                        .add(ModItems.BLOOD_SILVER_BOOTS.get(), ModItems.TOUGHNESS_BOOTS.get());

                tag(ItemTags.TRIMMABLE_ARMOR)
                        .add(
                                ModItems.BLOOD_SILVER_HELMET.get(),
                                ModItems.BLOOD_SILVER_CHESTPLATE.get(),
                                ModItems.BLOOD_SILVER_LEGGINGS.get(),
                                ModItems.BLOOD_SILVER_BOOTS.get(),
                                ModItems.TOUGHNESS_HELMET.get(),
                                ModItems.TOUGHNESS_CHESTPLATE.get(),
                                ModItems.TOUGHNESS_LEGGINGS.get(),
                                ModItems.TOUGHNESS_BOOTS.get()
                        );

                tag(ItemTags.MELEE_WEAPON_ENCHANTABLE)
                        .add(
                                ModItems.BLOOD_SILVER_SWORD.get(),
                                ModItems.BLOOD_SILVER_AXE.get(),
                                ModItems.BLOOD_SILVER_SPEAR.get(),
                                ModItems.BLOOD_SILVER_WHIP.get(),
                                ModItems.GRIMY_LEAD_SWORD.get(),
                                ModItems.GRIMY_LEAD_AXE.get()
                        );
                tag(ItemTags.WEAPON_ENCHANTABLE)
                        .add(
                                ModItems.BLOOD_SILVER_SWORD.get(),
                                ModItems.BLOOD_SILVER_AXE.get(),
                                ModItems.BLOOD_SILVER_PICKAXE.get(),
                                ModItems.BLOOD_SILVER_SHOVEL.get(),
                                ModItems.BLOOD_SILVER_HOE.get(),
                                ModItems.BLOOD_SILVER_SPEAR.get(),
                                ModItems.BLOOD_SILVER_WHIP.get(),
                                ModItems.GRIMY_LEAD_SWORD.get(),
                                ModItems.GRIMY_LEAD_AXE.get(),
                                ModItems.GRIMY_LEAD_PICKAXE.get(),
                                ModItems.GRIMY_LEAD_SHOVEL.get(),
                                ModItems.GRIMY_LEAD_HOE.get()
                        );
                tag(ItemTags.SHARP_WEAPON_ENCHANTABLE)
                        .add(
                                ModItems.BLOOD_SILVER_SWORD.get(),
                                ModItems.BLOOD_SILVER_AXE.get(),
                                ModItems.BLOOD_SILVER_SPEAR.get(),
                                ModItems.BLOOD_SILVER_WHIP.get(),
                                ModItems.GRIMY_LEAD_SWORD.get(),
                                ModItems.GRIMY_LEAD_AXE.get()
                        );
                tag(ItemTags.SWEEPING_ENCHANTABLE).add(ModItems.BLOOD_SILVER_SWORD.get(), ModItems.GRIMY_LEAD_SWORD.get());
                tag(ItemTags.FIRE_ASPECT_ENCHANTABLE).add(ModItems.BLOOD_SILVER_SWORD.get(), ModItems.GRIMY_LEAD_SWORD.get());
                tag(ItemTags.MINING_ENCHANTABLE)
                        .add(
                                ModItems.BLOOD_SILVER_PICKAXE.get(),
                                ModItems.BLOOD_SILVER_AXE.get(),
                                ModItems.BLOOD_SILVER_SHOVEL.get(),
                                ModItems.BLOOD_SILVER_HOE.get(),
                                ModItems.GRIMY_LEAD_PICKAXE.get(),
                                ModItems.GRIMY_LEAD_AXE.get(),
                                ModItems.GRIMY_LEAD_SHOVEL.get(),
                                ModItems.GRIMY_LEAD_HOE.get()
                        );
                tag(ItemTags.MINING_LOOT_ENCHANTABLE).add(
                        ModItems.BLOOD_SILVER_PICKAXE.get(),
                        ModItems.BLOOD_SILVER_AXE.get(),
                        ModItems.BLOOD_SILVER_SHOVEL.get(),
                        ModItems.BLOOD_SILVER_HOE.get(),
                        ModItems.GRIMY_LEAD_PICKAXE.get(),
                        ModItems.GRIMY_LEAD_AXE.get(),
                        ModItems.GRIMY_LEAD_SHOVEL.get(),
                        ModItems.GRIMY_LEAD_HOE.get()
                );
                tag(ItemTags.DURABILITY_ENCHANTABLE)
                        .add(
                                ModItems.BLOOD_SILVER_SWORD.get(),
                                ModItems.BLOOD_SILVER_PICKAXE.get(),
                                ModItems.BLOOD_SILVER_AXE.get(),
                                ModItems.BLOOD_SILVER_SHOVEL.get(),
                                ModItems.BLOOD_SILVER_HOE.get(),
                                ModItems.BLOOD_SILVER_SPEAR.get(),
                                ModItems.BLOOD_SILVER_WHIP.get(),
                                ModItems.GRIMY_LEAD_SWORD.get(),
                                ModItems.GRIMY_LEAD_PICKAXE.get(),
                                ModItems.GRIMY_LEAD_AXE.get(),
                                ModItems.GRIMY_LEAD_SHOVEL.get(),
                                ModItems.GRIMY_LEAD_HOE.get(),
                                ModItems.BLOOD_SILVER_HELMET.get(),
                                ModItems.BLOOD_SILVER_CHESTPLATE.get(),
                                ModItems.BLOOD_SILVER_LEGGINGS.get(),
                                ModItems.BLOOD_SILVER_BOOTS.get(),
                                ModItems.TOUGHNESS_HELMET.get(),
                                ModItems.TOUGHNESS_CHESTPLATE.get(),
                                ModItems.TOUGHNESS_LEGGINGS.get(),
                                ModItems.TOUGHNESS_BOOTS.get()
                        );
                tag(ItemTags.VANISHING_ENCHANTABLE)
                        .add(
                                ModItems.BLOOD_SILVER_SWORD.get(),
                                ModItems.BLOOD_SILVER_PICKAXE.get(),
                                ModItems.BLOOD_SILVER_AXE.get(),
                                ModItems.BLOOD_SILVER_SHOVEL.get(),
                                ModItems.BLOOD_SILVER_HOE.get(),
                                ModItems.BLOOD_SILVER_SPEAR.get(),
                                ModItems.BLOOD_SILVER_WHIP.get(),
                                ModItems.GRIMY_LEAD_SWORD.get(),
                                ModItems.GRIMY_LEAD_PICKAXE.get(),
                                ModItems.GRIMY_LEAD_AXE.get(),
                                ModItems.GRIMY_LEAD_SHOVEL.get(),
                                ModItems.GRIMY_LEAD_HOE.get(),
                                ModItems.BLOOD_SILVER_HELMET.get(),
                                ModItems.BLOOD_SILVER_CHESTPLATE.get(),
                                ModItems.BLOOD_SILVER_LEGGINGS.get(),
                                ModItems.BLOOD_SILVER_BOOTS.get(),
                                ModItems.TOUGHNESS_HELMET.get(),
                                ModItems.TOUGHNESS_CHESTPLATE.get(),
                                ModItems.TOUGHNESS_LEGGINGS.get(),
                                ModItems.TOUGHNESS_BOOTS.get()
                        );
                tag(ItemTags.HEAD_ARMOR_ENCHANTABLE)
                        .add(ModItems.BLOOD_SILVER_HELMET.get(), ModItems.TOUGHNESS_HELMET.get());
                tag(ItemTags.CHEST_ARMOR_ENCHANTABLE)
                        .add(ModItems.BLOOD_SILVER_CHESTPLATE.get(), ModItems.TOUGHNESS_CHESTPLATE.get());
                tag(ItemTags.LEG_ARMOR_ENCHANTABLE)
                        .add(ModItems.BLOOD_SILVER_LEGGINGS.get(), ModItems.TOUGHNESS_LEGGINGS.get());
                tag(ItemTags.FOOT_ARMOR_ENCHANTABLE)
                        .add(ModItems.BLOOD_SILVER_BOOTS.get(), ModItems.TOUGHNESS_BOOTS.get());
                tag(ItemTags.ARMOR_ENCHANTABLE)
                        .add(
                                ModItems.BLOOD_SILVER_HELMET.get(),
                                ModItems.BLOOD_SILVER_CHESTPLATE.get(),
                                ModItems.BLOOD_SILVER_LEGGINGS.get(),
                                ModItems.BLOOD_SILVER_BOOTS.get(),
                                ModItems.TOUGHNESS_HELMET.get(),
                                ModItems.TOUGHNESS_CHESTPLATE.get(),
                                ModItems.TOUGHNESS_LEGGINGS.get(),
                                ModItems.TOUGHNESS_BOOTS.get()
                        );
                tag(ItemTags.EQUIPPABLE_ENCHANTABLE)
                        .add(
                                ModItems.BLOOD_SILVER_HELMET.get(),
                                ModItems.BLOOD_SILVER_CHESTPLATE.get(),
                                ModItems.BLOOD_SILVER_LEGGINGS.get(),
                                ModItems.BLOOD_SILVER_BOOTS.get(),
                                ModItems.TOUGHNESS_HELMET.get(),
                                ModItems.TOUGHNESS_CHESTPLATE.get(),
                                ModItems.TOUGHNESS_LEGGINGS.get(),
                                ModItems.TOUGHNESS_BOOTS.get()
                        );
            }
        };

        this.blockTags = new IntrinsicHolderTagsProvider<>(
                output,
                Registries.BLOCK,
                lookup,
                block -> block.builtInRegistryHolder().key(),
                NtalMod.MODID
        ) {
            @Override
            protected void addTags(HolderLookup.Provider provider) {
                tag(TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("minecraft", "end_stone")))
                        .add(ModBlocks.CLIMBING_VINE_END_STONE.get());
                tag(TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("minecraft", "shears_mineable")))
                        .add(ModBlocks.VOID_NETTLE_ROOT.get(), ModBlocks.VOID_NETTLE_STEM.get());

                // 青桐木系列标签
                TagKey<Block> phoenixTreeLogs = TagKey.create(Registries.BLOCK,
                        Identifier.fromNamespaceAndPath(NtalMod.MODID, "phoenix_tree_logs"));
                tag(phoenixTreeLogs).add(
                        ModBlocks.PHOENIX_TREE_LOG.get(),
                        ModBlocks.STRIPPED_PHOENIX_TREE_LOG.get(),
                        ModBlocks.PHOENIX_TREE_WOOD.get(),
                        ModBlocks.STRIPPED_PHOENIX_TREE_WOOD.get()
                );
                tag(BlockTags.LOGS_THAT_BURN).addTag(phoenixTreeLogs);
                tag(BlockTags.OVERWORLD_NATURAL_LOGS).add(ModBlocks.PHOENIX_TREE_LOG.get());
                tag(BlockTags.PLANKS).add(ModBlocks.PHOENIX_TREE_PLANKS.get());
                tag(BlockTags.WOODEN_STAIRS).add(ModBlocks.PHOENIX_TREE_STAIRS.get());
                tag(BlockTags.WOODEN_SLABS).add(ModBlocks.PHOENIX_TREE_SLAB.get());
                tag(BlockTags.WOODEN_FENCES).add(ModBlocks.PHOENIX_TREE_FENCE.get());
                tag(BlockTags.FENCE_GATES).add(ModBlocks.PHOENIX_TREE_FENCE_GATE.get());
                tag(BlockTags.WOODEN_DOORS).add(ModBlocks.PHOENIX_TREE_DOOR.get());
                tag(BlockTags.WOODEN_TRAPDOORS).add(ModBlocks.PHOENIX_TREE_TRAPDOOR.get());
                tag(BlockTags.WOODEN_PRESSURE_PLATES).add(ModBlocks.PHOENIX_TREE_PRESSURE_PLATE.get());
                tag(BlockTags.WOODEN_BUTTONS).add(ModBlocks.PHOENIX_TREE_BUTTON.get());
                tag(BlockTags.STANDING_SIGNS).add(ModBlocks.PHOENIX_TREE_SIGN.get());
                tag(BlockTags.WALL_SIGNS).add(ModBlocks.PHOENIX_TREE_WALL_SIGN.get());
                tag(BlockTags.CEILING_HANGING_SIGNS).add(ModBlocks.PHOENIX_TREE_HANGING_SIGN.get());
                tag(BlockTags.WALL_HANGING_SIGNS).add(ModBlocks.PHOENIX_TREE_WALL_HANGING_SIGN.get());
                tag(BlockTags.WOODEN_SHELVES).add(ModBlocks.PHOENIX_TREE_SHELF.get());
                tag(BlockTags.LEAVES).add(
                        ModBlocks.PHOENIX_TREE_LEAVES.get(),
                        ModBlocks.FLOWERING_PHOENIX_TREE_LEAVES.get()
                );
                tag(BlockTags.SAPLINGS).add(ModBlocks.PHOENIX_SAPLING.get());
                tag(BlockTags.MINEABLE_WITH_AXE).add(
                        ModBlocks.PHOENIX_TREE_LOG.get(),
                        ModBlocks.STRIPPED_PHOENIX_TREE_LOG.get(),
                        ModBlocks.PHOENIX_TREE_WOOD.get(),
                        ModBlocks.STRIPPED_PHOENIX_TREE_WOOD.get(),
                        ModBlocks.PHOENIX_TREE_PLANKS.get(),
                        ModBlocks.PHOENIX_TREE_STAIRS.get(),
                        ModBlocks.PHOENIX_TREE_SLAB.get(),
                        ModBlocks.PHOENIX_TREE_FENCE.get(),
                        ModBlocks.PHOENIX_TREE_FENCE_GATE.get(),
                        ModBlocks.PHOENIX_TREE_DOOR.get(),
                        ModBlocks.PHOENIX_TREE_TRAPDOOR.get(),
                        ModBlocks.PHOENIX_TREE_PRESSURE_PLATE.get(),
                        ModBlocks.PHOENIX_TREE_BUTTON.get(),
                        ModBlocks.PHOENIX_TREE_SIGN.get(),
                        ModBlocks.PHOENIX_TREE_WALL_SIGN.get(),
                        ModBlocks.PHOENIX_TREE_HANGING_SIGN.get(),
                        ModBlocks.PHOENIX_TREE_WALL_HANGING_SIGN.get(),
                        ModBlocks.PHOENIX_TREE_SHELF.get()
                );
                tag(BlockTags.MINEABLE_WITH_PICKAXE)
                        .add(
                                ModBlocks.CLIMBING_VINE_END_STONE.get(),
                                ModBlocks.SHALE.get(),
                                ModBlocks.DENSE_SHALE.get(),
                                ModBlocks.TOUGHNESS_BILLET.get(),
                                ModBlocks.SLAG_BLOCK.get(),
                                ModBlocks.POLISHED_SHALE.get(),
                                ModBlocks.SHALE_BRICKS.get(),
                                ModBlocks.CHISELED_SHALE_BRICKS.get(),
                                ModBlocks.POLISHED_DENSE_SHALE.get(),
                                ModBlocks.DENSE_SHALE_BRICKS.get(),
                                ModBlocks.CHISELED_DENSE_SHALE_BRICKS.get(),
                                ModBlocks.TEMPERED_GLASS.get(),
                                ModBlocks.SHALE_STAIRS.get(),
                                ModBlocks.SHALE_SLAB.get(),
                                ModBlocks.SHALE_WALL.get(),
                                ModBlocks.POLISHED_SHALE_STAIRS.get(),
                                ModBlocks.POLISHED_SHALE_SLAB.get(),
                                ModBlocks.POLISHED_SHALE_WALL.get(),
                                ModBlocks.SHALE_BRICKS_STAIRS.get(),
                                ModBlocks.SHALE_BRICKS_SLAB.get(),
                                ModBlocks.SHALE_BRICKS_WALL.get(),
                                ModBlocks.CHISELED_SHALE_BRICKS_STAIRS.get(),
                                ModBlocks.CHISELED_SHALE_BRICKS_SLAB.get(),
                                ModBlocks.CHISELED_SHALE_BRICKS_WALL.get(),
                                ModBlocks.DENSE_SHALE_STAIRS.get(),
                                ModBlocks.DENSE_SHALE_SLAB.get(),
                                ModBlocks.DENSE_SHALE_WALL.get(),
                                ModBlocks.POLISHED_DENSE_SHALE_STAIRS.get(),
                                ModBlocks.POLISHED_DENSE_SHALE_SLAB.get(),
                                ModBlocks.POLISHED_DENSE_SHALE_WALL.get(),
                                ModBlocks.DENSE_SHALE_BRICKS_STAIRS.get(),
                                ModBlocks.DENSE_SHALE_BRICKS_SLAB.get(),
                                ModBlocks.DENSE_SHALE_BRICKS_WALL.get(),
                                ModBlocks.CHISELED_DENSE_SHALE_BRICKS_STAIRS.get(),
                                ModBlocks.CHISELED_DENSE_SHALE_BRICKS_SLAB.get(),
                                ModBlocks.CHISELED_DENSE_SHALE_BRICKS_WALL.get(),
                                ModBlocks.SHALE_NITRE_ORE.get(),
                                ModBlocks.DENSE_SHALE_NITRE_ORE.get(),
                                ModBlocks.SHALE_COAL_ORE.get(),
                                ModBlocks.DENSE_SHALE_COAL_ORE.get(),
                                ModBlocks.SHALE_IRON_ORE.get(),
                                ModBlocks.DENSE_SHALE_IRON_ORE.get(),
                                ModBlocks.SHALE_COPPER_ORE.get(),
                                ModBlocks.DENSE_SHALE_COPPER_ORE.get(),
                                ModBlocks.SHALE_GOLD_ORE.get(),
                                ModBlocks.DENSE_SHALE_GOLD_ORE.get(),
                                ModBlocks.SHALE_REDSTONE_ORE.get(),
                                ModBlocks.DENSE_SHALE_REDSTONE_ORE.get(),
                                ModBlocks.SHALE_LAPIS_LAZULI_ORE.get(),
                                ModBlocks.DENSE_SHALE_LAPIS_LAZULI_ORE.get(),
                                ModBlocks.SHALE_DIAMOND_ORE.get(),
                                ModBlocks.DENSE_SHALE_DIAMOND_ORE.get(),
                                ModBlocks.SHALE_EMERALD_ORE.get(),
                                ModBlocks.DENSE_SHALE_EMERALD_ORE.get(),
                                ModBlocks.BUDDING_STEMQUARTZ.get(),
                                ModBlocks.SMALL_STEMQUARTZ_BUD.get(),
                                ModBlocks.LARGE_STEMQUARTZ_BUD.get(),
                                ModBlocks.STEMQUARTZ_BUD.get(),
                                ModBlocks.BLOOD_SILVER_ORE.get(),
                                ModBlocks.DEEPSLATE_BLOOD_SILVER_ORE.get(),
                                ModBlocks.GRIMY_LEAD_ORE.get()
                        );
                tag(BlockTags.WALLS)
                        .add(
                                ModBlocks.SHALE_WALL.get(),
                                ModBlocks.POLISHED_SHALE_WALL.get(),
                                ModBlocks.SHALE_BRICKS_WALL.get(),
                                ModBlocks.CHISELED_SHALE_BRICKS_WALL.get(),
                                ModBlocks.DENSE_SHALE_WALL.get(),
                                ModBlocks.POLISHED_DENSE_SHALE_WALL.get(),
                                ModBlocks.DENSE_SHALE_BRICKS_WALL.get(),
                                ModBlocks.CHISELED_DENSE_SHALE_BRICKS_WALL.get()
                        );
                tag(BlockTags.MINEABLE_WITH_SHOVEL)
                        .add(
                                ModBlocks.TOUGHNESS_SAND_BLOCK.get(),
                                ModBlocks.TRACE_FOSSIL.get()
                        );
                tag(BlockTags.NEEDS_STONE_TOOL)
                        .add(
                                ModBlocks.DENSE_SHALE.get(),
                                ModBlocks.SHALE.get(),
                                ModBlocks.POLISHED_SHALE.get(),
                                ModBlocks.SHALE_BRICKS.get(),
                                ModBlocks.CHISELED_SHALE_BRICKS.get(),
                                ModBlocks.POLISHED_DENSE_SHALE.get(),
                                ModBlocks.DENSE_SHALE_BRICKS.get(),
                                ModBlocks.CHISELED_DENSE_SHALE_BRICKS.get(),
                                ModBlocks.SHALE_STAIRS.get(),
                                ModBlocks.SHALE_SLAB.get(),
                                ModBlocks.SHALE_WALL.get(),
                                ModBlocks.POLISHED_SHALE_STAIRS.get(),
                                ModBlocks.POLISHED_SHALE_SLAB.get(),
                                ModBlocks.POLISHED_SHALE_WALL.get(),
                                ModBlocks.SHALE_BRICKS_STAIRS.get(),
                                ModBlocks.SHALE_BRICKS_SLAB.get(),
                                ModBlocks.SHALE_BRICKS_WALL.get(),
                                ModBlocks.CHISELED_SHALE_BRICKS_STAIRS.get(),
                                ModBlocks.CHISELED_SHALE_BRICKS_SLAB.get(),
                                ModBlocks.CHISELED_SHALE_BRICKS_WALL.get(),
                                ModBlocks.DENSE_SHALE_STAIRS.get(),
                                ModBlocks.DENSE_SHALE_SLAB.get(),
                                ModBlocks.DENSE_SHALE_WALL.get(),
                                ModBlocks.POLISHED_DENSE_SHALE_STAIRS.get(),
                                ModBlocks.POLISHED_DENSE_SHALE_SLAB.get(),
                                ModBlocks.POLISHED_DENSE_SHALE_WALL.get(),
                                ModBlocks.DENSE_SHALE_BRICKS_STAIRS.get(),
                                ModBlocks.DENSE_SHALE_BRICKS_SLAB.get(),
                                ModBlocks.DENSE_SHALE_BRICKS_WALL.get(),
                                ModBlocks.CHISELED_DENSE_SHALE_BRICKS_STAIRS.get(),
                                ModBlocks.CHISELED_DENSE_SHALE_BRICKS_SLAB.get(),
                                ModBlocks.CHISELED_DENSE_SHALE_BRICKS_WALL.get(),
                                ModBlocks.SHALE_NITRE_ORE.get(),
                                ModBlocks.DENSE_SHALE_NITRE_ORE.get()
                        );
                tag(BlockTags.NEEDS_DIAMOND_TOOL)
                        .add(ModBlocks.TEMPERED_GLASS.get());
                tag(BlockTags.NEEDS_IRON_TOOL)
                        .add(
                                ModBlocks.BLOOD_SILVER_ORE.get(),
                                ModBlocks.DEEPSLATE_BLOOD_SILVER_ORE.get()
                        );
            }
        };
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        return CompletableFuture.allOf(
                this.itemTags.run(output),
                this.blockTags.run(output)
        );
    }

    @Override
    public String getName() {
        return "Ntal Tags";
    }
}
