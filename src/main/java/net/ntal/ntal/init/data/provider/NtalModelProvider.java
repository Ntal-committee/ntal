package net.ntal.ntal.init.data.provider;

import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelInstance;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.renderer.item.ClientItem;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.properties.select.DisplayContext;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.BlockItem;
import net.ntal.ntal.NtalMod;
import org.jetbrains.annotations.NotNull;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Ntal 物品模型 Provider。
 *
 * <p>模仿 {@code AvaritiaModelProvider}：遍历 ntal 命名空间下所有已注册物品，
 * 默认生成平面物品模型 {@code assets/ntal/items/<name>.json} 和
 * {@code assets/ntal/models/item/<name>.json}。</p>
 *
 * <p>以后需要 halo/cosmic 等特殊模型加载器时，仿照 Re-Avaritia 在
 * {@code clientItemModel} 的 switch 分支里扩展即可。</p>
 */
public class NtalModelProvider implements DataProvider {

    private final PackOutput.PathProvider itemInfoPathProvider;
    private final PackOutput.PathProvider modelPathProvider;
    private final Map<Identifier, ClientItem> generatedClientItems = new LinkedHashMap<>();
    private final Map<Identifier, ModelInstance> generatedModels = new LinkedHashMap<>();

    public NtalModelProvider(PackOutput output) {
        this.itemInfoPathProvider = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "items");
        this.modelPathProvider = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "models");
    }

    @Override
    public @NotNull CompletableFuture<?> run(@NotNull CachedOutput output) {
        registerModels();
        return CompletableFuture.allOf(
                DataProvider.saveAll(output, ModelInstance::get, this.modelPathProvider::json, this.generatedModels),
                DataProvider.saveAll(output, ClientItem.CODEC, this.itemInfoPathProvider, this.generatedClientItems)
        );
    }

    @Override
    public @NotNull String getName() {
        return "Ntal Item Models";
    }

    private void registerModels() {
        BuiltInRegistries.ITEM.forEach(item -> {
            Identifier id = BuiltInRegistries.ITEM.getKey(item);
            if (!NtalMod.MODID.equals(id.getNamespace())) {
                return;
            }
            if ("blood_silver_spear".equals(id.getPath())) {
                spearItem(item, id);
            } else if ("phoenix_sapling".equals(id.getPath())) {
                flatItem(id, new Material(Identifier.fromNamespaceAndPath(NtalMod.MODID, "item/misc/phoenix_sapling")));
            } else if ("phoenix_tree_door".equals(id.getPath())) {
                flatItem(id, new Material(Identifier.fromNamespaceAndPath(NtalMod.MODID, "item/block/phoenix_tree_door")));
            } else if ("phoenix_tree_sign".equals(id.getPath())) {
                flatItem(id, new Material(Identifier.fromNamespaceAndPath(NtalMod.MODID, "item/phoenix_tree_sign")));
            } else if ("phoenix_tree_hanging_sign".equals(id.getPath())) {
                flatItem(id, new Material(Identifier.fromNamespaceAndPath(NtalMod.MODID, "item/phoenix_tree_hanging_sign")));
            } else if ("phoenix_tree_shelf".equals(id.getPath())) {
                // 置物架物品用专用展示模型（与方块模型不同）
                this.generatedClientItems.put(id, new ClientItem(
                        ItemModelUtils.plainModel(Identifier.fromNamespaceAndPath(NtalMod.MODID, "block/phoenix_tree_shelf_inventory")),
                        ClientItem.Properties.DEFAULT
                ));
            } else if (isCrossBlockItem(id.getPath())) {
                flatItem(id, crossBlockTexture(id.getPath()));
            } else if (item instanceof BlockItem) {
                blockItem(id);
            } else if ("stemnquartz".equals(id.getPath())) {
                flatItem(id, new Material(Identifier.fromNamespaceAndPath(NtalMod.MODID, "block/ores/stemnquartz")));
            } else if (isResourceItem(id.getPath())) {
                flatItem(id, resourceTexture(id.getPath()));
            } else if (isTemplateItem(id.getPath())) {
                flatItem(id, new Material(Identifier.fromNamespaceAndPath(NtalMod.MODID, "item/template/" + id.getPath())));
            } else if (isFoodItem(id.getPath())) {
                flatItem(id, new Material(Identifier.fromNamespaceAndPath(NtalMod.MODID, "item/food/" + id.getPath())));
            } else if (isMiscItem(id.getPath())) {
                flatItem(id, new Material(Identifier.fromNamespaceAndPath(NtalMod.MODID, "item/misc/" + id.getPath())));
            } else {
                basicItem(item, id);
            }
        });
    }

    private void blockItem(Identifier id) {
        Identifier model = Identifier.fromNamespaceAndPath(NtalMod.MODID, "block/" + id.getPath());
        this.generatedClientItems.put(id, new ClientItem(
                ItemModelUtils.plainModel(model),
                ClientItem.Properties.DEFAULT
        ));
    }

    private void flatItem(Identifier id, Material texture) {
        Identifier model = ModelTemplates.FLAT_ITEM.create(
                id.withPrefix("item/"),
                new TextureMapping().put(TextureSlot.LAYER0, texture),
                this.generatedModels::put
        );
        this.generatedClientItems.put(id, new ClientItem(
                ItemModelUtils.plainModel(model),
                ClientItem.Properties.DEFAULT
        ));
    }

    private static boolean isMiscItem(String path) {
        return path.equals("void_nettle_leaf")
                || path.equals("void_canvas")
                || path.equals("ender_floating_skateboard")
                || path.equals("nitre")
                || path.equals("blood_bottle")
                || path.equals("chlorine_gel_bottle");
    }

    private void basicItem(Item item, Identifier id) {
        String path = id.getPath();
        boolean handheld = isHandheld(path);
        Material texture = textureFor(path);
        Identifier model = (handheld ? ModelTemplates.FLAT_HANDHELD_ITEM : ModelTemplates.FLAT_ITEM).create(
                id.withPrefix("item/"),
                new TextureMapping().put(TextureSlot.LAYER0, texture),
                this.generatedModels::put
        );
        ItemModel.Unbaked clientModel = ItemModelUtils.plainModel(model);
        this.generatedClientItems.put(id, new ClientItem(clientModel, ClientItem.Properties.DEFAULT));
    }

    private void spearItem(Item item, Identifier id) {
        Identifier flatModel = ModelTemplates.FLAT_ITEM.create(
                id.withPrefix("item/"),
                new TextureMapping().put(TextureSlot.LAYER0, textureFor(id.getPath())),
                this.generatedModels::put
        );

        Identifier inHandModel = ModelTemplates.SPEAR_IN_HAND.create(
                item,
                new TextureMapping().put(TextureSlot.LAYER0, textureFor(id.getPath() + "_in_hand")),
                this.generatedModels::put
        );

        ItemModel.Unbaked flat = ItemModelUtils.plainModel(flatModel);
        ItemModel.Unbaked inHand = ItemModelUtils.plainModel(inHandModel);

        ItemModel.Unbaked dispatch = ItemModelUtils.select(
                new DisplayContext(),
                inHand,
                ItemModelUtils.when(
                        List.of(
                                ItemDisplayContext.GUI,
                                ItemDisplayContext.GROUND,
                                ItemDisplayContext.FIXED,
                                ItemDisplayContext.ON_SHELF
                        ),
                        flat
                )
        );

        this.generatedClientItems.put(
                id,
                new ClientItem(dispatch, new ClientItem.Properties(true, false, 1.95F))
        );
    }

    private static boolean isHandheld(String path) {
        return isVanillaWhip(path)
                || path.equals("nitre_blast_hammer")
                || path.equals("stemnquartz_spear")
                || path.startsWith("blood_silver_")
                && (path.endsWith("_sword")
                || path.endsWith("_pickaxe")
                || path.endsWith("_axe")
                || path.endsWith("_shovel")
                || path.endsWith("_hoe")
                || path.endsWith("_spear")
                || path.endsWith("_whip"))
                || path.startsWith("grimy_lead_")
                && (path.endsWith("_sword")
                || path.endsWith("_pickaxe")
                || path.endsWith("_axe")
                || path.endsWith("_shovel")
                || path.endsWith("_hoe"));
    }

    private static Material textureFor(String path) {
        String texturePath;
        if (isArmor(path)) {
            texturePath = armorTexture(path);
        } else if (path.startsWith("blood_silver_")) {
            texturePath = "item/tools/bloodsliver/blood_sliver_" + path.substring("blood_silver_".length());
        } else if (path.startsWith("toughness_")) {
            texturePath = "item/tools/toughness/toughness_" + path.substring("toughness_".length());
        } else if (path.startsWith("grimy_lead_")) {
            texturePath = "item/tools/grimylead/" + path;
        } else if (isMiscItem(path)) {
            texturePath = "item/misc/" + path;
        } else if (isVanillaWhip(path)) {
            texturePath = "item/tools/vanilla/whip/" + path;
        } else if (path.equals("nitre_blast_hammer")) {
            texturePath = "item/tools/special/nitre_blast_hammer";
        } else if (path.equals("stemnquartz_spear")) {
            texturePath = "item/tools/special/stemnquartz_spear";
        } else {
            texturePath = "item/" + path;
        }
        return new Material(Identifier.fromNamespaceAndPath(NtalMod.MODID, texturePath));
    }

    private static boolean isArmor(String path) {
        return path.endsWith("_helmet")
                || path.endsWith("_chestplate")
                || path.endsWith("_leggings")
                || path.endsWith("_boots");
    }

    private static String armorTexture(String path) {
        if (path.startsWith("blood_silver_")) {
            return "item/armor/blood_silver/blood_sliver_" + path.substring("blood_silver_".length());
        }
        if (path.startsWith("toughness_")) {
            return "item/armor/toughness/toughness_" + path.substring("toughness_".length());
        }
        return "item/armor/" + path;
    }
    private static boolean isResourceItem(String path) {
        return path.equals("silver_ingot")
                || path.equals("blood_silver_ingot")
                || path.equals("blood_silver_nugget")
                || path.equals("raw_blood_sliver")
                || path.equals("active_raw_blood_sliver")
                || path.equals("toughness_ingot")
                || path.equals("toughness_sand")
                || path.equals("slag")
                || path.equals("cyan_gunpowder")
                || path.equals("phantom_rib")
                || path.equals("raw_grimy_lead")
                || path.equals("grimy_lead_ingot")
                || path.equals("blood_silver_ingot")
                || path.equals("blood_silver_nugget")
                || path.equals("active_raw_blood_sliver")
                || path.equals("raw_blood_sliver")
                ;//|| path.equals("")
    }

    private static boolean isTemplateItem(String path) {
        return path.equals("blood_silver_upgrade_smithing_template")
                || path.equals("toughness_upgrade_smithing_template");
    }

    private static Material resourceTexture(String path) {
        return new Material(Identifier.fromNamespaceAndPath(NtalMod.MODID, "item/resource/" + path));
    }

    private static boolean isFoodItem(String path) {
        return path.equals("crab_meat")
                || path.equals("cooked_crab_meat")
                || path.equals("thorny_orange")
                || path.equals("crab_ceviche")
                || path.equals("ancient_beast_steak")
                || path.equals("cooked_ancient_beast_steak");
    }
    private static boolean isCrossBlockItem(String path) {
        return path.equals("void_nettle_root")
                || path.equals("void_nettle_stem")
                || path.equals("small_stemnquartz_bud")
                || path.equals("large_stemnquartz_bud")
                || path.equals("stemnquartz_bud");
    }

    private static Material crossBlockTexture(String path) {
        String folder = path.startsWith("void_nettle") ? "block/plants/" : "block/ores/";
        return new Material(Identifier.fromNamespaceAndPath(NtalMod.MODID, folder + path));
    }
    private static boolean isVanillaWhip(String path) {
        return switch (path) {
            case "leather_whip", "stone_whip", "iron_whip",
                 "golden_whip", "diamond_whip", "netherite_whip" -> true;
            default -> false;
        };
    }
}
