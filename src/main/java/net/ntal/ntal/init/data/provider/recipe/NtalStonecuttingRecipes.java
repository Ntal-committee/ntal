package net.ntal.ntal.init.data.provider.recipe;

/**
 * 切石机配方生成器。
 */
final class NtalStonecuttingRecipes {

    private NtalStonecuttingRecipes() {
    }

    static void generate(NtalRecipeProvider provider) {
        // 示例，以后有切石配方时在这里加：
        // SingleItemRecipeBuilder.stonecutting(
        //         Ingredient.of(ModBlocks.EXAMPLE_STONE.get()),
        //         RecipeCategory.BUILDING_BLOCKS,
        //         ModBlocks.EXAMPLE_SLAB.get(),
        //         2
        // )
        //         .unlockedBy("has_stone", provider.hasItem(ModBlocks.EXAMPLE_STONE.get()))
        //         .save(provider.output(), NtalRecipeProvider.key("example_slab_from_stonecutting"));
    }
}
