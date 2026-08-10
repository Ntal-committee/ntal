package net.ntal.ntal.common.item.tools.bloodsilver;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.world.level.Level;
import net.ntal.ntal.init.component.data.UndeadWeaponEffect;
import net.ntal.ntal.init.component.type.ModDataComponents;
import net.ntal.ntal.init.registry.ModArmorMaterials;

import java.util.List;

/**
 * 血银鞭物品类，继承自Item类
 * 这个类实现了一个名为"血银鞭"的武器物品，具有特定的属性和功能
 */
public class BloodSilverWhipItem extends Item {

    /**
     * 构造函数，初始化血银鞭的属性
     * 设置了耐久度、修复材料、附魔能力、武器组件、工具组件和属性修饰符
     */
    public BloodSilverWhipItem(Item.Properties properties) {
        super(properties
                .durability(834)  // 设置耐久度为834
                .repairable(ModArmorMaterials.REPAIRS_BLOOD_SILVER_ARMOR)  // 设置修复材料为血银护甲材料
                .enchantable(12)  // 设置可附魔等级为12
                .component(DataComponents.WEAPON, new Weapon(2, 0.0F))  // 设置武器组件，基础攻击力为2
                .component(DataComponents.TOOL, new Tool(List.of(), 1.0F, 2, false))  // 设置工具组件
                .attributes(ItemAttributeModifiers.builder()  // 设置属性修饰符
                        .add(Attributes.ATTACK_DAMAGE,  // 添加攻击伤害属性
                                new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, 1.0, AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.MAINHAND)
                        .add(Attributes.ATTACK_SPEED,  // 添加攻击速度属性
                                new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, -2.8, AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.MAINHAND)
                        .build())
                .component(ModDataComponents.UNDEAD_WEAPON_EFFECT.get(), UndeadWeaponEffect.BLOOD_SILVER_WHIP));  // 设置亡灵武器效果
    }

    /**
     * 获取攻击伤害加成
     * @param target 目标实体
     * @param damage 基础伤害
     * @param source 伤害来源
     * @return 计算后的总伤害，包括对亡灵的额外伤害
     */
    @Override
    public float getAttackDamageBonus(Entity target, float damage, DamageSource source) {
        return super.getAttackDamageBonus(target, damage, source) + BloodSilverWeapon.extraUndeadDamage(target);
    }

    /**
     * 击伤敌人时的处理方法
     * @param stack 物品堆
     * @param target 目标实体
     * @param attacker 攻击者实体
     */
    @Override
    public void hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        super.hurtEnemy(stack, target, attacker);
        BloodSilverWeapon.onHurtEnemy(stack, target, attacker);
    }

    /**
     * 使用物品时的处理方法
     * @param level 游戏世界
     * @param player 玩家实体
     * @param hand 交互手
     * @return 交互结果
     */
    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide() && BloodSilverAbilities.activateFury(player)) {  // 在服务器端且激活狂怒能力时
            return InteractionResult.SUCCESS;
        }
        return super.use(level, player, hand);
    }
}
