package net.ntal.ntal.init.data.provider.recipe;

import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.ntal.ntal.init.registry.ModItems;

/**
 * 熔炉类配方生成器：熔炉、高炉、烟熏炉、营火。
 */
final class NtalCookingRecipes {

    private NtalCookingRecipes() {
    }

    static void generate(NtalRecipeProvider provider) {
        silverIngotFromRaw(provider);
        bloodSilverIngotFromActiveRaw(provider);
    }

    private static void silverIngotFromRaw(NtalRecipeProvider provider) {
        SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(ModItems.RAW_BLOOD_SLIVER.get()),
                        RecipeCategory.MISC,
                        CookingBookCategory.MISC,
                        ModItems.SILVER_INGOT.get(),
                        0.7F,
                        200
                )
                .unlockedBy("has_raw_blood_sliver", provider.hasItem(ModItems.RAW_BLOOD_SLIVER.get()))
                .save(provider.output(), NtalRecipeProvider.key("silver_ingot_from_smelting"));

        SimpleCookingRecipeBuilder.blasting(
                        Ingredient.of(ModItems.RAW_BLOOD_SLIVER.get()),
                        RecipeCategory.MISC,
                        CookingBookCategory.MISC,
                        ModItems.SILVER_INGOT.get(),
                        0.7F,
                        100
                )
                .unlockedBy("has_raw_blood_sliver", provider.hasItem(ModItems.RAW_BLOOD_SLIVER.get()))
                .save(provider.output(), NtalRecipeProvider.key("silver_ingot_from_blasting"));
    }

    private static void bloodSilverIngotFromActiveRaw(NtalRecipeProvider provider) {
        SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(ModItems.ACTIVE_RAW_BLOOD_SLIVER.get()),
                        RecipeCategory.MISC,
                        CookingBookCategory.MISC,
                        ModItems.BLOOD_SILVER_INGOT.get(),
                        0.7F,
                        200
                )
                .unlockedBy("has_active_raw_blood_sliver", provider.hasItem(ModItems.ACTIVE_RAW_BLOOD_SLIVER.get()))
                .save(provider.output(), NtalRecipeProvider.key("blood_silver_ingot_from_smelting"));

        SimpleCookingRecipeBuilder.blasting(
                        Ingredient.of(ModItems.ACTIVE_RAW_BLOOD_SLIVER.get()),
                        RecipeCategory.MISC,
                        CookingBookCategory.MISC,
                        ModItems.BLOOD_SILVER_INGOT.get(),
                        0.7F,
                        100
                )
                .unlockedBy("has_active_raw_blood_sliver", provider.hasItem(ModItems.ACTIVE_RAW_BLOOD_SLIVER.get()))
                .save(provider.output(), NtalRecipeProvider.key("blood_silver_ingot_from_blasting"));
    }
}
