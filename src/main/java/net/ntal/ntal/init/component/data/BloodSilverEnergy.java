package net.ntal.ntal.init.component.data;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

/**
 * 血银能量系统数据
 * 管理仇神血怒的能量槽
 */
public record BloodSilverEnergy(
        int currentEnergy,      // 当前能量 (0-20)
        int maxEnergy           // 最大能量 (固定20)
) {

    // ===== 常量 =====
    public static final int MAX_ENERGY = 20;
    public static final BloodSilverEnergy DEFAULT = new BloodSilverEnergy(0, MAX_ENERGY);

    // ===== 行为方法 =====
    public BloodSilverEnergy addEnergy(int amount) {
        int newEnergy = Math.min(this.currentEnergy + amount, this.maxEnergy);
        return new BloodSilverEnergy(newEnergy, this.maxEnergy);
    }

    public BloodSilverEnergy consumeEnergy(int amount) {
        int newEnergy = Math.max(this.currentEnergy - amount, 0);
        return new BloodSilverEnergy(newEnergy, this.maxEnergy);
    }

    public boolean canActivateFury() {
        return this.currentEnergy >= 10;
    }

    // ===== Codec (持久化) =====
    public static final Codec<BloodSilverEnergy> CODEC = Codec.INT
            .xmap(energy -> new BloodSilverEnergy(energy, MAX_ENERGY),
                    BloodSilverEnergy::currentEnergy);

    // ===== StreamCodec (网络同步) =====
    public static final StreamCodec<ByteBuf, BloodSilverEnergy> STREAM_CODEC =
            ByteBufCodecs.INT.map(
                    energy -> new BloodSilverEnergy(energy, MAX_ENERGY),
                    BloodSilverEnergy::currentEnergy
            );
}