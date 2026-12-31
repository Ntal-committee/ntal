package net.ntal.ntal.init.data.provider.recipe;

import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.ntal.ntal.init.registry.ModBlockItems;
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
        toughnessIngotFromBillet(provider);
        temperedGlassFromSand(provider);
        crabMeatCooking(provider);
        ancientBeastSteakCooking(provider);
        grimyLeadCooking(provider);
    }

    private static void grimyLeadCooking(NtalRecipeProvider provider) {
        // 粗秽铅 → 秽铅锭
        SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(ModItems.RAW_GRIMY_LEAD.get()),
                        RecipeCategory.MISC,
                        CookingBookCategory.MISC,
                        ModItems.GRIMY_LEAD_INGOT.get(),
                        3.0F,
                        200
                )
                .unlockedBy("has_raw_grimy_lead", provider.hasItem(ModItems.RAW_GRIMY_LEAD.get()))
                .save(provider.output(), NtalRecipeProvider.key("grimy_lead_ingot_from_raw_smelting"));

        SimpleCookingRecipeBuilder.blasting(
                        Ingredient.of(ModItems.RAW_GRIMY_LEAD.get()),
                        RecipeCategory.MISC,
                        CookingBookCategory.MISC,
                        ModItems.GRIMY_LEAD_INGOT.get(),
                        3.0F,
                        100
                )
                .unlockedBy("has_raw_grimy_lead", provider.hasItem(ModItems.RAW_GRIMY_LEAD.get()))
                .save(provider.output(), NtalRecipeProvider.key("grimy_lead_ingot_from_raw_blasting"));

        // 秽铅矿石（物品形式）→ 秽铅锭
        SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(ModBlockItems.GRIMY_LEAD_ORE.get()),
                        RecipeCategory.MISC,
                        CookingBookCategory.MISC,
                        ModItems.GRIMY_LEAD_INGOT.get(),
                        3.0F,
                        200
                )
                .unlockedBy("has_grimy_lead_ore", provider.hasItem(ModBlockItems.GRIMY_LEAD_ORE.get()))
                .save(provider.output(), NtalRecipeProvider.key("grimy_lead_ingot_from_ore_smelting"));

        SimpleCookingRecipeBuilder.blasting(
                        Ingredient.of(ModBlockItems.GRIMY_LEAD_ORE.get()),
                        RecipeCategory.MISC,
                        CookingBookCategory.MISC,
                        ModItems.GRIMY_LEAD_INGOT.get(),
                        3.0F,
                        100
                )
                .unlockedBy("has_grimy_lead_ore", provider.hasItem(ModBlockItems.GRIMY_LEAD_ORE.get()))
                .save(provider.output(), NtalRecipeProvider.key("grimy_lead_ingot_from_ore_blasting"));
    }

    private static void ancientBeastSteakCooking(NtalRecipeProvider provider) {
        SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(ModItems.ANCIENT_BEAST_STEAK.get()),
                        RecipeCategory.FOOD,
                        CookingBookCategory.MISC,
                        ModItems.COOKED_ANCIENT_BEAST_STEAK.get(),
                        0.35F,
                        200
                )
                .unlockedBy("has_ancient_beast_steak", provider.hasItem(ModItems.ANCIENT_BEAST_STEAK.get()))
                .save(provider.output(), NtalRecipeProvider.key("cooked_ancient_beast_steak_from_smelting"));

        SimpleCookingRecipeBuilder.smoking(
                        Ingredient.of(ModItems.ANCIENT_BEAST_STEAK.get()),
                        RecipeCategory.FOOD,
                        ModItems.COOKED_ANCIENT_BEAST_STEAK.get(),
                        0.35F,
                        100
                )
                .unlockedBy("has_ancient_beast_steak", provider.hasItem(ModItems.ANCIENT_BEAST_STEAK.get()))
                .save(provider.output(), NtalRecipeProvider.key("cooked_ancient_beast_steak_from_smoking"));

        SimpleCookingRecipeBuilder.campfireCooking(
                        Ingredient.of(ModItems.ANCIENT_BEAST_STEAK.get()),
                        RecipeCategory.FOOD,
                        ModItems.COOKED_ANCIENT_BEAST_STEAK.get(),
                        0.35F,
                        600
                )
                .unlockedBy("has_ancient_beast_steak", provider.hasItem(ModItems.ANCIENT_BEAST_STEAK.get()))
                .save(provider.output(), NtalRecipeProvider.key("cooked_ancient_beast_steak_from_campfire"));
    }

    private static void crabMeatCooking(NtalRecipeProvider provider) {
        SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(ModItems.CRAB_MEAT.get()),
                        RecipeCategory.FOOD,
                        CookingBookCategory.MISC,
                        ModItems.COOKED_CRAB_MEAT.get(),
                        0.35F,
                        200
                )
                .unlockedBy("has_crab_meat", provider.hasItem(ModItems.CRAB_MEAT.get()))
                .save(provider.output(), NtalRecipeProvider.key("cooked_crab_meat_from_smelting"));

        SimpleCookingRecipeBuilder.smoking(
                        Ingredient.of(ModItems.CRAB_MEAT.get()),
                        RecipeCategory.FOOD,
                        ModItems.COOKED_CRAB_MEAT.get(),
                        0.35F,
                        100
                )
                .unlockedBy("has_crab_meat", provider.hasItem(ModItems.CRAB_MEAT.get()))
                .save(provider.output(), NtalRecipeProvider.key("cooked_crab_meat_from_smoking"));

        SimpleCookingRecipeBuilder.campfireCooking(
                        Ingredient.of(ModItems.CRAB_MEAT.get()),
                        RecipeCategory.FOOD,
                        ModItems.COOKED_CRAB_MEAT.get(),
                        0.35F,
                        600
                )
                .unlockedBy("has_crab_meat", provider.hasItem(ModItems.CRAB_MEAT.get()))
                .save(provider.output(), NtalRecipeProvider.key("cooked_crab_meat_from_campfire"));
    }

    private static void toughnessIngotFromBillet(NtalRecipeProvider provider) {
        SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(ModBlockItems.TOUGHNESS_BILLET.get()),
                        RecipeCategory.MISC,
                        CookingBookCategory.MISC,
                        ModItems.TOUGHNESS_INGOT.get(),
                        0.7F,
                        200
                )
                .unlockedBy("has_toughness_billet", provider.hasItem(ModBlockItems.TOUGHNESS_BILLET.get()))
                .save(provider.output(), NtalRecipeProvider.key("toughness_ingot_from_smelting"));

        SimpleCookingRecipeBuilder.blasting(
                        Ingredient.of(ModBlockItems.TOUGHNESS_BILLET.get()),
                        RecipeCategory.MISC,
                        CookingBookCategory.MISC,
                        ModItems.TOUGHNESS_INGOT.get(),
                        0.7F,
                        100
                )
                .unlockedBy("has_toughness_billet", provider.hasItem(ModBlockItems.TOUGHNESS_BILLET.get()))
                .save(provider.output(), NtalRecipeProvider.key("toughness_ingot_from_blasting"));
    }

    private static void temperedGlassFromSand(NtalRecipeProvider provider) {
        SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(ModBlockItems.STEMQUARTZ_SAND.get()),
                        RecipeCategory.BUILDING_BLOCKS,
                        CookingBookCategory.BLOCKS,
                        ModBlockItems.TEMPERED_GLASS.get(),
                        0.1F,
                        200
                )
                .unlockedBy("has_stemnquartz_sand", provider.hasItem(ModBlockItems.STEMQUARTZ_SAND.get()))
                .save(provider.output(), NtalRecipeProvider.key("tempered_glass_from_smelting"));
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
