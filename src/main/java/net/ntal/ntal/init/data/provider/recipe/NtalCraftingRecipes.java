package net.ntal.ntal.init.data.provider.recipe;

import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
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

        // 血银工具和盔甲都走锻造台，所以这里暂时没有材料组；
        // 以后有可以直接在工作台合成的材料时，在这里加 .tools(...)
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
    }

    private static void voidCanvas(NtalRecipeProvider provider) {
        ShapedRecipeBuilder.shaped(provider.items(), RecipeCategory.MISC, ModItems.VOID_CANVAS.get())
                .pattern("LLL")
                .pattern("LLL")
                .define('L', ModItems.VOID_NETTLE_LEAF.get())
                .unlockedBy("has_void_nettle_leaf", provider.hasItem(ModItems.VOID_NETTLE_LEAF.get()))
                .save(provider.output(), NtalRecipeProvider.key("void_canvas"));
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