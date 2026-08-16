package net.ntal.ntal.init.data.provider.recipe;

import net.minecraft.advancements.Criterion;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.SingleItemRecipeBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.ntal.ntal.NtalMod;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

/**
 * Ntal 配方主入口。
 *
 * <p>本身只负责调度，具体配方按类型拆到各个生成器类里：</p>
 * <ul>
 *     <li>{@link NtalCraftingRecipes}：工作台</li>
 *     <li>{@link NtalCookingRecipes}：熔炉/高炉/烟熏炉/营火</li>
 *     <li>{@link NtalSmithingRecipes}：锻造台</li>
 *     <li>{@link NtalStonecuttingRecipes}：切石机</li>
 *     <li>{@link NtalBrewingRecipes}：酿造台（事件注册，不是 JSON）</li>
 * </ul>
 */
public class NtalRecipeProvider extends RecipeProvider {

    protected NtalRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    @Override
    protected void buildRecipes() {
        NtalCraftingRecipes.generate(this);
        NtalCookingRecipes.generate(this);
        NtalSmithingRecipes.generate(this);
        NtalStonecuttingRecipes.generate(this);
    }

    public HolderGetter<Item> items() {
        return this.items;
    }

    public RecipeOutput output() {
        return this.output;
    }

    public Criterion<?> hasItem(ItemLike item) {
        return has(item);
    }

    public void stairs(String name, ItemLike result, ItemLike base) {
        stairBuilder(result, Ingredient.of(base))
                .unlockedBy("has_" + name, has(base))
                .save(output, key(name));
    }

    public void slab(String name, ItemLike result, ItemLike base) {
        slabBuilder(RecipeCategory.BUILDING_BLOCKS, result, Ingredient.of(base))
                .unlockedBy("has_" + name, has(base))
                .save(output, key(name));
    }

    public void wall(String name, ItemLike result, ItemLike base) {
        wallBuilder(RecipeCategory.BUILDING_BLOCKS, result, Ingredient.of(base))
                .unlockedBy("has_" + name, has(base))
                .save(output, key(name));
    }

    public void stonecutting(String name, ItemLike base, ItemLike result, int count) {
        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(base),
                        RecipeCategory.BUILDING_BLOCKS,
                        result,
                        count
                )
                .unlockedBy("has_" + name, has(base))
                .save(output, key(name));
    }

    public static ResourceKey<Recipe<?>> key(String name) {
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
