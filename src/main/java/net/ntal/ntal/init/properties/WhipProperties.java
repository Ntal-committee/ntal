package net.ntal.ntal.init.properties;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.component.AttackRange;

public record WhipProperties(
        float materialDamageMultiplier,  // 材料伤害系数
        float sweepAngle,                // 横扫扇形角度
        float minRange,                  // 最小攻击距离
        float maxRange,                  // 最大攻击距离
        float minCreativeRange,          // 创造模式最小攻击距离
        float maxCreativeRange,          // 创造模式最大攻击距离
        float minDistanceFactor,         // 最近处伤害系数
        float maxDistanceFactor,         // 最远处伤害系数
        float totalDamageCap             // 极限总伤常量
) {

    public static WhipProperties withDamageMultiplier(float materialDamageMultiplier) {
        return new WhipProperties(
                materialDamageMultiplier,
                120.0F,
                2.0F,
                5.0F,
                1.0F,
                7.0F,
                0.5F,
                1.0F,
                5.0F
        );
    }

    public AttackRange toAttackRange() {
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

    public static final Codec<WhipProperties> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.FLOAT.fieldOf("material_damage_multiplier").forGetter(WhipProperties::materialDamageMultiplier),
            Codec.FLOAT.fieldOf("sweep_angle").forGetter(WhipProperties::sweepAngle),
            Codec.FLOAT.fieldOf("min_range").forGetter(WhipProperties::minRange),
            Codec.FLOAT.fieldOf("max_range").forGetter(WhipProperties::maxRange),
            Codec.FLOAT.fieldOf("min_creative_range").forGetter(WhipProperties::minCreativeRange),
            Codec.FLOAT.fieldOf("max_creative_range").forGetter(WhipProperties::maxCreativeRange),
            Codec.FLOAT.fieldOf("min_distance_factor").forGetter(WhipProperties::minDistanceFactor),
            Codec.FLOAT.fieldOf("max_distance_factor").forGetter(WhipProperties::maxDistanceFactor),
            Codec.FLOAT.fieldOf("total_damage_cap").forGetter(WhipProperties::totalDamageCap)
    ).apply(instance, WhipProperties::new));

    public static final StreamCodec<ByteBuf, WhipProperties> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.FLOAT, WhipProperties::materialDamageMultiplier,
            ByteBufCodecs.FLOAT, WhipProperties::sweepAngle,
            ByteBufCodecs.FLOAT, WhipProperties::minRange,
            ByteBufCodecs.FLOAT, WhipProperties::maxRange,
            ByteBufCodecs.FLOAT, WhipProperties::minCreativeRange,
            ByteBufCodecs.FLOAT, WhipProperties::maxCreativeRange,
            ByteBufCodecs.FLOAT, WhipProperties::minDistanceFactor,
            ByteBufCodecs.FLOAT, WhipProperties::maxDistanceFactor,
            ByteBufCodecs.FLOAT, WhipProperties::totalDamageCap,
            WhipProperties::new
    );
}
