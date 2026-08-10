package net.ntal.ntal.init.component.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

/**
 * 亡灵武器效果数据
 * 对应原版 UseEffects / AttackRange 的设计风格
 */
public record UndeadWeaponEffect(
        int extraDamage,        // 对亡灵额外伤害
        String effectId,        // 效果ID (如 "minecraft:slowness")
        int duration,           // 持续时间 (tick)
        int amplifier           // 效果等级
) {

    // ===== 默认值 =====
    public static final UndeadWeaponEffect NONE = new UndeadWeaponEffect(0, "", 0, 0);

    // ===== 预设效果 =====
    public static final UndeadWeaponEffect BLOOD_SILVER_SWORD =
            new UndeadWeaponEffect(2, "minecraft:slowness", 100, 0);

    public static final UndeadWeaponEffect BLOOD_SILVER_WHIP =
            new UndeadWeaponEffect(2, "minecraft:weakness", 100, 0);

    public static final UndeadWeaponEffect BLOOD_SILVER_SPEAR =
            new UndeadWeaponEffect(2, "minecraft:slowness", 100, 0);

    public static final UndeadWeaponEffect BLOOD_SILVER_AXE =
            new UndeadWeaponEffect(2, "", 0, 0);

    public static final UndeadWeaponEffect BLOOD_SILVER_PICKAXE =
            new UndeadWeaponEffect(2, "", 0, 0);

    public static final UndeadWeaponEffect BLOOD_SILVER_SHOVEL =
            new UndeadWeaponEffect(2, "", 0, 0);

    public static final UndeadWeaponEffect BLOOD_SILVER_HOE =
            new UndeadWeaponEffect(2, "", 0, 0);

    // ===== Codec (持久化) =====
    public static final Codec<UndeadWeaponEffect> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                    Codec.INT.optionalFieldOf("extra_damage", NONE.extraDamage)
                            .forGetter(UndeadWeaponEffect::extraDamage),
                    Codec.STRING.optionalFieldOf("effect_id", NONE.effectId)
                            .forGetter(UndeadWeaponEffect::effectId),
                    Codec.INT.optionalFieldOf("duration", NONE.duration)
                            .forGetter(UndeadWeaponEffect::duration),
                    Codec.INT.optionalFieldOf("amplifier", NONE.amplifier)
                            .forGetter(UndeadWeaponEffect::amplifier)
            ).apply(instance, UndeadWeaponEffect::new)
    );

    // ===== StreamCodec (网络同步) =====
    public static final StreamCodec<ByteBuf, UndeadWeaponEffect> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.INT, UndeadWeaponEffect::extraDamage,
            ByteBufCodecs.STRING_UTF8, UndeadWeaponEffect::effectId,
            ByteBufCodecs.INT, UndeadWeaponEffect::duration,
            ByteBufCodecs.INT, UndeadWeaponEffect::amplifier,
            UndeadWeaponEffect::new
    );
}