package net.ntal.ntal.api.DataCapability;

import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

/**
 * 数据能力效果接口，定义了能力效果的触发条件、应用方式以及相关配置和工具方法
 */
public interface DataCapabilityEffect {

    /**
     * 获取能力效果的触发条件
     * @return 触发条件的字符串描述
     */
    String getTrigger();

    /**
     * 应用能力效果
     * @param context 能力效果的上下文信息
     */
    void apply(DataCapabilityContext context);

    /**
     * 获取能力效果的提示行信息
     * @return 包含提示信息的行列表，默认为空列表
     */
    default List<TooltipLine> getTooltipLines() {
        return List.of();
    }

    /**
     * 获取能力效果的提示配置
     * @return 提示配置对象，默认为默认配置
     */
    default EffectTooltipConfig getTooltipConfig() {
        return EffectTooltipConfig.DEFAULT;
    }

    /**
     * 提示行记录类，用于存储提示信息的键和参数
     * @param key 提示信息的键
     * @param args 提示信息的参数列表
     */
    record TooltipLine(String key, List<Object> args) {

        /**
         * 创建提示行实例的工厂方法
         * @param key 提示信息的键
         * @param args 提示信息的参数
         * @return 新的提示行实例
         */
        public static TooltipLine of(String key, Object... args) {
            return new TooltipLine(key, List.of(args));
        }
    }

    /**
     * 效果提示配置类，用于配置提示的显示方式
     * @param enabled 是否启用提示
     * @param key 提示信息的键
     * @param color 提示信息的颜色
     */
    record EffectTooltipConfig(boolean enabled, String key, ChatFormatting color) {

        /**
         * 构造函数，确保键不为null
         * @param enabled 是否启用提示
         * @param key 提示信息的键
         * @param color 提示信息的颜色
         */
        public EffectTooltipConfig {
            key = key == null ? "" : key;
        }

        /** 默认提示配置实例 */
        static final EffectTooltipConfig DEFAULT = new EffectTooltipConfig(true, "", ChatFormatting.GRAY);
    }

    /**
     * 格式化数字显示，如果是整数则不显示小数部分
     * @param value 要格式化的数字
     * @return 格式化后的数字字符串
     */
    static String formatNumber(float value) {
        return value == Math.floor(value) ? String.valueOf((int) value) : String.valueOf(value);
    }

    /**
     * 格式化数值范围显示
     * @param range 数值范围
     * @param divisor 除数，用于缩放数值
     * @return 格式化后的范围字符串
     */
    static String formatRange(ValueRange range, float divisor) {
        float min = range.min() / divisor;
        float max = range.max() / divisor;
        return min == max
                ? formatNumber(min)
                : formatNumber(min) + "-" + formatNumber(max);
    }

    /**
     * 格式化放大倍数显示（加1后显示）
     * @param amplifier 放大倍数范围
     * @return 格式化后的放大倍数字符串
     */
    static String formatAmplifier(ValueRange amplifier) {
        float min = amplifier.min() + 1;
        float max = amplifier.max() + 1;
        return min == max
                ? formatNumber(min)
                : formatNumber(min) + "-" + formatNumber(max);
    }

    /**
     * 数值范围记录类，表示一个最小值和最大值范围
     * @param min 最小值
     * @param max 最大值
     */
    record ValueRange(float min, float max) {

        /**
         * 构造函数，确保最小值不大于最大值
         * @param min 最小值
         * @param max 最大值
         */
        public ValueRange {
            if (min > max) {
                throw new IllegalArgumentException("min must be <= max");
            }
        }

        /**
         * 在范围内随机生成一个浮点数
         * @param random 随机数生成器
         * @return 随机生成的浮点数
         */
        public float roll(RandomSource random) {
            return min + random.nextFloat() * (max - min);
        }

        /**
         * 在范围内随机生成一个整数
         * @param random 随机数生成器
         * @return 随机生成的整数
         */
        public int rollInt(RandomSource random) {
            return Math.round(roll(random));
        }
    }

    /**
     * 实体过滤器记录类，用于过滤特定的实体
     * @param id 实体ID
     * @param type 实体类型标签
     */
    record EntityFilter(String id, String type) {

        /**
         * 检查实体是否匹配过滤条件
         * @param entity 要检查的实体
         * @return 如果匹配返回true，否则返回false
         */
        public boolean matches(LivingEntity entity) {
            if (id != null) {
                Identifier entityId = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType());
                return entityId.toString().equals(id);
            }
            if (type != null) {
                return entity.getType().builtInRegistryHolder().is(TagKey.create(
                        Registries.ENTITY_TYPE,
                        Identifier.parse(type.substring(1))
                ));
            }
            return true;
        }
    }

    /**
     * 方块过滤器记录类，用于过滤特定的方块
     * @param id 方块ID
     * @param type 方块类型标签
     */
    record BlockFilter(String id, String type) {

        /**
         * 检查方块状态是否匹配过滤条件
         * @param state 要检查的方块状态
         * @return 如果匹配返回true，否则返回false
         */
        public boolean matches(BlockState state) {
            if (id != null) {
                Identifier blockId = BuiltInRegistries.BLOCK.getKey(state.getBlock());
                return blockId.toString().equals(id);
            }
            if (type != null) {
                return state.is(TagKey.create(
                        Registries.BLOCK,
                        Identifier.parse(type.substring(1))
                ));
            }
            return true;
        }
    }
}
