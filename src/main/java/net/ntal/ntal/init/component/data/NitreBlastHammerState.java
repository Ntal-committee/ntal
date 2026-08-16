package net.ntal.ntal.init.component.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

/**
 * 硝青爆破锤的状态数据组件。
 * 所有时间字段都使用游戏刻，20 tick = 1 秒。
 */
public record NitreBlastHammerState(
        int comboCount,             // 普通状态下的连击次数
        long lastAttackGameTime,    // 上次攻击的游戏时间
        boolean smoldering,         // 是否处于阴燃状态
        int smolderAttackCount,     // 阴燃状态下的攻击次数
        long smolderStartGameTime   // 阴燃状态开始的游戏时间
) {

    public static final int COMBO_RESET_TICKS = 80;
    public static final int SMOLDER_DURATION_TICKS = 600;
    public static final int SMOLDER_TRIGGER_COMBO = 6;
    public static final int SMOLDER_ATTACKS = 3;

    public static final NitreBlastHammerState INITIAL =
            new NitreBlastHammerState(0, 0L, false, 0, 0L);

    public boolean shouldResetCombo(long gameTime) {
        return this.comboCount > 0 && gameTime - this.lastAttackGameTime > COMBO_RESET_TICKS;
    }

    public boolean isSmolderExpired(long gameTime) {
        return this.smoldering && gameTime - this.smolderStartGameTime >= SMOLDER_DURATION_TICKS;
    }

    public NitreBlastHammerState reset(long gameTime) {
        return new NitreBlastHammerState(0, gameTime, false, 0, gameTime);
    }

    public NitreBlastHammerState incrementCombo(long gameTime) {
        int nextCombo = this.comboCount + 1;
        if (nextCombo >= SMOLDER_TRIGGER_COMBO) {
            return this.enterSmolder(gameTime);
        }
        return new NitreBlastHammerState(nextCombo, gameTime, false, 0, this.smolderStartGameTime);
    }

    public NitreBlastHammerState enterSmolder(long gameTime) {
        return new NitreBlastHammerState(0, gameTime, true, 0, gameTime);
    }

    public NitreBlastHammerState incrementSmolderAttack(long gameTime) {
        int nextCount = this.smolderAttackCount + 1;
        if (nextCount >= SMOLDER_ATTACKS) {
            return this.reset(gameTime);
        }
        return new NitreBlastHammerState(this.comboCount, gameTime, true, nextCount, this.smolderStartGameTime);
    }

    public static final Codec<NitreBlastHammerState> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("combo_count").forGetter(NitreBlastHammerState::comboCount),
            Codec.LONG.fieldOf("last_attack_game_time").forGetter(NitreBlastHammerState::lastAttackGameTime),
            Codec.BOOL.fieldOf("smoldering").forGetter(NitreBlastHammerState::smoldering),
            Codec.INT.fieldOf("smolder_attack_count").forGetter(NitreBlastHammerState::smolderAttackCount),
            Codec.LONG.fieldOf("smolder_start_game_time").forGetter(NitreBlastHammerState::smolderStartGameTime)
    ).apply(instance, NitreBlastHammerState::new));

    public static final StreamCodec<ByteBuf, NitreBlastHammerState> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, NitreBlastHammerState::comboCount,
            ByteBufCodecs.VAR_LONG, NitreBlastHammerState::lastAttackGameTime,
            ByteBufCodecs.BOOL, NitreBlastHammerState::smoldering,
            ByteBufCodecs.VAR_INT, NitreBlastHammerState::smolderAttackCount,
            ByteBufCodecs.VAR_LONG, NitreBlastHammerState::smolderStartGameTime,
            NitreBlastHammerState::new
    );
}
