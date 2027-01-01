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
            json.addProperty("entity.ntal.nitre_blast_hammer", "硝青爆破锤");
            json.addProperty("item.ntal.blood_silver_upgrade_smithing_template.applies_to", "铁制工具与盔甲");
            json.addProperty("item.ntal.blood_silver_upgrade_smithing_template.ingredients", "血银锭");
            json.addProperty("item.ntal.blood_silver_upgrade_smithing_template.base_slot_description", "放入铁制工具或盔甲");
            json.addProperty("item.ntal.blood_silver_upgrade_smithing_template.additions_slot_description", "放入血银锭");
            json.addProperty("item.ntal.toughness_upgrade_smithing_template.applies_to", "下界合金盔甲");
            json.addProperty("item.ntal.toughness_upgrade_smithing_template.ingredients", "韧铁锭");
            json.addProperty("item.ntal.toughness_upgrade_smithing_template.base_slot_description", "放入下界合金盔甲");
            json.addProperty("item.ntal.toughness_upgrade_smithing_template.additions_slot_description", "放入韧铁锭");
            json.addProperty("capability.ntal.blood_silver_weapon.name", "血银武器");
            json.addProperty("capability.ntal.blood_silver_weapon.desc", "对亡灵造成额外伤害：%s 点");
            json.addProperty("capability.ntal.blood_silver_weapon.sword.desc", "对亡灵造成额外伤害：%s 点；命中亡灵时附加缓慢 %s 级，持续 %s 秒");
            json.addProperty("capability.ntal.blood_silver_weapon.spear.desc", "对亡灵造成额外伤害：%s 点；命中亡灵时附加缓慢 %s 级，持续 %s 秒");
            json.addProperty("capability.ntal.blood_silver_weapon.whip.desc", "对亡灵造成额外伤害：%s 点；命中亡灵时附加虚弱 %s 级，持续 %s 秒");
            json.addProperty("capability.ntal.effect.extra_damage_to_undead", "对亡灵额外伤害：%s 点");
            json.addProperty("capability.ntal.effect.apply_mob_effect_to_target", "命中时附加 %s %s 级，持续 %s 秒");
            json.addProperty("capability.ntal.effect.apply_mob_effect_to_self", "攻击时自身获得 %s %s 级，持续 %s 秒");
            json.addProperty("capability.ntal.effect.damage_target", "对目标造成 %s 点伤害");
            json.addProperty("capability.ntal.effect.knockback_target", "将目标击退 %s 格");
            json.addProperty("capability.ntal.effect.ignite_target", "点燃目标 %s 秒");
            json.addProperty("capability.ntal.effect.repair_on_block_break", "破坏方块时修复 %s 点耐久");
            json.addProperty("capability.ntal.effect.repair_on_hit_entity", "命中实体时修复 %s 点耐久");
            json.addProperty("capability.ntal.effect.repair_on_kill_entity", "击杀实体时修复 %s 点耐久");
            json.addProperty("block.ntal.phoenix_tree_wall_sign", "墙上青桐告示牌");
            json.addProperty("block.ntal.phoenix_tree_wall_hanging_sign", "墙上悬挂式青桐告示牌");
        } else {
            json.addProperty("creativetab.ntal.ntal_tab", "New Realm & Ancient Domain");
            json.addProperty("creativetab.ntal.items_tab", "New Realm & Ancient Domain · Items");
            json.addProperty("creativetab.ntal.blocks_tab", "New Realm & Ancient Domain · Blocks");
            json.addProperty("advancements.ntal.main.root.title", "Blood Silver's First Ring");
            json.addProperty("advancements.ntal.main.root.desc", "Obtain a Blood Silver Sword");
            json.addProperty("advancements.ntal.main.toughness.title", "Unbreakable Resolve");
            json.addProperty("advancements.ntal.main.toughness.desc", "Obtain a Toughness Helmet");
            json.addProperty("entity.ntal.skateboard", "Ender Floating Skateboard");
            json.addProperty("entity.ntal.nitre_blast_hammer", "Nitre Blast Hammer");
            json.addProperty("item.ntal.blood_silver_upgrade_smithing_template.applies_to", "Iron Tools & Armor");
            json.addProperty("item.ntal.blood_silver_upgrade_smithing_template.ingredients", "Blood Silver Ingot");
            json.addProperty("item.ntal.blood_silver_upgrade_smithing_template.base_slot_description", "Add iron tool or armor");
            json.addProperty("item.ntal.blood_silver_upgrade_smithing_template.additions_slot_description", "Add blood silver ingot");
            json.addProperty("item.ntal.toughness_upgrade_smithing_template.applies_to", "Netherite Armor");
            json.addProperty("item.ntal.toughness_upgrade_smithing_template.ingredients", "Toughness Ingot");
            json.addProperty("item.ntal.toughness_upgrade_smithing_template.base_slot_description", "Add netherite armor");
            json.addProperty("item.ntal.toughness_upgrade_smithing_template.additions_slot_description", "Add toughness ingot");
            json.addProperty("capability.ntal.blood_silver_weapon.name", "Blood Silver Weapon");
            json.addProperty("capability.ntal.blood_silver_weapon.desc", "Deals %s extra damage to undead");
            json.addProperty("capability.ntal.blood_silver_weapon.sword.desc", "Deals %s extra damage to undead; applies Slowness %s for %s seconds when hitting undead");
            json.addProperty("capability.ntal.blood_silver_weapon.spear.desc", "Deals %s extra damage to undead; applies Slowness %s for %s seconds when hitting undead");
            json.addProperty("capability.ntal.blood_silver_weapon.whip.desc", "Deals %s extra damage to undead; applies Weakness %s for %s seconds when hitting undead");
            json.addProperty("capability.ntal.effect.extra_damage_to_undead", "Extra damage to undead: %s");
            json.addProperty("capability.ntal.effect.apply_mob_effect_to_target", "On hit, applies %s %s for %s seconds");
            json.addProperty("capability.ntal.effect.apply_mob_effect_to_self", "On hit, grants yourself %s %s for %s seconds");
            json.addProperty("capability.ntal.effect.damage_target", "Deals %s damage to the target");
            json.addProperty("capability.ntal.effect.knockback_target", "Knocks the target back %s");
            json.addProperty("capability.ntal.effect.ignite_target", "Ignites the target for %s seconds");
            json.addProperty("capability.ntal.effect.repair_on_block_break", "Repairs %s durability when breaking blocks");
            json.addProperty("capability.ntal.effect.repair_on_hit_entity", "Repairs %s durability when hitting entities");
            json.addProperty("capability.ntal.effect.repair_on_kill_entity", "Repairs %s durability when killing entities");
            json.addProperty("block.ntal.phoenix_tree_wall_sign", "Phoenix Tree Wall Sign");
            json.addProperty("block.ntal.phoenix_tree_wall_hanging_sign", "Phoenix Tree Wall Hanging Sign");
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
            case "blood_silver_whip" -> "血银鞭";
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
            case "stemnquartz_spear" -> "刚镁镗";
            case "nitre" -> "硝青石";
            case "cyan_gunpowder" -> "青火药";
            case "chlorine_gel_bottle" -> "氯凝胶瓶";
            case "crab_meat" -> "青蟹肉";
            case "cooked_crab_meat" -> "熟青蟹肉";
            case "thorny_orange" -> "刺柑";
            case "crab_ceviche" -> "刺柑酿青蟹";
            case "ancient_beast_steak" -> "古兽肉排";
            case "cooked_ancient_beast_steak" -> "熟古兽肉排";
            case "nitre_blast_hammer" -> "硝青爆破锤";
            case "void_nettle_leaf" -> "虚空荨麻叶";
            case "void_canvas" -> "虚空帆布";
            case "ender_floating_skateboard" -> "末地浮空滑板";
            case "silver_ingot" -> "银锭";
            case "blood_silver_ingot" -> "血银锭";
            case "blood_silver_nugget" -> "血银粒";
            case "raw_blood_sliver" -> "粗血银";
            case "active_raw_blood_sliver" -> "激化粗血银";
            case "toughness_ingot" -> "韧铁锭";
            case "toughness_sand" -> "韧铁砂";
            case "slag" -> "熔渣";
            case "phantom_rib" -> "幻翼肋骨";
            case "grimy_lead_ore" -> "秽铅矿石";
            case "raw_grimy_lead" -> "粗秽铅";
            case "grimy_lead_ingot" -> "秽铅锭";
            case "grimy_lead_sword" -> "秽铅剑";
            case "grimy_lead_pickaxe" -> "秽铅镐";
            case "grimy_lead_axe" -> "秽铅斧";
            case "grimy_lead_shovel" -> "秽铅铲";
            case "grimy_lead_hoe" -> "秽铅锄";
            case "blood_silver_upgrade_smithing_template" -> "血银升级锻造模板";
            case "toughness_upgrade_smithing_template" -> "韧性升级锻造模板";
            case "blood_bottle" -> "血瓶";
            case "blood_silver_ore" -> "血银矿石";
            case "deepslate_blood_silver_ore" -> "深层血银矿石";
            case "toughness_billet" -> "韧铁方胚";
            case "toughness_sand_block" -> "铁砂石";
            case "slag_block" -> "熔渣石";
            case "polished_shale" -> "磨制叠层石";
            case "shale_bricks" -> "叠层石砖";
            case "chiseled_shale_bircks" -> "雕刻叠层石砖";
            case "polished_dense_shale" -> "磨制沉密岩";
            case "dense_shale_bircks" -> "沉密岩石砖";
            case "chiseled_dense_shale_bircks" -> "雕刻沉密岩石砖";
            case "trace_fossil" -> "痕迹化石";
            case "tempered_glass" -> "钢化玻璃";
            case "shale_stairs" -> "叠层岩楼梯";
            case "shale_slab" -> "叠层岩台阶";
            case "shale_wall" -> "叠层岩墙";
            case "polished_shale_stairs" -> "磨制叠层石楼梯";
            case "polished_shale_slab" -> "磨制叠层石台阶";
            case "polished_shale_wall" -> "磨制叠层石墙";
            case "shale_bricks_stairs" -> "叠层石砖楼梯";
            case "shale_bricks_slab" -> "叠层石砖台阶";
            case "shale_bricks_wall" -> "叠层石砖墙";
            case "chiseled_shale_bircks_stairs" -> "雕刻叠层石砖楼梯";
            case "chiseled_shale_bircks_slab" -> "雕刻叠层石砖台阶";
            case "chiseled_shale_bircks_wall" -> "雕刻叠层石砖墙";
            case "dense_shale_stairs" -> "沉密岩楼梯";
            case "dense_shale_slab" -> "沉密岩台阶";
            case "dense_shale_wall" -> "沉密岩墙";
            case "polished_dense_shale_stairs" -> "磨制沉密岩楼梯";
            case "polished_dense_shale_slab" -> "磨制沉密岩台阶";
            case "polished_dense_shale_wall" -> "磨制沉密岩墙";
            case "dense_shale_bircks_stairs" -> "沉密岩石砖楼梯";
            case "dense_shale_bircks_slab" -> "沉密岩石砖台阶";
            case "dense_shale_bircks_wall" -> "沉密岩石砖墙";
            case "chiseled_dense_shale_bircks_stairs" -> "雕刻沉密岩石砖楼梯";
            case "chiseled_dense_shale_bircks_slab" -> "雕刻沉密岩石砖台阶";
            case "chiseled_dense_shale_bircks_wall" -> "雕刻沉密岩石砖墙";
            case "phoenix_tree_log" -> "青桐原木";
            case "stripped_phoenix_tree_log" -> "去皮青桐原木";
            case "phoenix_tree_wood" -> "青桐木";
            case "stripped_phoenix_tree_wood" -> "去皮青桐木";
            case "phoenix_tree_planks" -> "青桐木板";
            case "phoenix_tree_leaves" -> "青桐树叶";
            case "flowering_phoenix_tree_leaves" -> "开花青桐树叶";
            case "phoenix_sapling" -> "青桐树苗";
            case "phoenix_tree_door" -> "青桐木门";
            case "phoenix_tree_trapdoor" -> "青桐活板门";
            case "phoenix_tree_fence" -> "青桐栅栏";
            case "phoenix_tree_fence_gate" -> "青桐栅栏门";
            case "phoenix_tree_button" -> "青桐按钮";
            case "phoenix_tree_pressure_plate" -> "青桐压力板";
            case "phoenix_tree_stairs" -> "青桐木楼梯";
            case "phoenix_tree_slab" -> "青桐木台阶";
            case "phoenix_tree_sign" -> "青桐告示牌";
            case "phoenix_tree_hanging_sign" -> "悬挂式青桐告示牌";
            case "phoenix_tree_shelf" -> "青桐置物架";
            case "leather_whip" -> "皮鞭";
            case "stone_whip" -> "石鞭";
            case "iron_whip" -> "铁鞭";
            case "golden_whip" -> "金鞭";
            case "diamond_whip" -> "钻石鞭";
            case "netherite_whip" -> "下界合金鞭";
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
