package net.ntal.ntal.api.DataCapability;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.Map;

/**
 * DataCapability类，表示一个数据能力，用于定义物品的匹配规则、效果和显示方式
 */
public final class DataCapability {

    /**
     * 物品匹配器接口，用于判断物品栈是否匹配特定条件
     * 使用sealed接口限制实现类只能是ItemIdMatcher和ItemTagMatcher
     */
    public sealed interface ItemMatcher permits ItemIdMatcher, ItemTagMatcher {
        /**
         * 判断给定的物品栈是否匹配条件
         * @param stack 要检查的物品栈
         * @return 如果匹配返回true，否则返回false
         */
        boolean matches(ItemStack stack);
    }

    /**
     * 基于物品ID的匹配器
     * @param id 物品的标识符
     */
    public record ItemIdMatcher(Identifier id) implements ItemMatcher {
        @Override
        public boolean matches(ItemStack stack) {
            // 检查物品栈中的物品是否与指定的ID匹配
            return id.equals(BuiltInRegistries.ITEM.getKey(stack.getItem()));
        }
    }

    /**
     * 基于物品标签的匹配器
     * @param tag 物品的标签键
     */
    public record ItemTagMatcher(TagKey<Item> tag) implements ItemMatcher {
        @Override
        public boolean matches(ItemStack stack) {
            // 检查物品栈是否包含指定的标签
            return stack.is(tag);
        }
    }



    // 数据能力的私有字段
    private final Identifier id; // 能力的唯一标识符
    private final List<ItemMatcher> matchers; // 物品匹配器列表
    private final List<DataCapabilityEffect> defaultEffects; // 默认效果列表
    private final Map<Identifier, List<DataCapabilityEffect>> entryEffects; // 特定条目效果映射
    private final Map<Identifier, DataCapabilityDisplay> entryDisplays; // 特定条目显示映射
    private DataCapabilityDisplay display; // 默认显示方式

    /**
     * 构造函数，初始化数据能力
     * @param id 能力的唯一标识符
     * @param matchers 物品匹配器列表
     * @param display 默认显示方式
     * @param defaultEffects 默认效果列表
     * @param entryEffects 特定条目效果映射
     * @param entryDisplays 特定条目显示映射
     */
    public DataCapability(
            Identifier id,
            List<ItemMatcher> matchers,
            DataCapabilityDisplay display,
            List<DataCapabilityEffect> defaultEffects,
            Map<Identifier, List<DataCapabilityEffect>> entryEffects,
            Map<Identifier, DataCapabilityDisplay> entryDisplays
    ) {
        this.id = id;
        this.matchers = List.copyOf(matchers);
        this.display = display;
        this.defaultEffects = List.copyOf(defaultEffects);
        this.entryEffects = Map.copyOf(entryEffects);
        this.entryDisplays = Map.copyOf(entryDisplays);
    }

    // getter方法
    public Identifier getId() {
        return id;
    }

    public List<ItemMatcher> getMatchers() {
        return matchers;
    }

    public DataCapabilityDisplay getDisplay() {
        return display;
    }

    public List<DataCapabilityEffect> getDefaultEffects() {
        return defaultEffects;
    }

    public Map<Identifier, List<DataCapabilityEffect>> getEntryEffects() {
        return entryEffects;
    }

    public Map<Identifier, DataCapabilityDisplay> getEntryDisplays() {
        return entryDisplays;
    }

    /**
     * 检查物品栈是否匹配此能力
     * @param stack 要检查的物品栈
     * @return 如果任一匹配器匹配则返回true
     */
    public boolean matches(ItemStack stack) {
        return matchers.stream().anyMatch(matcher -> matcher.matches(stack));
    }

    /**
     * 获取物品栈对应的特效列表
     * @param stack 要检查的物品栈
     * @return 特定条目效果或默认效果
     */
    public List<DataCapabilityEffect> effectsFor(ItemStack stack) {
        List<DataCapabilityEffect> entry = entryEffects.get(BuiltInRegistries.ITEM.getKey(stack.getItem()));
        return entry != null ? entry : defaultEffects;
    }

    /**
     * 获取物品栈对应的显示方式
     * @param stack 要检查的物品栈
     * @return 特定条目显示或默认显示
     */
    public DataCapabilityDisplay displayFor(ItemStack stack) {
        DataCapabilityDisplay entryDisplay = entryDisplays.get(BuiltInRegistries.ITEM.getKey(stack.getItem()));
        return entryDisplay != null ? entryDisplay : display;
    }

    /**
     * 设置默认显示方式
     * @param display 要设置的显示方式
     */
    public void setDisplay(DataCapabilityDisplay display) {
        this.display = display;
    }
}
