package net.ntal.ntal.init.component.type;

import net.ntal.ntal.NtalMod;
import net.ntal.ntal.init.component.data.*;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * 数据组件类型注册
 * 对应原版 DataComponents 类
 * 集中声明所有组件类型
 */
public class ModDataComponents {

    // ===== 注册器 =====
    public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENT_TYPES =
            DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, NtalMod.MODID);

    // ============================================================
    // 一、武器相关组件
    // ============================================================

    /**
     * 亡灵武器效果
     * 用于血银系列武器
     */
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<UndeadWeaponEffect>> UNDEAD_WEAPON_EFFECT =
            DATA_COMPONENT_TYPES.register("undead_weapon_effect",
                    () -> DataComponentType.<UndeadWeaponEffect>builder()
                            .persistent(UndeadWeaponEffect.CODEC)
                            .networkSynchronized(UndeadWeaponEffect.STREAM_CODEC)
                            .build()
            );
    // ============================================================
    // 二、盔甲系统组件
    // ============================================================

    /**
     * 血银能量槽
     * 存储玩家的血银套装能量
     */
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<BloodSilverEnergy>> BLOOD_SILVER_ENERGY =
            DATA_COMPONENT_TYPES.register("blood_silver_energy",
                    () -> DataComponentType.<BloodSilverEnergy>builder()
                            .persistent(BloodSilverEnergy.CODEC)
                            .networkSynchronized(BloodSilverEnergy.STREAM_CODEC)
                            .build()
            );

    /**
     * 仇神血怒状态
     */
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<BloodFuryState>> BLOOD_FURY_STATE =
            DATA_COMPONENT_TYPES.register("blood_fury_state",
                    () -> DataComponentType.<BloodFuryState>builder()
                            .persistent(BloodFuryState.CODEC)
                            .networkSynchronized(BloodFuryState.STREAM_CODEC)
                            .build()
            );

    /**
     * 韧性防护套装效果
     */
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<ToughnessSetBonus>> TOUGHNESS_SET_BONUS =
            DATA_COMPONENT_TYPES.register("toughness_set_bonus",
                    () -> DataComponentType.<ToughnessSetBonus>builder()
                            .persistent(ToughnessSetBonus.CODEC)
                            .networkSynchronized(ToughnessSetBonus.STREAM_CODEC)
                            .build()
            );
}