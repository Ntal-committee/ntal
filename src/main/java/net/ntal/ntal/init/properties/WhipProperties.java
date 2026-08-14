package net.ntal.ntal.init.properties;

import net.minecraft.world.item.component.AttackRange;

public class WhipProperties {
    private final float materialDamageMultiplier;
    // 以下由基类统一设定，子类不用管
    private final float sweepAngle = 120.0F;          // 更广的扇形范围
    private final float minRange = 2.0F;              // 最小攻击距离
    private final float maxRange = 5.0F;              // 最大攻击距离
    private final float minCreativeRange = 1.0F;      // 创造模式最小攻击距离
    private final float maxCreativeRange = 7.0F;      // 创造模式最大攻击距离
    private final float minDistanceFactor = 0.5F;     // 最近处伤害系数
    private final float maxDistanceFactor = 1.0F;     // 最远处伤害系数
    private final float totalDamageCap = 5.0F;        // 极限总伤常量
    public WhipProperties(float materialDamageMultiplier) {
        this.materialDamageMultiplier = materialDamageMultiplier;
    }

    public float materialDamageMultiplier() {
        return materialDamageMultiplier;
    }

    public float sweepAngle() {
        return sweepAngle;
    }

    public AttackRange attackRange() {
        return new AttackRange(
                minRange,
                maxRange,
                minCreativeRange,
                maxCreativeRange,
                0.0F,
                1.0F
        );
    }

    /**
     * 距离系数，0 到 1 之间。
     * normalizedDistance 是 (实际距离 - minRange) / (maxRange - minRange)。
     */
    public float distanceFactor(float normalizedDistance) {
        float t = Math.max(0.0F, Math.min(1.0F, normalizedDistance));
        return minDistanceFactor + (maxDistanceFactor - minDistanceFactor) * t;
    }

    /**
     * 单个目标的最终伤害系数 = 距离系数 * 材料系数。
     */
    public float sweepDamageMultiplier(float normalizedDistance) {
        return distanceFactor(normalizedDistance) * materialDamageMultiplier;
    }

    /**
     * 一次横扫的总伤害上限，已计入材料系数。
     * 超过后按所有命中单位均摊这个上限值。
     */
    public float totalDamageLimit(float attackDamage) {
        return totalDamageCap * attackDamage * materialDamageMultiplier;
    }
}
