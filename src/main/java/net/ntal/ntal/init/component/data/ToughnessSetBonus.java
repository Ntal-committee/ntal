package net.ntal.ntal.init.component.data;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

/**
 * 韧性防护套装效果数据
 * 该类使用record类型实现，表示一个不可变的数据类型，用于存储和计算韧性防护套装的效果
 */
public record ToughnessSetBonus(
        boolean complete,       // 套装是否完整
        float maxDamageReduction // 最大伤害减免 (单次不超过16点)
) {

    // ===== 常量 =====
    public static final float MAX_DAMAGE = 16.0F;
    public static final ToughnessSetBonus DEFAULT = new ToughnessSetBonus(false, MAX_DAMAGE);

    // ===== 行为方法 =====
    public ToughnessSetBonus setComplete() {
        return new ToughnessSetBonus(true, this.maxDamageReduction);
    }

    public float reduceDamage(float damage) {
        if (!this.complete) return damage;
        return Math.min(damage, this.maxDamageReduction);
    }

    // ===== Codec (持久化) =====
    public static final Codec<ToughnessSetBonus> CODEC = Codec.BOOL
            .xmap(complete -> new ToughnessSetBonus(complete, MAX_DAMAGE),
                    ToughnessSetBonus::complete);

    // ===== StreamCodec (网络同步) =====
    public static final StreamCodec<ByteBuf, ToughnessSetBonus> STREAM_CODEC =
            ByteBufCodecs.BOOL.map(
                    complete -> new ToughnessSetBonus(complete, MAX_DAMAGE),
                    ToughnessSetBonus::complete
            );
}