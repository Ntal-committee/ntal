package net.ntal.ntal.init.data.provider.recipe;

import net.minecraft.world.level.ItemLike;
import net.ntal.ntal.init.registry.ModBlockItems;

final class NtalStonecuttingRecipes {

    private NtalStonecuttingRecipes() {
    }

    static void generate(NtalRecipeProvider provider) {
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

        provider.stonecutting("polished_shale_from_shale_stonecutting", ModBlockItems.SHALE, ModBlockItems.POLISHED_SHALE, 1);
        provider.stonecutting("shale_bricks_from_polished_shale_stonecutting", ModBlockItems.POLISHED_SHALE, ModBlockItems.SHALE_BRICKS, 1);
        provider.stonecutting("chiseled_shale_bircks_from_shale_bricks_stonecutting", ModBlockItems.SHALE_BRICKS, ModBlockItems.CHISELED_SHALE_BRICKS, 1);
        provider.stonecutting("polished_dense_shale_from_dense_shale_stonecutting", ModBlockItems.DENSE_SHALE, ModBlockItems.POLISHED_DENSE_SHALE, 1);
        provider.stonecutting("dense_shale_bircks_from_polished_dense_shale_stonecutting", ModBlockItems.POLISHED_DENSE_SHALE, ModBlockItems.DENSE_SHALE_BRICKS, 1);
        provider.stonecutting("chiseled_dense_shale_bircks_from_dense_shale_bircks_stonecutting", ModBlockItems.DENSE_SHALE_BRICKS, ModBlockItems.CHISELED_DENSE_SHALE_BRICKS, 1);

        for (int i = 0; i < names.length; i++) {
            provider.stonecutting(names[i] + "_stairs_from_stonecutting", bases[i], stairs[i], 1);
            provider.stonecutting(names[i] + "_slab_from_stonecutting", bases[i], slabs[i], 2);
            provider.stonecutting(names[i] + "_wall_from_stonecutting", bases[i], walls[i], 1);
        }
    }
}
