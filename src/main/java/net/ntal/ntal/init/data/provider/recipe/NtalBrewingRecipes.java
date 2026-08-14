package net.ntal.ntal.init.data.provider.recipe;

import net.minecraft.world.item.alchemy.PotionBrewing;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;

/**
 * 酿造台配方注册器。
 *
 * <p>酿造配方不是数据 JSON，而是通过 NeoForge 的
 * {@link RegisterBrewingRecipesEvent} 在启动时注册。</p>
 */
public final class NtalBrewingRecipes {

    private NtalBrewingRecipes() {
    }

    public static void register(RegisterBrewingRecipesEvent event) {
        PotionBrewing.Builder builder = event.getBuilder();

        // 示例：普通水瓶 + 物品 -> 夜视药水
        // builder.addStartMix(ModItems.EXAMPLE_ITEM.get(), net.minecraft.world.item.alchemy.Potions.NIGHT_VISION);

        // 示例：粗制药水 + 物品 -> 治疗药水
        // builder.addMix(
        //         net.minecraft.world.item.alchemy.Potions.AWKWARD,
        //         ModItems.EXAMPLE_ITEM.get(),
        //         net.minecraft.world.item.alchemy.Potions.HEALING
        // );

        // 示例：自定义容器转换
        // builder.addContainerRecipe(
        //         net.minecraft.world.item.Items.GLASS_BOTTLE,
        //         ModItems.EXAMPLE_ITEM.get(),
        //         net.minecraft.world.item.Items.POTION
        // );
    }
}
