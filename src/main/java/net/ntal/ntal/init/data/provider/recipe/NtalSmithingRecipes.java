package net.ntal.ntal.init.data.provider.recipe;

import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.ntal.ntal.init.registry.ModItems;

/**
 * 锻造台配方生成器：模板 + 基础物品 + 材料 = 新物品。
 */
final class NtalSmithingRecipes {

    private NtalSmithingRecipes() {
    }

    private enum BloodSilverArmor {
        HELMET(Items.IRON_HELMET, ModItems.BLOOD_SILVER_HELMET.get()),
        CHESTPLATE(Items.IRON_CHESTPLATE, ModItems.BLOOD_SILVER_CHESTPLATE.get()),
        LEGGINGS(Items.IRON_LEGGINGS, ModItems.BLOOD_SILVER_LEGGINGS.get()),
        BOOTS(Items.IRON_BOOTS, ModItems.BLOOD_SILVER_BOOTS.get());

        final Item base;
        final Item result;

        BloodSilverArmor(Item base, Item result) {
            this.base = base;
            this.result = result;
        }
    }

    private enum ToughnessArmor {
        HELMET(Items.NETHERITE_HELMET, ModItems.TOUGHNESS_HELMET.get()),
        CHESTPLATE(Items.NETHERITE_CHESTPLATE, ModItems.TOUGHNESS_CHESTPLATE.get()),
        LEGGINGS(Items.NETHERITE_LEGGINGS, ModItems.TOUGHNESS_LEGGINGS.get()),
        BOOTS(Items.NETHERITE_BOOTS, ModItems.TOUGHNESS_BOOTS.get());

        final Item base;
        final Item result;

        ToughnessArmor(Item base, Item result) {
            this.base = base;
            this.result = result;
        }
    }

    static void generate(NtalRecipeProvider provider) {
        bloodSilverTools(provider);
        bloodSilverArmor(provider);
        toughnessArmor(provider);
    }

    private static void bloodSilverTools(NtalRecipeProvider provider) {
        upgrade(
                provider,
                "blood_silver_sword_smithing",
                ModItems.BLOOD_SILVER_UPGRADE_SMITHING_TEMPLATE.get(),
                ModItems.BLOOD_SILVER_INGOT.get(),
                Items.IRON_SWORD,
                ModItems.BLOOD_SILVER_SWORD.get(),
                RecipeCategory.COMBAT
        );
        upgrade(
                provider,
                "blood_silver_pickaxe_smithing",
                ModItems.BLOOD_SILVER_UPGRADE_SMITHING_TEMPLATE.get(),
                ModItems.BLOOD_SILVER_INGOT.get(),
                Items.IRON_PICKAXE,
                ModItems.BLOOD_SILVER_PICKAXE.get(),
                RecipeCategory.TOOLS
        );
        upgrade(
                provider,
                "blood_silver_axe_smithing",
                ModItems.BLOOD_SILVER_UPGRADE_SMITHING_TEMPLATE.get(),
                ModItems.BLOOD_SILVER_INGOT.get(),
                Items.IRON_AXE,
                ModItems.BLOOD_SILVER_AXE.get(),
                RecipeCategory.TOOLS
        );
        upgrade(
                provider,
                "blood_silver_shovel_smithing",
                ModItems.BLOOD_SILVER_UPGRADE_SMITHING_TEMPLATE.get(),
                ModItems.BLOOD_SILVER_INGOT.get(),
                Items.IRON_SHOVEL,
                ModItems.BLOOD_SILVER_SHOVEL.get(),
                RecipeCategory.TOOLS
        );
        upgrade(
                provider,
                "blood_silver_hoe_smithing",
                ModItems.BLOOD_SILVER_UPGRADE_SMITHING_TEMPLATE.get(),
                ModItems.BLOOD_SILVER_INGOT.get(),
                Items.IRON_HOE,
                ModItems.BLOOD_SILVER_HOE.get(),
                RecipeCategory.TOOLS
        );
        upgrade(
                provider,
                "blood_silver_spear_smithing",
                ModItems.BLOOD_SILVER_UPGRADE_SMITHING_TEMPLATE.get(),
                ModItems.BLOOD_SILVER_INGOT.get(),
                Items.IRON_SPEAR,
                ModItems.BLOOD_SILVER_SPEAR.get(),
                RecipeCategory.COMBAT
        );
        /*upgrade(
                provider,
                "blood_silver_whip_smithing",
                ModItems.BLOOD_SILVER_UPGRADE_SMITHING_TEMPLATE.get(),
                ModItems.BLOOD_SILVER_INGOT.get(),
                Items.IRON_SWORD,
                ModItems.BLOOD_SILVER_WHIP.get(),
                RecipeCategory.COMBAT
        );*/
    }

    private static void bloodSilverArmor(NtalRecipeProvider provider) {
        for (BloodSilverArmor armor : BloodSilverArmor.values()) {
            upgrade(
                    provider,
                    "blood_silver_" + armor.name().toLowerCase() + "_smithing",
                    ModItems.BLOOD_SILVER_UPGRADE_SMITHING_TEMPLATE.get(),
                    ModItems.BLOOD_SILVER_INGOT.get(),
                    armor.base,
                    armor.result,
                    RecipeCategory.COMBAT
            );
        }
    }

    private static void toughnessArmor(NtalRecipeProvider provider) {
        for (ToughnessArmor armor : ToughnessArmor.values()) {
            upgrade(
                    provider,
                    "toughness_" + armor.name().toLowerCase() + "_smithing",
                    ModItems.TOUGHNESS_UPGRADE_SMITHING_TEMPLATE.get(),
                    ModItems.TOUGHNESS_INGOT.get(),
                    armor.base,
                    armor.result,
                    RecipeCategory.COMBAT
            );
        }
    }

    private static void upgrade(NtalRecipeProvider provider, String id, Item template, Item addition,
                                Item base, Item result, RecipeCategory category) {
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(template),
                        Ingredient.of(base),
                        Ingredient.of(addition),
                        category,
                        result
                )
                .unlocks("has_" + id.replace("_smithing", ""), provider.hasItem(template))
                .save(provider.output(), NtalRecipeProvider.key(id));
    }
}
