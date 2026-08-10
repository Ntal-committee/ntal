package net.ntal.ntal.init.data.provider;

import com.google.gson.JsonObject;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.ntal.ntal.NtalMod;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Ntal 方块状态与方块模型 Provider。
 *
 * <p>模仿 {@code AvaritiaBlockStateProvider} 的职责：为 ntal 命名空间下所有已注册
 * 方块生成 {@code assets/ntal/blockstates/<name>.json} 和
 * {@code assets/ntal/models/block/<name>.json}。</p>
 *
 * <p>当前只做最简单的 cube_all 占位模型；有朝向、开关、自定义模型时，
 * 请改用 26.1.x 的 {@code MultiVariantGenerator}/{@code PropertyDispatch} 写法。</p>
 */
public class NtalBlockStateProvider implements DataProvider {

    private final PackOutput.PathProvider blockStatePathProvider;
    private final PackOutput.PathProvider modelPathProvider;

    public NtalBlockStateProvider(PackOutput output) {
        this.blockStatePathProvider = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "blockstates");
        this.modelPathProvider = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "models");
    }

    @Override
    public @NotNull CompletableFuture<?> run(@NotNull CachedOutput output) {
        List<CompletableFuture<?>> futures = new ArrayList<>();
        BuiltInRegistries.BLOCK.forEach(block -> {
            Identifier key = BuiltInRegistries.BLOCK.getKey(block);
            if (!NtalMod.MODID.equals(key.getNamespace())) {
                return;
            }
            String path = key.getPath();
            Identifier model = Identifier.fromNamespaceAndPath(NtalMod.MODID, "block/" + path);
            futures.add(DataProvider.saveStable(output, blockStateJson(key, model), this.blockStatePathProvider.json(key)));
            futures.add(DataProvider.saveStable(output, blockModel(path, model), this.modelPathProvider.json(model)));

            if (path.equals("void_nettle_root") || path.equals("void_nettle_stem")) {
                Identifier topModel = Identifier.fromNamespaceAndPath(NtalMod.MODID, "block/" + path + "_top");
                futures.add(DataProvider.saveStable(
                        output,
                        crossModel(textureFor(path + "_top")),
                        this.modelPathProvider.json(topModel)
                ));
            }
        });
        return CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new));
    }

    @Override
    public @NotNull String getName() {
        return "Ntal BlockStates";
    }

    private static JsonObject blockStateJson(Identifier blockKey, Identifier model) {
        String path = blockKey.getPath();
        if (path.equals("void_nettle_root")) {
            return plantVariants(model, "void_nettle_root", "top");
        }
        if (path.equals("void_nettle_stem")) {
            return plantVariants(model, "void_nettle_stem", "top");
        }
        if (path.equals("climbing_vine_end_stone")) {
            return growthVariants(model);
        }
        if (path.endsWith("_bud") || path.equals("small_stemnquartz_bud") || path.equals("large_stemnquartz_bud")) {
            return clusterVariants(model);
        }

        JsonObject variants = new JsonObject();
        JsonObject variant = new JsonObject();
        variant.addProperty("model", model.toString());
        variants.add("", variant);
        JsonObject root = new JsonObject();
        root.add("variants", variants);
        return root;
    }

    private static JsonObject growthVariants(Identifier model) {
        JsonObject variants = new JsonObject();
        for (int growth = 0; growth <= 2; growth++) {
            JsonObject variant = new JsonObject();
            variant.addProperty("model", model.toString());
            variants.add("growth=" + growth, variant);
        }
        JsonObject root = new JsonObject();
        root.add("variants", variants);
        return root;
    }

    private static JsonObject plantVariants(Identifier model, String path, String topProperty) {
        JsonObject variants = new JsonObject();
        JsonObject normal = new JsonObject();
        normal.addProperty("model", model.toString());
        JsonObject top = new JsonObject();
        top.addProperty("model", Identifier.fromNamespaceAndPath(NtalMod.MODID, "block/" + path + "_top").toString());

        if (path.equals("void_nettle_root")) {
            for (int growth = 0; growth <= 2; growth++) {
                variants.add("top=false,growth=" + growth, normal);
                variants.add("top=true,growth=" + growth, top);
            }
        } else {
            variants.add("top=false", normal);
            variants.add("top=true", top);
        }

        JsonObject root = new JsonObject();
        root.add("variants", variants);
        return root;
    }

    private static JsonObject clusterVariants(Identifier model) {
        JsonObject variants = new JsonObject();
        String[] faces = {"down", "east", "north", "south", "up", "west"};
        int[] x = {180, 90, 90, 90, 0, 90};
        int[] y = {0, 90, 0, 180, 0, 270};
        for (int i = 0; i < faces.length; i++) {
            JsonObject variant = new JsonObject();
            variant.addProperty("model", model.toString());
            if (x[i] != 0) variant.addProperty("x", x[i]);
            if (y[i] != 0) variant.addProperty("y", y[i]);
            variants.add("facing=" + faces[i] + ",waterlogged=false", variant);
            variants.add("facing=" + faces[i] + ",waterlogged=true", variant);
        }
        JsonObject root = new JsonObject();
        root.add("variants", variants);
        return root;
    }

    private static JsonObject blockModel(String path, Identifier model) {
        if (path.equals("shale") || path.equals("dense_shale")) {
            JsonObject root = new JsonObject();
            root.addProperty("parent", "minecraft:block/cube_bottom_top");
            JsonObject textures = new JsonObject();
            textures.addProperty("top", textureFor(path + "_top").toString());
            textures.addProperty("bottom", textureFor(path + "_top").toString());
            textures.addProperty("side", textureFor(path).toString());
            root.add("textures", textures);
            return root;
        }
        if (path.equals("void_nettle_root") || path.equals("void_nettle_stem")) {
            return crossModel(textureFor(path));
        }
        if (path.endsWith("_bud") || path.equals("small_stemnquartz_bud") || path.equals("large_stemnquartz_bud")) {
            JsonObject root = crossModel(textureFor(path));
            root.addProperty("ambientocclusion", false);
            return root;
        }
        return cubeAllModel(model);
    }

    private static JsonObject crossModel(Identifier texture) {
        JsonObject root = new JsonObject();
        root.addProperty("parent", "minecraft:block/cross");
        root.addProperty("render_type", "minecraft:cutout");
        JsonObject textures = new JsonObject();
        textures.addProperty("cross", texture.toString());
        root.add("textures", textures);
        return root;
    }

    private static Identifier textureFor(String path) {
        String folder = "block/";
        if (path.startsWith("climbing_vine")
                || path.equals("shale")
                || path.equals("dense_shale")
                || path.startsWith("shale_top")
                || path.startsWith("dense_shale_top")
                || path.equals("stemnquartz_sand")) {
            folder = "block/nature/";
        } else if (path.startsWith("void_nettle")) {
            folder = "block/plants/";
        } else {
            folder = "block/ores/";
        }
        return Identifier.fromNamespaceAndPath(NtalMod.MODID, folder + path);
    }

    private static JsonObject cubeAllModel(Identifier model) {
        JsonObject root = new JsonObject();
        root.addProperty("parent", "minecraft:block/cube_all");
        JsonObject textures = new JsonObject();
        String path = model.getPath().substring("block/".length());
        textures.addProperty("all", textureFor(path).toString());
        root.add("textures", textures);
        return root;
    }
}
