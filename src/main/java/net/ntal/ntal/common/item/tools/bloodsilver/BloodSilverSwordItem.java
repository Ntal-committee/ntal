package net.ntal.ntal.common.item.tools.bloodsilver;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.ntal.ntal.init.component.data.UndeadWeaponEffect;
import net.ntal.ntal.init.component.type.ModDataComponents;

/**
 * 血银剑物品类，继承自Item类
 * 实现了血银剑的特殊属性和功能
 */
public class BloodSilverSwordItem extends Item {

    /**
     * 构造方法，初始化血银剑的属性
     * 设置了血银剑的材质、攻击伤害和攻击速度
     * 同时添加了不死生物特效组件
     */
    public BloodSilverSwordItem(Item.Properties properties) {
        super(properties.sword(BloodSilverToolMaterial.INSTANCE, 2.0F, -2.4F)
                .component(ModDataComponents.UNDEAD_WEAPON_EFFECT.get(), UndeadWeaponEffect.BLOOD_SILVER_SWORD));
    }

    /**
     * 重写获取攻击伤害加成的方法
     * @param target 目标实体
     * @param damage 基础伤害
     * @param source 伤害来源
     * @return 返回计算后的总伤害，包含对不死生物的额外伤害
     */
    @Override
    public float getAttackDamageBonus(Entity target, float damage, DamageSource source) {
        return super.getAttackDamageBonus(target, damage, source) + BloodSilverWeapon.extraUndeadDamage(target);
    }

    /**
     * 重写击伤敌人的方法
     * 在造成伤害后执行血银剑的特殊效果
     * @param stack 物品堆栈
     * @param target 目标实体
     * @param attacker 攻击者实体
     */
    @Override
    public void hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        super.hurtEnemy(stack, target, attacker);
        BloodSilverWeapon.onHurtEnemy(stack, target, attacker);
    }

    /**
     * 重写物品使用方法
     * 尝试激活玩家的狂怒能力
     * @param level 游戏世界
     * @param player 使用物品的玩家
     * @param hand 交互手
     * @return 交互结果，成功或失败
     */
    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide() && BloodSilverAbilities.activateFury(player)) {
            return InteractionResult.SUCCESS;
        }
        return super.use(level, player, hand);
    }
}
