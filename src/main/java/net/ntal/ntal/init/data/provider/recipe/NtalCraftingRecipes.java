package net.ntal.ntal.init.data.provider.recipe;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.ntal.ntal.NtalMod;
import net.ntal.ntal.init.registry.ModBlockItems;
import net.ntal.ntal.init.registry.ModBlocks;
import net.ntal.ntal.init.registry.ModItems;

import java.util.ArrayList;
import java.util.List;

/**
 * 工作台配方生成器：有序合成、无序合成。
 */
final class NtalCraftingRecipes {

    private NtalCraftingRecipes() {
    }

    // ==================== 工具形状模板 ====================

    private enum ToolTemplate {
        SWORD(" X ", " X ", " S "),
        PICKAXE("XXX", " S ", " S "),
        AXE("XX ", "XS ", " S "),
        SHOVEL(" X ", " S ", " S "),
        HOE("XX ", " S ", " S ");

        final String[] pattern;

        ToolTemplate(String... pattern) {
            this.pattern = pattern;
        }

        String id() {
            return name().toLowerCase();
        }
    }

    // ==================== 材料组 ====================

    private static class Material {

        private final String prefix;
        private final ItemLike ingot;

        private Item sword;
        private Item pickaxe;
        private Item axe;
        private Item shovel;
        private Item hoe;

        Material(String prefix, ItemLike ingot) {
            this.prefix = prefix;
            this.ingot = ingot;
        }

        Material tools(Item sword, Item pickaxe, Item axe, Item shovel, Item hoe) {
            this.sword = sword;
            this.pickaxe = pickaxe;
            this.axe = axe;
            this.shovel = shovel;
            this.hoe = hoe;
            return this;
        }

        Item getTool(ToolTemplate template) {
            return switch (template) {
                case SWORD -> sword;
                case PICKAXE -> pickaxe;
                case AXE -> axe;
                case SHOVEL -> shovel;
                case HOE -> hoe;
            };
        }
    }

    // ==================== 入口 ====================

    static void generate(NtalRecipeProvider provider) {
        specialRecipes(provider);

        for (Material material : getMaterials()) {
            buildTools(provider, material);
        }
    }

    private static List<Material> getMaterials() {
        List<Material> materials = new ArrayList<>();

        // 秽铅工具：工作台合成，形状与原版铁工具相同，材料为秽铅锭
        materials.add(new Material("grimy_lead", ModItems.GRIMY_LEAD_INGOT.get())
                .tools(
                        ModItems.GRIMY_LEAD_SWORD.get(),
                        ModItems.GRIMY_LEAD_PICKAXE.get(),
                        ModItems.GRIMY_LEAD_AXE.get(),
                        ModItems.GRIMY_LEAD_SHOVEL.get(),
                        ModItems.GRIMY_LEAD_HOE.get()
                ));
        // 血银工具和盔甲都走锻造台，所以这里没有血银材料组
        return materials;
    }

    private static void buildTools(NtalRecipeProvider provider, Material material) {
        for (ToolTemplate template : ToolTemplate.values()) {
            Item result = material.getTool(template);
            if (result == null) {
                continue;
            }
            buildTool(provider, template, result, material.ingot, material.prefix);
        }
    }

    private static void buildTool(NtalRecipeProvider provider, ToolTemplate template, Item result,
                                  ItemLike material, String prefix) {
        ShapedRecipeBuilder builder = ShapedRecipeBuilder.shaped(
                provider.items(),
                template == ToolTemplate.SWORD ? RecipeCategory.COMBAT : RecipeCategory.TOOLS,
                result
        );

        for (String row : template.pattern) {
            builder.pattern(row);
        }

        builder.define('X', material)
                .define('S', Items.STICK)
                .unlockedBy("has_" + prefix + "_ingot", provider.hasItem(material))
                .save(provider.output(), NtalRecipeProvider.key(prefix + "_" + template.id()));
    }

    // ==================== 特殊工作台配方 ====================

    private static void specialRecipes(NtalRecipeProvider provider) {
        voidCanvas(provider);
        skateboard(provider);
        activeRawBloodSliver(provider);
        bloodSilverTemplateCopy(provider);
        bloodSilverIngotToNugget(provider);
        bloodSilverNuggetToIngot(provider);
        cyanGunpowder(provider);
        crabCeviche(provider);
        toughnessBillet(provider);
        slagBlock(provider);
        buildingBlocks(provider);
        phoenixTree(provider);
    }

