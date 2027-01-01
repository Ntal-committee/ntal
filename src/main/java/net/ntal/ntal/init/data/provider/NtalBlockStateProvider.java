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
        } else if (path.equals("phoenix_tree_door")) {
            saveModel(output, futures, path + "_bottom_left", doorModel("bottom"));
            saveModel(output, futures, path + "_top_left", doorModel("top"));
            saveModel(output, futures, path + "_bottom_left_open", doorModel("bottom_open"));
            saveModel(output, futures, path + "_top_left_open", doorModel("top_open"));
            saveModel(output, futures, path + "_bottom_right", doorModel("bottom_right"));
            saveModel(output, futures, path + "_top_right", doorModel("top_right"));
            saveModel(output, futures, path + "_bottom_right_open", doorModel("bottom_right_open"));
            saveModel(output, futures, path + "_top_right_open", doorModel("top_right_open"));
        } else if (path.equals("phoenix_tree_trapdoor")) {
            saveModel(output, futures, path + "_bottom", trapdoorModel("bottom"));
            saveModel(output, futures, path + "_top", trapdoorModel("top"));
            saveModel(output, futures, path + "_open", trapdoorModel("open"));
        } else if (path.equals("phoenix_tree_fence")) {
            saveModel(output, futures, path + "_post", fenceModel("post"));
            saveModel(output, futures, path + "_side", fenceModel("side"));
        } else if (path.equals("phoenix_tree_fence_gate")) {
            saveModel(output, futures, path, fenceGateModel("closed"));
            saveModel(output, futures, path + "_open", fenceGateModel("open"));
            saveModel(output, futures, path + "_wall", fenceGateModel("wall"));
            saveModel(output, futures, path + "_wall_open", fenceGateModel("wall_open"));
        } else if (path.equals("phoenix_tree_button")) {
            // 物品栏里的按钮需要 button_inventory 父模型才有正确的物品形态
            saveModel(output, futures, path, buttonModel(false, true));
            saveModel(output, futures, path + "_pressed", buttonModel(true));
        } else if (path.equals("phoenix_tree_pressure_plate")) {
            saveModel(output, futures, path, pressurePlateModel(false));
            saveModel(output, futures, path + "_down", pressurePlateModel(true));
        } else if (path.equals("phoenix_tree_shelf")) {
            saveModel(output, futures, path + "_unpowered", shelfModel("unpowered"));
            saveModel(output, futures, path + "_unconnected", shelfModel("unconnected"));
            saveModel(output, futures, path + "_left", shelfModel("left"));
            saveModel(output, futures, path + "_center", shelfModel("center"));
            saveModel(output, futures, path + "_right", shelfModel("right"));
            saveModel(output, futures, path + "_inventory", shelfModel("inventory"));
        }
        if (path.equals("phoenix_tree_log") || path.equals("stripped_phoenix_tree_log")) {
            saveModel(output, futures, path + "_horizontal", logHorizontalModel(path));
        }
    }

    private void saveModel(CachedOutput output, List<CompletableFuture<?>> futures, String path, JsonObject model) {
        Identifier id = Identifier.fromNamespaceAndPath(NtalMod.MODID, "block/" + path);
        futures.add(DataProvider.saveStable(output, model, this.modelPathProvider.json(id)));
    }

    private static JsonObject blockStateJson(Identifier blockKey, Identifier model) {
        String path = blockKey.getPath();
        if (path.equals("phoenix_tree_log") || path.equals("phoenix_tree_wood")
                || path.equals("stripped_phoenix_tree_log") || path.equals("stripped_phoenix_tree_wood")) {
            Identifier horizontal = path.equals("phoenix_tree_log")
                    ? Identifier.fromNamespaceAndPath(NtalMod.MODID, "block/phoenix_tree_log_horizontal")
                    : path.equals("stripped_phoenix_tree_log")
                    ? Identifier.fromNamespaceAndPath(NtalMod.MODID, "block/stripped_phoenix_tree_log_horizontal")
                    : model;
            return axisVariants(model, horizontal);
        }
        if (path.equals("phoenix_tree_leaves") || path.equals("flowering_phoenix_tree_leaves")) {
            return simpleVariant(model);
        }
        if (path.equals("phoenix_sapling")) {
            return simpleVariant(model);
        }
        if (path.equals("phoenix_tree_shelf")) {
            return shelfVariants();
        }
        if (path.equals("phoenix_tree_wall_sign")) {
            return simpleVariant(Identifier.fromNamespaceAndPath(NtalMod.MODID, "block/phoenix_tree_sign"));
        }
        if (path.equals("phoenix_tree_wall_hanging_sign")) {
            return simpleVariant(Identifier.fromNamespaceAndPath(NtalMod.MODID, "block/phoenix_tree_hanging_sign"));
        }
        if (path.equals("phoenix_tree_door")) {
            return doorVariants();
        }
        if (path.equals("phoenix_tree_trapdoor")) {
            return trapdoorVariants();
        }
        if (path.equals("phoenix_tree_fence")) {
            return fenceVariants();
        }
        if (path.equals("phoenix_tree_fence_gate")) {
            return fenceGateVariants();
        }
        if (path.equals("phoenix_tree_button")) {
            return buttonVariants();
        }
        if (path.equals("phoenix_tree_pressure_plate")) {
            return pressurePlateVariants();
        }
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

    private static JsonObject simpleVariant(Identifier model) {
        JsonObject variants = new JsonObject();
        JsonObject variant = new JsonObject();
        variant.addProperty("model", model.toString());
        variants.add("", variant);
        JsonObject root = new JsonObject();
        root.add("variants", variants);
        return root;
    }

    private static JsonObject axisVariants(Identifier model) {
        return axisVariants(model, model);
    }

    private static JsonObject axisVariants(Identifier model, Identifier horizontal) {
        JsonObject variants = new JsonObject();
        variants.add("axis=y", variantModel(model.getPath().substring("block/".length())));
        variants.add("axis=z", rotatedVariant(horizontal.getPath().substring("block/".length()), 90, 0));
        variants.add("axis=x", rotatedVariant(horizontal.getPath().substring("block/".length()), 90, 90));
        JsonObject root = new JsonObject();
        root.add("variants", variants);
        return root;
    }

    private static JsonObject rotatedVariant(String model, int x, int y) {
        JsonObject variant = variantModel(model);
        if (x != 0) variant.addProperty("x", x);
        if (y != 0) variant.addProperty("y", y);
        return variant;
    }

    private static int normalizeRotation(int rotation) {
        return Math.floorMod(rotation, 360);
    }

    private static JsonObject doorVariants() {
        JsonObject variants = new JsonObject();
        String[] facings = {"east", "north", "south", "west"};
        int[] closedY = {0, 270, 90, 180};
        int[] leftOpenY = {90, 0, 180, 270};
        int[] rightOpenY = {270, 180, 0, 90};
        for (int i = 0; i < facings.length; i++) {
            for (boolean open : new boolean[]{false, true}) {
                for (boolean right : new boolean[]{false, true}) {
                    String key = "facing=" + facings[i] + ",half=lower,hinge=" + (right ? "right" : "left") + ",open=" + open;
                    String suffix = right ? "_right" : "_left";
                    suffix += open ? "_open" : "";
                    JsonObject lower = variantModel("phoenix_tree_door_bottom" + suffix);
                    int rotation = open ? (right ? rightOpenY[i] : leftOpenY[i]) : closedY[i];
                    if (rotation != 0) lower.addProperty("y", rotation);
                    variants.add(key, lower);
                    key = "facing=" + facings[i] + ",half=upper,hinge=" + (right ? "right" : "left") + ",open=" + open;
                    JsonObject upper = variantModel("phoenix_tree_door_top" + suffix);
                    if (rotation != 0) upper.addProperty("y", rotation);
                    variants.add(key, upper);
                }
            }
        }
        JsonObject root = new JsonObject();
        root.add("variants", variants);
        return root;
    }

    private static JsonObject trapdoorVariants() {
        JsonObject variants = new JsonObject();
        String[] facings = {"east", "north", "south", "west"};
        int[] openY = {90, 0, 180, 270};
        for (int i = 0; i < facings.length; i++) {
            for (String half : new String[]{"top", "bottom"}) {
                for (boolean open : new boolean[]{false, true}) {
                    JsonObject variant = variantModel("phoenix_tree_trapdoor_" + (open ? "open" : half));
                    if (open && openY[i] != 0) variant.addProperty("y", openY[i]);
                    variants.add("facing=" + facings[i] + ",half=" + half + ",open=" + open, variant);
                }
            }
        }
        JsonObject root = new JsonObject();
        root.add("variants", variants);
        return root;
    }

    private static JsonObject fenceVariants() {
        JsonArray multipart = new JsonArray();
        multipart.add(applyPart("ntal:block/phoenix_tree_fence_post", null, null, 0));
        for (String direction : new String[]{"north", "east", "south", "west"}) {
            JsonObject when = new JsonObject();
            when.addProperty(direction, "true");
            multipart.add(applyPartUvlock("ntal:block/phoenix_tree_fence_side", when, switch (direction) {
                case "north" -> 0;
                case "east" -> 90;
                case "south" -> 180;
                default -> 270;
            }));
        }
        JsonObject root = new JsonObject();
        root.add("multipart", multipart);
        return root;
    }

    private static JsonObject fenceGateVariants() {
        JsonObject variants = new JsonObject();
        String[] facings = {"east", "north", "south", "west"};
        int[] y = {270, 180, 0, 90};
        for (int i = 0; i < facings.length; i++) {
            for (boolean inWall : new boolean[]{false, true}) {
                for (boolean open : new boolean[]{false, true}) {
                    JsonObject variant = variantModel("phoenix_tree_fence_gate" + (inWall ? "_wall" : "") + (open ? (inWall ? "_open" : "_open") : ""));
                    variant.addProperty("uvlock", true);
                    if (y[i] != 0) variant.addProperty("y", y[i]);
                    variants.add("facing=" + facings[i] + ",in_wall=" + inWall + ",open=" + open, variant);
                }
            }
        }
        JsonObject root = new JsonObject();
        root.add("variants", variants);
        return root;
    }

    private static JsonObject buttonVariants() {
        JsonObject variants = new JsonObject();
        String[] facings = {"east", "north", "south", "west"};
        for (int i = 0; i < facings.length; i++) {
            for (String face : new String[]{"floor", "wall", "ceiling"}) {
                for (boolean powered : new boolean[]{false, true}) {
                    JsonObject variant = variantModel("phoenix_tree_button" + (powered ? "_pressed" : ""));
                    int x = face.equals("floor") ? 0 : face.equals("wall") ? 90 : 180;
                    int y = face.equals("floor") ? new int[]{90, 0, 180, 270}[i]
                            : face.equals("ceiling") ? new int[]{270, 180, 0, 90}[i]
                            : new int[]{90, 0, 180, 270}[i];
                    if (x != 0) variant.addProperty("x", x);
                    if (y != 0) variant.addProperty("y", y);
                    if (face.equals("wall")) variant.addProperty("uvlock", true);
                    variants.add("face=" + face + ",facing=" + facings[i] + ",powered=" + powered, variant);
                }
            }
        }
        JsonObject root = new JsonObject();
        root.add("variants", variants);
        return root;
    }

    private static JsonObject pressurePlateVariants() {
        JsonObject variants = new JsonObject();
        variants.add("powered=false", variantModel("phoenix_tree_pressure_plate"));
        variants.add("powered=true", variantModel("phoenix_tree_pressure_plate_down"));
        JsonObject root = new JsonObject();
        root.add("variants", variants);
        return root;
    }

    private static JsonObject applyPart(String model, JsonObject when, String unused, int y) {
        JsonObject apply = new JsonObject();
        apply.addProperty("model", model);
        if (y != 0) apply.addProperty("y", y);
        JsonObject part = new JsonObject();
        part.add("apply", apply);
        if (when != null) part.add("when", when);
        return part;
    }

    private static JsonObject applyPartUvlock(String model, JsonObject when, int y) {
        JsonObject part = applyPart(model, when, null, y);
        part.getAsJsonObject("apply").addProperty("uvlock", true);
        return part;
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
        variants.add("type=double", variantModel(base.equals("phoenix_tree") ? "phoenix_tree_planks" : base));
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
        if (path.equals("phoenix_tree_log")) {
            return logModel("phoenix_tree_log", "phoenix_tree_log_top");
        }
        if (path.equals("stripped_phoenix_tree_log")) {
            return logModel("stripped_phoenix_tree_log", "stripped_phoenix_tree_log_top");
        }
        if (path.equals("phoenix_tree_sign") || path.equals("phoenix_tree_wall_sign")) {
            return particleModel("phoenix_tree_planks");
        }
        if (path.equals("phoenix_tree_hanging_sign") || path.equals("phoenix_tree_wall_hanging_sign")) {
            return particleModel("stripped_phoenix_tree_log");
        }
        if (path.equals("phoenix_tree_shelf")) {
            return shelfModel("shelf");
        }
        if (path.equals("phoenix_tree_wood")) {
            return logModel("phoenix_tree_log", "phoenix_tree_log");
        }
        if (path.equals("stripped_phoenix_tree_wood")) {
            return logModel("stripped_phoenix_tree_log", "stripped_phoenix_tree_log");
        }
        if (path.equals("phoenix_tree_leaves") || path.equals("flowering_phoenix_tree_leaves")) {
            JsonObject root = new JsonObject();
            root.addProperty("parent", "minecraft:block/leaves");
            JsonObject textures = new JsonObject();
            textures.addProperty("all", textureFor(path).toString());
            root.add("textures", textures);
            return root;
        }
        if (path.equals("phoenix_sapling")) {
            // 方块模型只能引用 block/ 下的贴图（否则会被方块图集拒绝）
            return crossModel(textureFor("phoenix_sapling"));
        }
        if (path.equals("phoenix_tree_door")) {
            return doorInventoryModel();
        }
        if (path.equals("phoenix_tree_trapdoor")) {
            return trapdoorModel("bottom");
        }
        if (path.equals("phoenix_tree_fence")) {
            return fenceModel("inventory");
        }
        if (path.equals("phoenix_tree_fence_gate")) {
            return fenceGateModel("closed");
        }
        if (path.equals("phoenix_tree_button")) {
            return buttonModel(false, true);
        }
        if (path.equals("phoenix_tree_pressure_plate")) {
            return pressurePlateModel(false);
        }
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

    private static JsonObject logModel(String side, String end) {
        JsonObject root = new JsonObject();
        root.addProperty("parent", "minecraft:block/cube_column");
        JsonObject textures = new JsonObject();
        textures.addProperty("side", textureFor(side).toString());
        textures.addProperty("end", textureFor(end).toString());
        root.add("textures", textures);
        return root;
    }

    private static JsonObject logHorizontalModel(String path) {
        JsonObject root = new JsonObject();
        root.addProperty("parent", "minecraft:block/cube_column_horizontal");
        JsonObject textures = new JsonObject();
        textures.addProperty("side", textureFor(path).toString());
        textures.addProperty("end", textureFor(path.equals("phoenix_tree_log")
                ? "phoenix_tree_log_top"
                : path.equals("stripped_phoenix_tree_log") ? "stripped_phoenix_tree_log_top" : path).toString());
        root.add("textures", textures);
        return root;
    }

    private static JsonObject doorModel(String half) {
        JsonObject root = new JsonObject();
        String parent = switch (half) {
            case "bottom" -> "door_bottom_left";
            case "top" -> "door_top_left";
            case "bottom_open" -> "door_bottom_left_open";
            case "top_open" -> "door_top_left_open";
            case "bottom_right" -> "door_bottom_right";
            case "top_right" -> "door_top_right";
            case "bottom_right_open" -> "door_bottom_right_open";
            case "top_right_open" -> "door_top_right_open";
            default -> throw new IllegalArgumentException("Unknown door model: " + half);
        };
        root.addProperty("parent", "minecraft:block/" + parent);
        JsonObject textures = new JsonObject();
        textures.addProperty("bottom", textureFor("phoenix_tree_door").toString());
        textures.addProperty("top", textureFor("phoenix_tree_door_top").toString());
        root.add("textures", textures);
        return root;
    }

    private static JsonObject doorInventoryModel() {
        JsonObject root = new JsonObject();
        root.addProperty("parent", "minecraft:item/generated");
        JsonObject textures = new JsonObject();
        textures.addProperty("layer0", Identifier.fromNamespaceAndPath(NtalMod.MODID, "item/block/phoenix_tree_door").toString());
        root.add("textures", textures);
        return root;
    }

    private static JsonObject trapdoorModel(String position) {
        JsonObject root = new JsonObject();
        root.addProperty("parent", "minecraft:block/template_trapdoor_" + position);
        JsonObject textures = new JsonObject();
        textures.addProperty("texture", textureFor("phoenix_tree_pressure_plate").toString());
        root.add("textures", textures);
        return root;
    }

    private static JsonObject fenceModel(String part) {
        JsonObject root = new JsonObject();
        root.addProperty("parent", "minecraft:block/" + (part.equals("inventory") ? "fence_inventory" : "fence_" + part));
        JsonObject textures = new JsonObject();
        textures.addProperty("texture", textureFor("phoenix_tree_planks").toString());
        root.add("textures", textures);
        return root;
    }

    private static JsonObject fenceGateModel(String part) {
        String parent = switch (part) {
            case "open" -> "template_fence_gate_open";
            case "wall" -> "template_fence_gate_wall";
            case "wall_open" -> "template_fence_gate_wall_open";
            default -> "template_fence_gate";
        };
        JsonObject root = new JsonObject();
        root.addProperty("parent", "minecraft:block/" + parent);
        JsonObject textures = new JsonObject();
        textures.addProperty("texture", textureFor("phoenix_tree_planks").toString());
        root.add("textures", textures);
        return root;
    }

    private static JsonObject buttonModel(boolean pressed) {
        return buttonModel(pressed, false);
    }

    private static JsonObject buttonModel(boolean pressed, boolean inventory) {
        JsonObject root = new JsonObject();
        root.addProperty("parent", "minecraft:block/" + (inventory ? "button_inventory" : "button" + (pressed ? "_pressed" : "")));
        JsonObject textures = new JsonObject();
        textures.addProperty("texture", textureFor("phoenix_tree_planks").toString());
        root.add("textures", textures);
        return root;
    }

    private static JsonObject pressurePlateModel(boolean pressed) {
        JsonObject root = new JsonObject();
        root.addProperty("parent", "minecraft:block/pressure_plate_" + (pressed ? "down" : "up"));
        JsonObject textures = new JsonObject();
        textures.addProperty("texture", textureFor("phoenix_tree_pressure_plate").toString());
        root.add("textures", textures);
        return root;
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
        String parent = switch (modelType) {
            case "stairs_inner" -> "inner_stairs";
            case "stairs_outer" -> "outer_stairs";
            default -> "stairs";
        };
        JsonObject root = new JsonObject();
        root.addProperty("parent", "minecraft:block/" + parent);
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
        if (base.equals("phoenix_tree")) {
            // 楼梯、台阶等使用 phoenix_tree_<suffix> 命名，实际贴图取木板
            return Identifier.fromNamespaceAndPath(NtalMod.MODID, "block/building/phoenix_tree_planks");
        }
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
        } else if (base.equals("phoenix_tree_log")
                || base.equals("phoenix_tree_log_top")
                || base.equals("stripped_phoenix_tree_log")
                || base.equals("stripped_phoenix_tree_log_top")
                || base.equals("phoenix_sapling")) {
            folder = "block/nature/";
        } else if (base.equals("phoenix_tree_leaves")
                || base.equals("flowering_phoenix_tree_leaves")) {
            folder = "block/nature/";
        } else if (base.equals("phoenix_tree_door")) {
            // 方块门模型需要 block/ 下的贴图；物品贴图仍使用 item/block/phoenix_tree_door
            folder = "block/building/";
        } else if (base.equals("phoenix_tree_planks")
                || base.equals("phoenix_tree_door_top")
                || base.equals("phoenix_tree_door_button")
                || base.equals("phoenix_tree_pressure_plate")
                || base.equals("phoenix_tree_shelf")) {
            folder = "block/building/";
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
                || path.equals("chiseled_dense_shale_bircks")
                || path.equals("phoenix_tree_planks")
                || path.equals("phoenix_tree_door_top")
                || path.equals("phoenix_tree_door_button")
                || path.equals("phoenix_tree_pressure_plate");
    }

    private static String stripVariant(String path) {
        for (String suffix : new String[]{"_stairs", "_slab", "_wall"}) {
            if (path.endsWith(suffix)) {
                return path.substring(0, path.length() - suffix.length());
            }
        }
        return path;
    }

    private static JsonObject particleModel(String texturePath) {
        JsonObject root = new JsonObject();
        JsonObject textures = new JsonObject();
        textures.addProperty("particle", textureFor(texturePath).toString());
        root.add("textures", textures);
        return root;
    }

    private static JsonObject shelfModel(String variant) {
        JsonObject root = new JsonObject();
        String parent = variant.equals("shelf") ? "template_shelf_body" : "template_shelf_" + variant;
        root.addProperty("parent", "minecraft:block/" + parent);
        JsonObject textures = new JsonObject();
        textures.addProperty("all", textureFor("phoenix_tree_shelf").toString());
        textures.addProperty("particle", textureFor("stripped_phoenix_tree_log").toString());
        root.add("textures", textures);
        return root;
    }

    private static JsonObject shelfVariants() {
        JsonArray multipart = new JsonArray();
        String[] facings = {"north", "east", "south", "west"};
        int[] y = {0, 90, 180, 270};
        for (int i = 0; i < facings.length; i++) {
            multipart.add(shelfPart("phoenix_tree_shelf", y[i], shelfWhen(facings[i], null, null)));
            multipart.add(shelfPart("phoenix_tree_shelf_unpowered", y[i], shelfWhen(facings[i], "false", null)));
            for (String chain : new String[]{"unconnected", "left", "center", "right"}) {
                multipart.add(shelfPart("phoenix_tree_shelf_" + chain, y[i], shelfWhen(facings[i], "true", chain)));
            }
        }
        JsonObject root = new JsonObject();
        root.add("multipart", multipart);
        return root;
    }

    private static JsonObject shelfPart(String model, int y, JsonObject when) {
        JsonObject part = new JsonObject();
        JsonObject apply = new JsonObject();
        apply.addProperty("model", Identifier.fromNamespaceAndPath(NtalMod.MODID, "block/" + model).toString());
        if (y != 0) apply.addProperty("y", y);
        part.add("apply", apply);
        part.add("when", when);
        return part;
    }

    private static JsonObject shelfWhen(String facing, String powered, String sideChain) {
        JsonObject when = new JsonObject();
        if (powered == null && sideChain == null) {
            when.addProperty("facing", facing);
            return when;
        }
        JsonArray all = new JsonArray();
        JsonObject facingObj = new JsonObject();
        facingObj.addProperty("facing", facing);
        all.add(facingObj);
        if (powered != null) {
            JsonObject poweredObj = new JsonObject();
            poweredObj.addProperty("powered", powered);
            all.add(poweredObj);
        }
        if (sideChain != null) {
            JsonObject chainObj = new JsonObject();
            chainObj.addProperty("side_chain", sideChain);
            all.add(chainObj);
        }
        when.add("AND", all);
        return when;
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

    private static JsonObject cubeAllTexture(Identifier texture) {
        JsonObject root = new JsonObject();
        root.addProperty("parent", "minecraft:block/cube_all");
        JsonObject textures = new JsonObject();
        textures.addProperty("all", texture.toString());
        root.add("textures", textures);
        return root;
    }
}
