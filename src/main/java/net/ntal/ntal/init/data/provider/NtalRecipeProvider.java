package net.ntal.ntal.init.data.provider;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.ntal.ntal.NtalMod;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

/**
 * Ntal 旧版配方 Provider 参考文件。
 *
 * <p>Re-Avaritia 的 provider 目录里也保留了一个旧版 {@code AvaritiaRecipeProvider}，
 * 这里对应保留一个轻量参考。实际数据生成入口注册的是
 * {@code net.ntal.ntal.init.data.provider.recipe.NtalRecipeProvider.Runner}，
 * 这个类仅用于模仿文件结构，不参与注册。</p>
 */
public class NtalRecipeProvider implements DataProvider {

    private final PackOutput.PathProvider pathProvider;

    public NtalRecipeProvider(PackOutput output) {
        this.pathProvider = output.createPathProvider(PackOutput.Target.DATA_PACK, "recipe");
    }

    @Override
    public @NotNull CompletableFuture<?> run(@NotNull CachedOutput output) {
        return DataProvider.saveStable(
                output,
                exampleRecipe(),
                this.pathProvider.json(Identifier.fromNamespaceAndPath(NtalMod.MODID, "example_legacy_recipe"))
        );
    }

    @Override
    public @NotNull String getName() {
        return "Ntal Legacy Recipes";
    }

    private static JsonObject exampleRecipe() {
        JsonObject json = new JsonObject();
        json.addProperty("type", "minecraft:crafting_shaped");

        JsonArray pattern = new JsonArray();
        pattern.add(" X ");
        pattern.add("XXX");
        pattern.add(" X ");
        json.add("pattern", pattern);

        JsonObject key = new JsonObject();
        key.addProperty("X", "minecraft:gold_ingot");
        json.add("key", key);

        JsonObject result = new JsonObject();
        result.addProperty("id", "minecraft:diamond");
        json.add("result", result);
        return json;
    }
}