    // ==================== 青桐木系列（与原版木种一一对应） ====================

    private static void phoenixTree(NtalRecipeProvider provider) {
        Item log = ModBlockItems.PHOENIX_TREE_LOG.get();
        Item strippedLog = ModBlockItems.STRIPPED_PHOENIX_TREE_LOG.get();
        Item wood = ModBlockItems.PHOENIX_TREE_WOOD.get();
        Item strippedWood = ModBlockItems.STRIPPED_PHOENIX_TREE_WOOD.get();
        Item planks = ModBlockItems.PHOENIX_TREE_PLANKS.get();

        TagKey<Item> phoenixLogs = TagKey.create(Registries.ITEM,
                Identifier.fromNamespaceAndPath(NtalMod.MODID, "phoenix_tree_logs"));

        // 木板：任意青桐原木/木头/去皮版本 → 4 木板
        ShapelessRecipeBuilder.shapeless(provider.items(), RecipeCategory.BUILDING_BLOCKS, planks, 4)
                .group("planks")
                .requires(phoenixLogs)
                .unlockedBy("has_phoenix_tree_logs", provider.hasItem(log))
                .save(provider.output(), NtalRecipeProvider.key("phoenix_tree_planks"));

        // 木头：4 原木 → 3 木头；4 去皮原木 → 3 去皮木头
        barkRecipe(provider, log, wood, "phoenix_tree_wood");
        barkRecipe(provider, strippedLog, strippedWood, "stripped_phoenix_tree_wood");

        provider.stairs("phoenix_tree_stairs", ModBlockItems.PHOENIX_TREE_STAIRS.get(), planks);
        provider.slab("phoenix_tree_slab", ModBlockItems.PHOENIX_TREE_SLAB.get(), planks);

        ShapedRecipeBuilder.shaped(provider.items(), RecipeCategory.MISC, ModBlockItems.PHOENIX_TREE_FENCE.get(), 3)
                .group("wooden_fence")
                .pattern("W#W")
                .pattern("W#W")
                .define('W', planks)
                .define('#', Items.STICK)
                .unlockedBy("has_phoenix_tree_planks", provider.hasItem(planks))
                .save(provider.output(), NtalRecipeProvider.key("phoenix_tree_fence"));

        ShapedRecipeBuilder.shaped(provider.items(), RecipeCategory.REDSTONE, ModBlockItems.PHOENIX_TREE_FENCE_GATE.get())
                .group("wooden_fence_gate")
                .pattern("#W#")
                .pattern("#W#")
                .define('W', planks)
                .define('#', Items.STICK)
                .unlockedBy("has_phoenix_tree_planks", provider.hasItem(planks))
                .save(provider.output(), NtalRecipeProvider.key("phoenix_tree_fence_gate"));

        ShapedRecipeBuilder.shaped(provider.items(), RecipeCategory.REDSTONE, ModBlockItems.PHOENIX_TREE_DOOR.get(), 3)
                .group("wooden_door")
                .pattern("##")
                .pattern("##")
                .pattern("##")
                .define('#', planks)
                .unlockedBy("has_phoenix_tree_planks", provider.hasItem(planks))
                .save(provider.output(), NtalRecipeProvider.key("phoenix_tree_door"));

        ShapedRecipeBuilder.shaped(provider.items(), RecipeCategory.REDSTONE, ModBlockItems.PHOENIX_TREE_TRAPDOOR.get(), 2)
                .group("wooden_trapdoor")
                .pattern("###")
                .pattern("###")
                .define('#', planks)
                .unlockedBy("has_phoenix_tree_planks", provider.hasItem(planks))
                .save(provider.output(), NtalRecipeProvider.key("phoenix_tree_trapdoor"));

        ShapedRecipeBuilder.shaped(provider.items(), RecipeCategory.REDSTONE, ModBlockItems.PHOENIX_TREE_PRESSURE_PLATE.get())
                .group("wooden_pressure_plate")
                .pattern("##")
                .define('#', planks)
                .unlockedBy("has_phoenix_tree_planks", provider.hasItem(planks))
                .save(provider.output(), NtalRecipeProvider.key("phoenix_tree_pressure_plate"));

        ShapelessRecipeBuilder.shapeless(provider.items(), RecipeCategory.REDSTONE, ModBlockItems.PHOENIX_TREE_BUTTON.get())
                .group("wooden_button")
                .requires(planks)
                .unlockedBy("has_phoenix_tree_planks", provider.hasItem(planks))
                .save(provider.output(), NtalRecipeProvider.key("phoenix_tree_button"));

        ShapedRecipeBuilder.shaped(provider.items(), RecipeCategory.MISC, ModBlockItems.PHOENIX_TREE_SIGN.get(), 3)
                .group("wooden_sign")
                .pattern("###")
                .pattern("###")
                .pattern(" X ")
                .define('#', planks)
                .define('X', Items.STICK)
                .unlockedBy("has_phoenix_tree_planks", provider.hasItem(planks))
                .save(provider.output(), NtalRecipeProvider.key("phoenix_tree_sign"));

        ShapedRecipeBuilder.shaped(provider.items(), RecipeCategory.MISC, ModBlockItems.PHOENIX_TREE_HANGING_SIGN.get(), 6)
                .group("hanging_sign")
                .pattern("X X")
                .pattern("###")
                .pattern("###")
                .define('#', strippedLog)
                .define('X', Items.IRON_CHAIN)
                .unlockedBy("has_phoenix_tree_logs", provider.hasItem(log))
                .save(provider.output(), NtalRecipeProvider.key("phoenix_tree_hanging_sign"));

        ShapedRecipeBuilder.shaped(provider.items(), RecipeCategory.MISC, ModBlockItems.PHOENIX_TREE_SHELF.get(), 6)
                .group("shelf")
                .pattern("###")
                .pattern("   ")
                .pattern("###")
                .define('#', strippedLog)
                .unlockedBy("has_phoenix_tree_logs", provider.hasItem(log))
                .save(provider.output(), NtalRecipeProvider.key("phoenix_tree_shelf"));
    }

