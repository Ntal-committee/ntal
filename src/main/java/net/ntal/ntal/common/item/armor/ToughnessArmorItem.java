package net.ntal.ntal.common.item.armor;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorType;
import net.ntal.ntal.init.registry.ModArmorMaterials;

/**
 * ToughnessArmorItem类，用于创建具有韧性属性的盔甲物品
 * 继承自Item类，是Minecraft模组中自定义盔甲物品的实现
 */
public class ToughnessArmorItem extends Item {

    private final ArmorType type; // 盔甲类型，如头盔、胸甲、护腿或靴子

    /**
     * ToughnessArmorItem的构造函数
     * @param properties 物品的属性设置
     * @param type 盔甲的类型（头部、胸部、腿部或脚部）
     */
    public ToughnessArmorItem(Item.Properties properties, ArmorType type) {
        super(properties.humanoidArmor(ModArmorMaterials.TOUGHNESS, type));
        this.type = type;
    }

    /**
     * 获取盔甲类型的方法
     * @return 返回盔甲的类型（ArmorType）
     */
    public ArmorType getType() {
        return type;
    }
}
