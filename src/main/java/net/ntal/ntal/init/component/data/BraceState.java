package net.ntal.ntal.init.component.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

/**
 * 刚镁镗的架起与冲刺钩住状态。
 * 所有时间字段使用游戏刻，20 tick = 1 秒。
 */
public record BraceState(
        boolean isBracing,       // 是否正在架起格挡
        long braceStartTime,     // 架起开始时间
        int hookedEntityId,      // 被钩住实体 ID，-1 表示无
        long hookEndTime         // 钩住结束时间
) {

    public static final BraceState INITIAL = new BraceState(false, 0L, -1, 0L);

    public BraceState startBrace(long gameTime) {
        return new BraceState(true, gameTime, -1, 0L);
    }

    public BraceState hookEntity(int entityId, long hookEndTime) {
        return new BraceState(true, this.braceStartTime, entityId, hookEndTime);
    }

    public BraceState clear() {
        return INITIAL;
    }

    public static final Codec<BraceState> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.BOOL.fieldOf("is_bracing").forGetter(BraceState::isBracing),
            Codec.LONG.fieldOf("brace_start_time").forGetter(BraceState::braceStartTime),
            Codec.INT.fieldOf("hooked_entity_id").forGetter(BraceState::hookedEntityId),
            Codec.LONG.fieldOf("hook_end_time").forGetter(BraceState::hookEndTime)
    ).apply(instance, BraceState::new));

    public static final StreamCodec<ByteBuf, BraceState> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, BraceState::isBracing,
            ByteBufCodecs.VAR_LONG, BraceState::braceStartTime,
            ByteBufCodecs.VAR_INT, BraceState::hookedEntityId,
            ByteBufCodecs.VAR_LONG, BraceState::hookEndTime,
            BraceState::new
    );
}
