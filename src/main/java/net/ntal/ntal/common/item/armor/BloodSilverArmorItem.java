package net.ntal.ntal.common.item.armor;

import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.equipment.ArmorType;
import net.ntal.ntal.NtalMod;
import net.ntal.ntal.init.registry.ModArmorMaterials;

/**
 * 血银盔甲物品类，继承自Item类
 * 用于创建血银材质的盔甲装备
 */
public class BloodSilverArmorItem extends Item {

    /**
     * 盔甲类型枚举，表示不同的盔甲部位
     */
    private final ArmorType type;

    /**
     * 构造函数，创建血银盔甲物品实例
     * @param物品属性配置
     * @param type 盔甲类型（如胸甲、护腿等）
     */
    public BloodSilverArmorItem(Item.Properties properties, ArmorType type) {
        super(properties
                .humanoidArmor(ModArmorMaterials.BLOOD_SILVER, type)  // 设置人形盔甲属性
                .attributes(buildAttributes(type)));  // 设置自定义属性
        this.type = type;
    }

    /**
     * 获取盔甲类型
     * @return 返回当前盔甲的类型
     */
    public ArmorType getType() {
        return type;
    }

    /**
     * 构建盔甲属性修饰器
     * @param type 盔甲类型
     * @return 返回包含所有属性修饰器的ItemAttributeModifiers对象
     */
    private static ItemAttributeModifiers buildAttributes(ArmorType type) {
        // 创建基础属性修饰器
        ItemAttributeModifiers modifiers = ModArmorMaterials.BLOOD_SILVER.createAttributes(type);
        // 如果是胸甲或护腿，添加额外的韧性值
        if (type == ArmorType.CHESTPLATE || type == ArmorType.LEGGINGS) {
            Identifier id = Identifier.fromNamespaceAndPath(NtalMod.MODID, "blood_silver_extra_toughness");
            modifiers = modifiers.withModifierAdded(
                    Attributes.ARMOR_TOUGHNESS,  // 添加盔甲韧性属性
                    new AttributeModifier(id, 1.0, AttributeModifier.Operation.ADD_VALUE),  // 设置属性值和操作方式
                    EquipmentSlotGroup.bySlot(type.getSlot())  // 应用到对应的装备槽位
            );
        }
        return modifiers;
    }
}