    private static void barkRecipe(NtalRecipeProvider provider, Item input, Item result, String name) {
        ShapedRecipeBuilder.shaped(provider.items(), RecipeCategory.BUILDING_BLOCKS, result, 3)
                .group("bark")
                .pattern("##")
                .pattern("##")
                .define('#', input)
                .unlockedBy("has_" + name, provider.hasItem(input))
                .save(provider.output(), NtalRecipeProvider.key(name));
    }

    private static void toughnessBillet(NtalRecipeProvider provider) {
        ShapedRecipeBuilder.shaped(provider.items(), RecipeCategory.MISC, ModBlockItems.TOUGHNESS_BILLET.get())
                .pattern("X#X")
                .pattern("#X#")
                .pattern("X#X")
                .define('X', ModItems.TOUGHNESS_SAND.get())
                .define('#', ModBlockItems.SLAG_BLOCK.get())
                .unlockedBy("has_toughness_sand", provider.hasItem(ModItems.TOUGHNESS_SAND.get()))
                .save(provider.output(), NtalRecipeProvider.key("toughness_billet"));
    }

    private static void slagBlock(NtalRecipeProvider provider) {
        ShapedRecipeBuilder.shaped(provider.items(), RecipeCategory.BUILDING_BLOCKS, ModBlockItems.SLAG_BLOCK.get())
                .pattern("##")
                .pattern("##")
                .define('#', ModItems.SLAG.get())
                .unlockedBy("has_slag", provider.hasItem(ModItems.SLAG.get()))
                .save(provider.output(), NtalRecipeProvider.key("slag_block"));
    }

