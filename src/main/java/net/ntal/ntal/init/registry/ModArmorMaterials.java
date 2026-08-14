package net.ntal.ntal.init.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Util;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.ntal.ntal.NtalMod;

import java.util.EnumMap;

/**
 * 注册模组中的所有护甲材质。
 *
 * <p>NeoForge 26.1.2 使用 1.21.5+ 的装备组件系统，护甲材质不再通过
 * {@code armor_material} 注册表注册，而是作为 {@link ArmorMaterial} 记录直接传给物品属性。</p>
 */
public class ModArmorMaterials {

    // ============================================================
    // 一、TagKey - 修复材料
    // ============================================================

    public static final TagKey<Item> REPAIRS_BLOOD_SILVER_ARMOR =
            TagKey.create(Registries.ITEM,
                    Identifier.fromNamespaceAndPath(NtalMod.MODID, "repairs_blood_silver_armor"));

    public static final TagKey<Item> REPAIRS_TOUGHNESS_ARMOR =
            TagKey.create(Registries.ITEM,
                    Identifier.fromNamespaceAndPath(NtalMod.MODID, "repairs_toughness_armor"));

    // ============================================================
    // 二、EquipmentAsset - 盔甲纹理资源
    // ============================================================

    public static final ResourceKey<EquipmentAsset> BLOOD_SILVER_ARMOR_ASSET =
            ResourceKey.create(EquipmentAssets.ROOT_ID,
                    Identifier.fromNamespaceAndPath(NtalMod.MODID, "blood_silver_armor"));

    public static final ResourceKey<EquipmentAsset> TOUGHNESS_ARMOR_ASSET =
            ResourceKey.create(EquipmentAssets.ROOT_ID,
                    Identifier.fromNamespaceAndPath(NtalMod.MODID, "toughness_armor"));

    // ============================================================
    // 三、ArmorMaterial 实例
    // ============================================================

    /**
     * 血银盔甲材料
     * 护甲值: 头盔4, 胸甲6, 护腿5, 鞋子3
     * 韧性: 3
     * 耐久: 33 (每个部件)
     */
    public static final ArmorMaterial BLOOD_SILVER =
            new ArmorMaterial(
                    33,
                    Util.make(new EnumMap<>(ArmorType.class), map -> {
                        map.put(ArmorType.BOOTS, 3);
                        map.put(ArmorType.LEGGINGS, 5);
                        map.put(ArmorType.CHESTPLATE, 6);
                        map.put(ArmorType.HELMET, 4);
                    }),
                    12,              // enchantmentValue
                    SoundEvents.ARMOR_EQUIP_IRON,
                    3.0F,            // toughness
                    0.0F,            // knockbackResistance
                    REPAIRS_BLOOD_SILVER_ARMOR,
                    BLOOD_SILVER_ARMOR_ASSET
            );

    /**
     * 韧性防护盔甲材料
     * 护甲值: 头盔4, 胸甲8, 护腿7, 鞋子3
     * 韧性: 4
     * 耐久: 37 (每个部件)
     * 击退抗性: 1
     */
    public static final ArmorMaterial TOUGHNESS =
            new ArmorMaterial(
                    37,
                    Util.make(new EnumMap<>(ArmorType.class), map -> {
                        map.put(ArmorType.BOOTS, 3);
                        map.put(ArmorType.LEGGINGS, 7);
                        map.put(ArmorType.CHESTPLATE, 8);
                        map.put(ArmorType.HELMET, 4);
                    }),
                    14,              // enchantmentValue
                    SoundEvents.ARMOR_EQUIP_NETHERITE,
                    4.0F,            // toughness
                    0.25F,            // knockbackResistance，10%
                    REPAIRS_TOUGHNESS_ARMOR,
                    TOUGHNESS_ARMOR_ASSET
            );
}