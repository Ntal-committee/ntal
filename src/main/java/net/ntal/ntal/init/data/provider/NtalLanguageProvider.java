package net.ntal.ntal.init.data.provider;

import com.google.gson.JsonObject;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.ntal.ntal.NtalMod;
import org.jetbrains.annotations.NotNull;

import java.util.Locale;
import java.util.concurrent.CompletableFuture;

/**
 * Ntal 语言文件 Provider。
 *
 * <p>模仿 {@code AvaritiaLanguageProvider}，但只保留最简单的 en_us/zh_cn。
 * 以后新增物品、方块、进度时，在这里统一加翻译键，生成器会自动写出
 * {@code assets/ntal/lang/*.json}。</p>
 */
public class NtalLanguageProvider implements DataProvider {

    private final PackOutput.PathProvider pathProvider;

    public NtalLanguageProvider(PackOutput output) {
        this.pathProvider = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "lang");
    }

    @Override
    public @NotNull CompletableFuture<?> run(@NotNull CachedOutput output) {
        return CompletableFuture.allOf(
                DataProvider.saveStable(output, buildLanguage("en_us"), pathProvider.json(id("en_us"))),
                DataProvider.saveStable(output, buildLanguage("zh_cn"), pathProvider.json(id("zh_cn")))
        );
    }

    @Override
    public @NotNull String getName() {
        return "Ntal Languages";
    }

    private JsonObject buildLanguage(String locale) {
        JsonObject json = new JsonObject();
        addCommonKeys(json, locale);
        BuiltInRegistries.ITEM.forEach(item -> {
            Identifier id = BuiltInRegistries.ITEM.getKey(item);
            if (!NtalMod.MODID.equals(id.getNamespace())) {
                return;
            }
            json.addProperty(item.getDescriptionId(), nameFor(locale, id.getPath()));
        });
        return json;
    }

    private static void addCommonKeys(JsonObject json, String locale) {
        if ("zh_cn".equals(locale)) {
            json.addProperty("creativetab.ntal.ntal_tab", "新界与古域");
            json.addProperty("creativetab.ntal.items_tab", "新界与古域 · 物品");
            json.addProperty("creativetab.ntal.blocks_tab", "新界与古域 · 方块");
            json.addProperty("advancements.ntal.main.root.title", "血银初鸣");
            json.addProperty("advancements.ntal.main.root.desc", "获得一把血银剑");
            json.addProperty("advancements.ntal.main.toughness.title", "坚韧不摧");
            json.addProperty("advancements.ntal.main.toughness.desc", "获得韧性防护头盔");
            json.addProperty("entity.ntal.skateboard", "末地浮空滑板");
        } else {
            json.addProperty("creativetab.ntal.ntal_tab", "New Realm & Ancient Domain");
            json.addProperty("creativetab.ntal.items_tab", "New Realm & Ancient Domain · Items");
            json.addProperty("creativetab.ntal.blocks_tab", "New Realm & Ancient Domain · Blocks");
            json.addProperty("advancements.ntal.main.root.title", "Blood Silver's First Ring");
            json.addProperty("advancements.ntal.main.root.desc", "Obtain a Blood Silver Sword");
            json.addProperty("advancements.ntal.main.toughness.title", "Unbreakable Resolve");
            json.addProperty("advancements.ntal.main.toughness.desc", "Obtain a Toughness Helmet");
            json.addProperty("entity.ntal.skateboard", "Ender Floating Skateboard");
        }
    }

    private static String nameFor(String locale, String path) {
        String name = switch (path) {
            case "blood_silver_sword" -> "血银剑";
            case "blood_silver_pickaxe" -> "血银镐";
            case "blood_silver_axe" -> "血银斧";
            case "blood_silver_shovel" -> "血银铲";
            case "blood_silver_hoe" -> "血银锄";
            case "blood_silver_spear" -> "血银长矛";
            case "blood_silver_whip" -> "血银鞭子";
            case "blood_silver_helmet" -> "血银头盔";
            case "blood_silver_chestplate" -> "血银胸甲";
            case "blood_silver_leggings" -> "血银护腿";
            case "blood_silver_boots" -> "血银鞋子";
            case "toughness_helmet" -> "韧性防护头盔";
            case "toughness_chestplate" -> "韧性防护胸甲";
            case "toughness_leggings" -> "韧性防护护腿";
            case "toughness_boots" -> "韧性防护鞋子";
            case "climbing_vine_end_stone" -> "攀藤末地石";
            case "void_nettle_root" -> "虚空荨麻根";
            case "void_nettle_stem" -> "虚空荨麻茎";
            case "shale" -> "叠层岩";
            case "dense_shale" -> "沉密岩";
            case "shale_nitre_ore" -> "叠层硝青石矿";
            case "dense_shale_nitre_ore" -> "沉密硝青石矿";
            case "shale_coal_ore" -> "叠层煤矿石";
            case "dense_shale_coal_ore" -> "沉密煤矿石";
            case "shale_iron_ore" -> "叠层铁矿石";
            case "dense_shale_iron_ore" -> "沉密铁矿石";
            case "shale_copper_ore" -> "叠层铜矿石";
            case "dense_shale_copper_ore" -> "沉密铜矿石";
            case "shale_gold_ore" -> "叠层金矿石";
            case "dense_shale_gold_ore" -> "沉密金矿石";
            case "shale_redstone_ore" -> "叠层红石矿石";
            case "dense_shale_redstone_ore" -> "沉密红石矿石";
            case "shale_lapis_lazuli_ore" -> "叠层青金石矿石";
            case "dense_shale_lapis_lazuli_ore" -> "沉密青金石矿石";
            case "shale_diamond_ore" -> "叠层钻石矿石";
            case "dense_shale_diamond_ore" -> "沉密钻石矿石";
            case "shale_emerald_ore" -> "叠层绿宝石矿石";
            case "dense_shale_emerald_ore" -> "沉密绿宝石矿石";
            case "stemnquartz_sand" -> "钢镁石英砂";
            case "budding_stemnquartz" -> "钢镁石英母岩";
            case "small_stemnquartz_bud" -> "小钢镁石英晶体";
            case "large_stemnquartz_bud" -> "大钢镁石英晶体";
            case "stemnquartz_bud" -> "钢镁石英晶体";
            case "stemnquartz" -> "钢镁石英";
            case "nitre" -> "硝青石";
            case "void_nettle_leaf" -> "虚空荨麻叶";
            case "void_canvas" -> "虚空帆布";
            case "ender_floating_skateboard" -> "末地浮空滑板";
            case "example_block" -> "示例方块";
            default -> path.replace('_', ' ');
        };
        return "en_us".equals(locale) ? englishName(path) : name;
    }

    private static String englishName(String path) {
        String[] words = path.split("_");
        StringBuilder builder = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                builder.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1).toLowerCase(Locale.ROOT))
                        .append(' ');
            }
        }
        return builder.toString().trim();
    }

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(NtalMod.MODID, path);
    }
}
