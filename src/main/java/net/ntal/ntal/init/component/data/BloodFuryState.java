package net.ntal.ntal.init.component.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

/**
 * 仇神血怒状态数据
 */
public record BloodFuryState(
        boolean active,         // 是否激活
        int remainingTicks,     // 剩余持续时间 (tick)
        int totalDuration       // 总持续时间 (15秒 = 300 tick)
) {

    // ===== 常量 =====
    public static final int FURY_DURATION = 300; // 15秒
    public static final BloodFuryState INACTIVE = new BloodFuryState(false, 0, FURY_DURATION);

    // ===== 行为方法 =====
    public BloodFuryState activate() {
        return new BloodFuryState(true, this.totalDuration, this.totalDuration);
    }

    public BloodFuryState deactivate() {
        return new BloodFuryState(false, 0, this.totalDuration);
    }

    public BloodFuryState tick() {
        if (!this.active) return this;
        int newRemaining = this.remainingTicks - 1;
        if (newRemaining <= 0) {
            return new BloodFuryState(false, 0, this.totalDuration);
        }
        return new BloodFuryState(true, newRemaining, this.totalDuration);
    }

    // ===== Codec (持久化) =====
    public static final Codec<BloodFuryState> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                    Codec.BOOL.optionalFieldOf("active", INACTIVE.active)
                            .forGetter(BloodFuryState::active),
                    Codec.INT.optionalFieldOf("remaining_ticks", INACTIVE.remainingTicks)
                            .forGetter(BloodFuryState::remainingTicks),
                    Codec.INT.optionalFieldOf("total_duration", INACTIVE.totalDuration)
                            .forGetter(BloodFuryState::totalDuration)
            ).apply(instance, BloodFuryState::new)
    );

    // ===== StreamCodec (网络同步) =====
    public static final StreamCodec<ByteBuf, BloodFuryState> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, BloodFuryState::active,
            ByteBufCodecs.INT, BloodFuryState::remainingTicks,
            ByteBufCodecs.INT, BloodFuryState::totalDuration,
            BloodFuryState::new
    );
}