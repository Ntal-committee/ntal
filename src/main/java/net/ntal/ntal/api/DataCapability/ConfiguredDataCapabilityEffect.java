package net.ntal.ntal.api.DataCapability;

import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

import java.util.List;

/**
 * ConfiguredDataCapabilityEffect 是一个最终类，实现了 DataCapabilityEffect 和 DataCapabilityDamageEffect 接口。
 * 这个类用于配置数据能力效果，并提供自定义的工具提示配置。
 */
public final class ConfiguredDataCapabilityEffect
        implements DataCapabilityEffect, DataCapabilityDamageEffect {

    // 委托对象，用于实际执行数据能力效果
    private final DataCapabilityEffect delegate;
    // 效果工具提示配置，用于自定义提示的显示方式
    private final EffectTooltipConfig config;

    /**
     * 构造函数，初始化委托对象和配置对象
     * @param delegate 实际执行数据能力效果的对象
     * @param config 工具提示的配置信息
     */
    public ConfiguredDataCapabilityEffect(DataCapabilityEffect delegate, EffectTooltipConfig config) {
        this.delegate = delegate;
        this.config = config;
    }

    /**
     * 获取触发条件
     * @return 返回触发条件字符串
     */
    @Override
    public String getTrigger() {
        return delegate.getTrigger();
    }

    /**
     * 应用数据能力效果
     * @param context 数据能力上下文
     */
    @Override
    public void apply(DataCapabilityContext context) {
        delegate.apply(context);
    }

    /**
     * 应用伤害效果
     * @param context 数据能力上下文
     * @param event 传入的伤害事件
     */
    @Override
    public void applyDamage(DataCapabilityContext context, LivingIncomingDamageEvent event) {
        // 检查委托对象是否实现了 DataCapabilityDamageEffect 接口
        if (delegate instanceof DataCapabilityDamageEffect damageEffect) {
            damageEffect.applyDamage(context, event);
        }
    }

    /**
     * 获取工具提示配置
     * @return 返回工具提示配置对象
     */
    @Override
    public EffectTooltipConfig getTooltipConfig() {
        return config;
    }

    /**
     * 获取工具提示行
     * @return 返回工具提示行的列表
     */
    @Override
    public List<TooltipLine> getTooltipLines() {
        // 如果工具提示未启用，返回空列表
        if (!config.enabled()) {
            return List.of();
        }

        // 获取委托对象的工具提示行
        List<TooltipLine> lines = delegate.getTooltipLines();
        // 如果配置的键为空或空白，直接返回原始工具提示行
        if (config.key() == null || config.key().isBlank()) {
            return lines;
        }

        // 使用配置的键重新映射工具提示行的参数
        return lines.stream()
                .map(line -> new TooltipLine(config.key(), line.args()))
                .toList();
    }
}
