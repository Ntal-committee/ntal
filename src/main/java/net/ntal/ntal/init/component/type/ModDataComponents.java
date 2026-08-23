package net.ntal.ntal.init.component.type;

import net.ntal.ntal.NtalMod;
import net.ntal.ntal.init.component.data.*;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.ntal.ntal.init.properties.WhipProperties;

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

    // ============================================================
    // 三、鞭子系统组件
    // ============================================================

    /**
     * 鞭子属性
     * 存储距离、横扫角度、伤害系数等数据驱动配置
     */
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<WhipProperties>> WHIP_PROPERTIES =
            DATA_COMPONENT_TYPES.register("whip_properties",
                    () -> DataComponentType.<WhipProperties>builder()
                            .persistent(WhipProperties.CODEC)
                            .networkSynchronized(WhipProperties.STREAM_CODEC)
                            .build()
            );

    // ============================================================
    // 四、特殊武器组件
    // ============================================================

    /**
     * 硝青爆破锤状态
     * 存储连击、阴燃状态等数据驱动配置
     */
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<NitreBlastHammerState>> NITRE_BLAST_HAMMER_STATE =
            DATA_COMPONENT_TYPES.register("nitre_blast_hammer_state",
                    () -> DataComponentType.<NitreBlastHammerState>builder()
                            .persistent(NitreBlastHammerState.CODEC)
                            .networkSynchronized(NitreBlastHammerState.STREAM_CODEC)
                            .build()
            );

    /**
     * 刚镁镗架起状态
     * 存储格挡姿态、钩住实体等数据
     */
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<BraceState>> BRACE_STATE =
            DATA_COMPONENT_TYPES.register("brace_state",
                    () -> DataComponentType.<BraceState>builder()
                            .persistent(BraceState.CODEC)
                            .networkSynchronized(BraceState.STREAM_CODEC)
                            .build()
            );
}
