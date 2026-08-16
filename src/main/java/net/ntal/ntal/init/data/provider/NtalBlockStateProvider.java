package net.ntal.ntal.init.data.provider;

import com.google.gson.JsonArray;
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
            addExtraModels(output, futures, path);
        });
        return CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new));
    }

    @Override
    public @NotNull String getName() {
        return "Ntal BlockStates";
    }

    private void addExtraModels(CachedOutput output, List<CompletableFuture<?>> futures, String path) {
        if (path.endsWith("_stairs")) {
            String base = stripVariant(path);
            saveModel(output, futures, base + "_stairs_inner", stairsModel(base, "stairs_inner"));
            saveModel(output, futures, base + "_stairs_outer", stairsModel(base, "stairs_outer"));
        } else if (path.endsWith("_slab")) {
            String base = stripVariant(path);
            saveModel(output, futures, base + "_slab_top", slabModel(base, "slab_top"));
        } else if (path.endsWith("_wall")) {
            String base = stripVariant(path);
            saveModel(output, futures, base + "_wall_post", wallModel(base, "template_wall_post"));
            saveModel(output, futures, base + "_wall_side", wallModel(base, "template_wall_side"));
            saveModel(output, futures, base + "_wall_side_tall", wallModel(base, "template_wall_side_tall"));
        } else if (path.equals("void_nettle_root") || path.equals("void_nettle_stem")) {
            saveModel(output, futures, path + "_top", crossModel(textureFor(path + "_top")));
        }
    }

    private void saveModel(CachedOutput output, List<CompletableFuture<?>> futures, String path, JsonObject model) {
        Identifier id = Identifier.fromNamespaceAndPath(NtalMod.MODID, "block/" + path);
        futures.add(DataProvider.saveStable(output, model, this.modelPathProvider.json(id)));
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
        if (path.endsWith("_stairs")) {
            return stairsVariants(path);
        }
        if (path.endsWith("_slab")) {
            return slabVariants(path);
        }
        if (path.endsWith("_wall")) {
            return wallVariants(path);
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

    private static JsonObject stairsVariants(String path) {
        String base = stripVariant(path);
        String[] directions = {"east", "north", "south", "west"};
        String[] shapes = {"inner_left", "inner_right", "outer_left", "outer_right", "straight"};
        int[][] bottomY = {
                {270, 0, 270, 0, 0},
                {180, 270, 180, 270, 270},
                {0, 90, 0, 90, 90},
                {90, 180, 90, 180, 180}
        };
        int[][] topY = {
                {0, 90, 0, 90, 0},
                {270, 0, 270, 0, 270},
                {90, 180, 90, 180, 90},
                {180, 270, 180, 270, 180}
        };

        JsonObject variants = new JsonObject();
        for (int d = 0; d < directions.length; d++) {
            for (int s = 0; s < shapes.length; s++) {
                String modelType = s < 2 ? "stairs_inner" : s < 4 ? "stairs_outer" : "stairs";
                addStairsVariant(variants, base, directions[d], "bottom", shapes[s], modelType, 0, bottomY[d][s]);
                addStairsVariant(variants, base, directions[d], "top", shapes[s], modelType, 180, topY[d][s]);
            }
        }

        JsonObject root = new JsonObject();
        root.add("variants", variants);
        return root;
    }

    private static void addStairsVariant(JsonObject variants, String base, String facing, String half, String shape,
                                         String modelType, int x, int y) {
        JsonObject variant = new JsonObject();
        variant.addProperty("model", Identifier.fromNamespaceAndPath(NtalMod.MODID, "block/" + base + "_" + modelType).toString());
        variant.addProperty("uvlock", true);
        if (x != 0) variant.addProperty("x", x);
        if (y != 0) variant.addProperty("y", y);
        variants.add("facing=" + facing + ",half=" + half + ",shape=" + shape, variant);
    }

    private static JsonObject slabVariants(String path) {
        String base = stripVariant(path);
        JsonObject variants = new JsonObject();
        variants.add("type=bottom", variantModel(base + "_slab"));
        variants.add("type=double", variantModel(base));
        variants.add("type=top", variantModel(base + "_slab_top"));
        JsonObject root = new JsonObject();
        root.add("variants", variants);
        return root;
    }

    private static JsonObject wallVariants(String path) {
        String base = stripVariant(path);
        JsonArray multipart = new JsonArray();
        multipart.add(wallPart(Identifier.fromNamespaceAndPath(NtalMod.MODID, "block/" + base + "_wall_post").toString(), "up", "true", 0));
        addWallSides(multipart, base, "low", "wall_side");
        addWallSides(multipart, base, "tall", "wall_side_tall");
        JsonObject root = new JsonObject();
        root.add("multipart", multipart);
        return root;
    }

    private static void addWallSides(JsonArray multipart, String base, String value, String template) {
        String model = Identifier.fromNamespaceAndPath(NtalMod.MODID, "block/" + base + "_" + template).toString();
        String[] directions = {"north", "east", "south", "west"};
        int[] y = {0, 90, 180, 270};
        for (int i = 0; i < directions.length; i++) {
            multipart.add(wallPart(model, directions[i], value, y[i]));
        }
    }

    private static JsonObject wallPart(String model, String property, String value, int y) {
        JsonObject apply = new JsonObject();
        apply.addProperty("model", model);
        apply.addProperty("uvlock", true);
        if (y != 0) apply.addProperty("y", y);
        JsonObject when = new JsonObject();
        when.addProperty(property, value);
        JsonObject part = new JsonObject();
        part.add("apply", apply);
        part.add("when", when);
        return part;
    }

    private static JsonObject variantModel(String model) {
        JsonObject variant = new JsonObject();
        variant.addProperty("model", Identifier.fromNamespaceAndPath(NtalMod.MODID, "block/" + model).toString());
        return variant;
    }

    private static JsonObject blockModel(String path, Identifier model) {
        if (path.equals("shale") || path.equals("dense_shale") || path.equals("toughness_billet")) {
            return cubeBottomTopModel(path);
        }
        if (path.equals("tempered_glass")) {
            JsonObject root = cubeAllModel(model);
            root.addProperty("render_type", "minecraft:cutout");
            return root;
        }
        if (path.endsWith("_stairs")) {
            return stairsModel(stripVariant(path), "stairs");
        }
        if (path.endsWith("_slab")) {
            return slabModel(stripVariant(path), "slab");
        }
        if (path.endsWith("_wall")) {
            return wallInventoryModel(stripVariant(path));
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

    private static JsonObject cubeBottomTopModel(String path) {
        JsonObject root = new JsonObject();
        root.addProperty("parent", "minecraft:block/cube_bottom_top");
        JsonObject textures = new JsonObject();
        String top = path.equals("toughness_billet") ? "toughness_billet_top" : path + "_top";
        String side = path.equals("toughness_billet") ? "toughness_billet_side" : path;
        textures.addProperty("top", textureFor(top).toString());
        textures.addProperty("bottom", textureFor(top).toString());
        textures.addProperty("side", textureFor(side).toString());
        root.add("textures", textures);
        return root;
    }

    private static JsonObject stairsModel(String base, String modelType) {
        JsonObject root = new JsonObject();
        root.addProperty("parent", "minecraft:block/" + modelType);
        root.add("textures", blockTextures(base));
        return root;
    }

    private static JsonObject slabModel(String base, String modelType) {
        JsonObject root = new JsonObject();
        root.addProperty("parent", "minecraft:block/" + modelType);
        root.add("textures", blockTextures(base));
        return root;
    }

    private static JsonObject wallModel(String base, String template) {
        JsonObject root = new JsonObject();
        root.addProperty("parent", "minecraft:block/" + template);
        JsonObject textures = new JsonObject();
        textures.addProperty("wall", textureFor(base).toString());
        textures.addProperty("particle", textureFor(base).toString());
        root.add("textures", textures);
        return root;
    }

    private static JsonObject wallInventoryModel(String base) {
        JsonObject root = new JsonObject();
        root.addProperty("parent", "minecraft:block/wall_inventory");
        JsonObject textures = new JsonObject();
        textures.addProperty("wall", textureFor(base).toString());
        root.add("textures", textures);
        return root;
    }

    private static JsonObject blockTextures(String base) {
        JsonObject textures = new JsonObject();
        if (base.equals("shale") || base.equals("dense_shale")) {
            String top = textureFor(base + "_top").toString();
            textures.addProperty("top", top);
            textures.addProperty("bottom", top);
            textures.addProperty("side", textureFor(base).toString());
        } else {
            String texture = textureFor(base).toString();
            textures.addProperty("top", texture);
            textures.addProperty("bottom", texture);
            textures.addProperty("side", texture);
        }
        return textures;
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
        String base = stripVariant(path);
        String folder;
        if (base.startsWith("climbing_vine")
                || base.equals("shale")
                || base.equals("dense_shale")
                || base.startsWith("shale_top")
                || base.startsWith("dense_shale_top")
                || base.equals("stemnquartz_sand")
                || base.equals("slag_block")
                || base.equals("trace_fossil")) {
            folder = "block/nature/";
        } else if (base.startsWith("void_nettle")) {
            folder = "block/plants/";
        } else if (isBuildingTexture(base)) {
            folder = "block/building/";
        } else if (base.equals("tempered_glass")) {
            folder = "block/decorative/";
        } else if (base.equals("toughness_billet")
                || base.equals("toughness_billet_top")
                || base.equals("toughness_billet_side")
                || base.equals("toughness_sand_block")) {
            folder = "block/ores/";
        } else {
            folder = "block/ores/";
        }
        return Identifier.fromNamespaceAndPath(NtalMod.MODID, folder + base);
    }

    private static boolean isBuildingTexture(String path) {
        return path.equals("polished_shale")
                || path.equals("shale_bricks")
                || path.equals("chiseled_shale_bircks")
                || path.equals("polished_dense_shale")
                || path.equals("dense_shale_bircks")
                || path.equals("chiseled_dense_shale_bircks");
    }

    private static String stripVariant(String path) {
        for (String suffix : new String[]{"_stairs", "_slab", "_wall"}) {
            if (path.endsWith(suffix)) {
                return path.substring(0, path.length() - suffix.length());
            }
        }
        return path;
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
