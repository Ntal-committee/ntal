package net.ntal.ntal.init.data.provider.recipe;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.ntal.ntal.NtalMod;
import net.ntal.ntal.init.registry.ModItems;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

/**
 * Ntal 正式配方 Provider。
 *
 * <p>模仿 Re-Avaritia 的 {@code AvaritiaRecipeProvider}：继承原版
 * {@link RecipeProvider}，通过 {@link RecipeOutput} 输出配方 JSON。
 * {@link Runner} 是 26.1.x 推荐的延迟初始化入口。</p>
 */
public class NtalRecipeProvider extends RecipeProvider {

    protected NtalRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    @Override
    protected void buildRecipes() {
        addBloodSilverSmithingRecipes();
        addPortContentRecipes();
    }

    private void addPortContentRecipes() {
        ShapedRecipeBuilder.shaped(this.items, RecipeCategory.MISC, ModItems.VOID_CANVAS.get())
                .pattern("LLL")
                .pattern("LLL")
                .define('L', ModItems.VOID_NETTLE_LEAF.get())
                .unlockedBy("has_void_nettle_leaf", has(ModItems.VOID_NETTLE_LEAF.get()))
                .save(this.output, key("void_canvas"));

        ShapedRecipeBuilder.shaped(this.items, RecipeCategory.TRANSPORTATION, ModItems.ENDER_FLOATING_SKATEBOARD.get())
                .pattern("LSL")
                .pattern("LAL")
                .pattern("LSL")
                .define('L', ModItems.VOID_CANVAS.get())
                .define('S', Items.END_STONE_BRICK_SLAB)
                .define('A', Items.SADDLE)
                .unlockedBy("has_void_canvas", has(ModItems.VOID_CANVAS.get()))
                .save(this.output, key("ender_floating_skateboard"));
    }

    private void addBloodSilverSmithingRecipes() {
        Item template = BuiltInRegistries.ITEM.getValue(
                Identifier.fromNamespaceAndPath(NtalMod.MODID, "blood_silver_upgrade_template"));
        Item ingot = BuiltInRegistries.ITEM.getValue(
                Identifier.fromNamespaceAndPath(NtalMod.MODID, "blood_silver_ingot"));
        if (template == null || template == Items.AIR || ingot == null || ingot == Items.AIR) {
            return;
        }

        addSmithing(template, ingot, Items.IRON_SWORD, ModItems.BLOOD_SILVER_SWORD.get(), RecipeCategory.COMBAT);
        addSmithing(template, ingot, Items.IRON_PICKAXE, ModItems.BLOOD_SILVER_PICKAXE.get(), RecipeCategory.TOOLS);
        addSmithing(template, ingot, Items.IRON_AXE, ModItems.BLOOD_SILVER_AXE.get(), RecipeCategory.TOOLS);
        addSmithing(template, ingot, Items.IRON_SHOVEL, ModItems.BLOOD_SILVER_SHOVEL.get(), RecipeCategory.TOOLS);
        addSmithing(template, ingot, Items.IRON_HOE, ModItems.BLOOD_SILVER_HOE.get(), RecipeCategory.TOOLS);
        addSmithing(template, ingot, Items.IRON_SWORD, ModItems.BLOOD_SILVER_SPEAR.get(), RecipeCategory.COMBAT);
        addSmithing(template, ingot, Items.IRON_SWORD, ModItems.BLOOD_SILVER_WHIP.get(), RecipeCategory.COMBAT);
    }

    private void addSmithing(Item template, Item addition, Item base, Item result, RecipeCategory category) {
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(template),
                        Ingredient.of(base),
                        Ingredient.of(addition),
                        category,
                        result
                )
                .unlocks("has_" + template.getDescriptionId().replace(':', '_'),
                        has(template))
                .save(this.output, key(result.getDescriptionId().replace("item.ntal.", "blood_silver_")));
    }

    private static ResourceKey<Recipe<?>> key(String name) {
        return ResourceKey.create(
                Registries.RECIPE,
                Identifier.fromNamespaceAndPath(NtalMod.MODID, name)
        );
    }

    /**
     * 26.1.x 数据生成入口。原版 RecipeProvider 需要通过 Runner 延迟拿到注册表和输出。
     */
    public static class Runner extends RecipeProvider.Runner {

        public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
            super(output, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
            return new NtalRecipeProvider(registries, output);
        }

        @Override
        public @NotNull String getName() {
            return "Ntal Recipes";
        }
    }
}