    private static void buildingBlocks(NtalRecipeProvider provider) {
        shaped4(provider, ModBlockItems.POLISHED_SHALE.get(), ModBlockItems.SHALE.get(), "polished_shale");
        shaped4(provider, ModBlockItems.SHALE_BRICKS.get(), ModBlockItems.POLISHED_SHALE.get(), "shale_bricks");
        slabPair(provider, ModBlockItems.CHISELED_SHALE_BRICKS.get(), ModBlockItems.SHALE_BRICKS_SLAB.get(), "chiseled_shale_bircks");

        shaped4(provider, ModBlockItems.POLISHED_DENSE_SHALE.get(), ModBlockItems.DENSE_SHALE.get(), "polished_dense_shale");
        shaped4(provider, ModBlockItems.DENSE_SHALE_BRICKS.get(), ModBlockItems.POLISHED_DENSE_SHALE.get(), "dense_shale_bircks");
        slabPair(provider, ModBlockItems.CHISELED_DENSE_SHALE_BRICKS.get(), ModBlockItems.DENSE_SHALE_BRICKS_SLAB.get(), "chiseled_dense_shale_bircks");

        String[] names = {
                "shale", "polished_shale", "shale_bricks", "chiseled_shale_bircks",
                "dense_shale", "polished_dense_shale", "dense_shale_bircks", "chiseled_dense_shale_bircks"
        };
        ItemLike[] bases = {
                ModBlockItems.SHALE, ModBlockItems.POLISHED_SHALE, ModBlockItems.SHALE_BRICKS, ModBlockItems.CHISELED_SHALE_BRICKS,
                ModBlockItems.DENSE_SHALE, ModBlockItems.POLISHED_DENSE_SHALE, ModBlockItems.DENSE_SHALE_BRICKS, ModBlockItems.CHISELED_DENSE_SHALE_BRICKS
        };
        ItemLike[] stairs = {
                ModBlockItems.SHALE_STAIRS, ModBlockItems.POLISHED_SHALE_STAIRS, ModBlockItems.SHALE_BRICKS_STAIRS, ModBlockItems.CHISELED_SHALE_BRICKS_STAIRS,
                ModBlockItems.DENSE_SHALE_STAIRS, ModBlockItems.POLISHED_DENSE_SHALE_STAIRS, ModBlockItems.DENSE_SHALE_BRICKS_STAIRS, ModBlockItems.CHISELED_DENSE_SHALE_BRICKS_STAIRS
        };
        ItemLike[] slabs = {
                ModBlockItems.SHALE_SLAB, ModBlockItems.POLISHED_SHALE_SLAB, ModBlockItems.SHALE_BRICKS_SLAB, ModBlockItems.CHISELED_SHALE_BRICKS_SLAB,
                ModBlockItems.DENSE_SHALE_SLAB, ModBlockItems.POLISHED_DENSE_SHALE_SLAB, ModBlockItems.DENSE_SHALE_BRICKS_SLAB, ModBlockItems.CHISELED_DENSE_SHALE_BRICKS_SLAB
        };
        ItemLike[] walls = {
                ModBlockItems.SHALE_WALL, ModBlockItems.POLISHED_SHALE_WALL, ModBlockItems.SHALE_BRICKS_WALL, ModBlockItems.CHISELED_SHALE_BRICKS_WALL,
                ModBlockItems.DENSE_SHALE_WALL, ModBlockItems.POLISHED_DENSE_SHALE_WALL, ModBlockItems.DENSE_SHALE_BRICKS_WALL, ModBlockItems.CHISELED_DENSE_SHALE_BRICKS_WALL
        };
        for (int i = 0; i < names.length; i++) {
            provider.stairs(names[i] + "_stairs", stairs[i], bases[i]);
            provider.slab(names[i] + "_slab", slabs[i], bases[i]);
            provider.wall(names[i] + "_wall", walls[i], bases[i]);
        }
    }

    private static void shaped4(NtalRecipeProvider provider, ItemLike result, ItemLike ingredient, String name) {
        ShapedRecipeBuilder.shaped(provider.items(), RecipeCategory.BUILDING_BLOCKS, result)
                .pattern("##")
                .pattern("##")
                .define('#', ingredient)
                .unlockedBy("has_" + name, provider.hasItem(ingredient))
                .save(provider.output(), NtalRecipeProvider.key(name));
    }

    private static void slabPair(NtalRecipeProvider provider, ItemLike result, ItemLike slab, String name) {
        ShapedRecipeBuilder.shaped(provider.items(), RecipeCategory.BUILDING_BLOCKS, result)
                .pattern("##")
                .define('#', slab)
                .unlockedBy("has_" + name, provider.hasItem(slab))
                .save(provider.output(), NtalRecipeProvider.key(name));
    }

    private static void voidCanvas(NtalRecipeProvider provider) {
        ShapedRecipeBuilder.shaped(provider.items(), RecipeCategory.MISC, ModItems.VOID_CANVAS.get())
                .pattern("LLL")
                .pattern("LLL")
                .define('L', ModItems.VOID_NETTLE_LEAF.get())
                .unlockedBy("has_void_nettle_leaf", provider.hasItem(ModItems.VOID_NETTLE_LEAF.get()))
                .save(provider.output(), NtalRecipeProvider.key("void_canvas"));
    }

    private static void cyanGunpowder(NtalRecipeProvider provider) {
        ShapelessRecipeBuilder.shapeless(provider.items(), RecipeCategory.MISC, ModItems.CYAN_GUNPOWDER.get(), 2)
                .requires(ModItems.NITRE.get())
                .requires(Items.GUNPOWDER, 2)
                .unlockedBy("has_nitre", provider.hasItem(ModItems.NITRE.get()))
                .save(provider.output(), NtalRecipeProvider.key("cyan_gunpowder"));
    }

    private static void crabCeviche(NtalRecipeProvider provider) {
        ShapelessRecipeBuilder.shapeless(provider.items(), RecipeCategory.FOOD, ModItems.CRAB_CEVICHE.get())
                .requires(ModItems.THORNY_ORANGE.get())
                .requires(ModItems.CRAB_MEAT.get())
                .unlockedBy("has_crab_meat", provider.hasItem(ModItems.CRAB_MEAT.get()))
                .save(provider.output(), NtalRecipeProvider.key("crab_ceviche"));
    }

    private static void skateboard(NtalRecipeProvider provider) {
        ShapedRecipeBuilder.shaped(provider.items(), RecipeCategory.TRANSPORTATION, ModItems.ENDER_FLOATING_SKATEBOARD.get())
                .pattern("LSL")
                .pattern("LAL")
                .pattern("LSL")
                .define('L', ModItems.VOID_CANVAS.get())
                .define('S', Items.END_STONE_BRICK_SLAB)
                .define('A', Items.SADDLE)
                .unlockedBy("has_void_canvas", provider.hasItem(ModItems.VOID_CANVAS.get()))
                .save(provider.output(), NtalRecipeProvider.key("ender_floating_skateboard"));
    }

    private static void activeRawBloodSliver(NtalRecipeProvider provider) {
        ShapelessRecipeBuilder.shapeless(provider.items(), RecipeCategory.MISC, ModItems.ACTIVE_RAW_BLOOD_SLIVER.get())
                .requires(ModItems.RAW_BLOOD_SLIVER.get())
                .requires(ModItems.BLOOD_BOTTLE.get(), 3)
                .unlockedBy("has_raw_blood_sliver", provider.hasItem(ModItems.RAW_BLOOD_SLIVER.get()))
                .save(provider.output(), NtalRecipeProvider.key("active_raw_blood_sliver"));
    }

    private static void bloodSilverTemplateCopy(NtalRecipeProvider provider) {
        ShapedRecipeBuilder.shaped(provider.items(), RecipeCategory.MISC, ModItems.BLOOD_SILVER_UPGRADE_SMITHING_TEMPLATE.get())
                .pattern("III")
                .pattern("ITI")
                .pattern("IMI")
                .define('I', Items.IRON_INGOT)
                .define('T', ModItems.BLOOD_SILVER_UPGRADE_SMITHING_TEMPLATE.get())
                .define('M', Items.TUFF)
                .unlockedBy("has_blood_silver_upgrade_smithing_template",
                        provider.hasItem(ModItems.BLOOD_SILVER_UPGRADE_SMITHING_TEMPLATE.get()))
                .save(provider.output(), NtalRecipeProvider.key("blood_silver_upgrade_smithing_template_copy"));
    }

    private static void bloodSilverIngotToNugget(NtalRecipeProvider provider) {
        ShapedRecipeBuilder.shaped(provider.items(), RecipeCategory.MISC, ModItems.BLOOD_SILVER_NUGGET.get(), 9)
                .pattern("X")
                .define('X', ModItems.BLOOD_SILVER_INGOT.get())
                .unlockedBy("has_blood_silver_ingot", provider.hasItem(ModItems.BLOOD_SILVER_INGOT.get()))
                .save(provider.output(), NtalRecipeProvider.key("blood_silver_ingot_to_nugget"));
    }

    private static void bloodSilverNuggetToIngot(NtalRecipeProvider provider) {
        ShapelessRecipeBuilder.shapeless(provider.items(), RecipeCategory.MISC, ModItems.BLOOD_SILVER_INGOT.get())
                .requires(ModItems.BLOOD_SILVER_NUGGET.get(), 9)
                .unlockedBy("has_blood_silver_nugget", provider.hasItem(ModItems.BLOOD_SILVER_NUGGET.get()))
                .save(provider.output(), NtalRecipeProvider.key("blood_silver_nugget_to_ingot"));
    }
}
