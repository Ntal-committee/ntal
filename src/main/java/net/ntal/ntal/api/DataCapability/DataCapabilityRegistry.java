package net.ntal.ntal.api.DataCapability;

import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * DataCapabilityRegistry 类用于注册和管理数据能力(DataCapability)。
 * 它是一个不可变的(final)类，采用单例模式设计，通过静态方法提供全局访问。
 */
public final class DataCapabilityRegistry {

    /**
     * 使用LinkedHashMap存储数据能力，键为标识符(Identifier)，值为数据能力(DataCapability)。
     * 使用LinkedHashMap可以保持插入顺序，这在某些情况下可能是有用的。
     */
    private static final Map<Identifier, DataCapability> CAPABILITIES = new LinkedHashMap<>();

    /**
     * 私有构造函数，防止外部实例化此类，确保单例模式。
     */
    private DataCapabilityRegistry() {
    }

    /**
     * 设置所有的数据能力，会先清空现有的能力列表。
     * @param capabilities 包含要设置的所有数据能力的集合
     */
    public static void setAll(Collection<DataCapability> capabilities) {
        CAPABILITIES.clear();
        for (DataCapability capability : capabilities) {
            CAPABILITIES.put(capability.getId(), capability);
        }
    }

    /**
     * 获取所有已注册的数据能力。
     * @return 包含所有已注册数据能力的集合
     */
    public static Collection<DataCapability> getAll() {
        return CAPABILITIES.values();
    }

    /**
     * 根据标识符获取特定的数据能力。
     * @param id 要查找的数据能力的标识符
     * @return 对应的数据能力，如果不存在则返回null
     */
    public static DataCapability get(Identifier id) {
        return CAPABILITIES.get(id);
    }

    /**
     * 获取与指定物品栈(ItemStack)匹配的所有数据能力。
     * @param stack 要检查的物品栈
     * @return 包含所有匹配的数据能力的列表
     */
    public static List<DataCapability> getCapabilitiesFor(ItemStack stack) {
        List<DataCapability> result = new ArrayList<>();
        for (DataCapability capability : CAPABILITIES.values()) {
            if (capability.matches(stack)) {
                result.add(capability);
            }
        }
        return result;
    }

    /**
     * 更新指定标识符的数据能力的显示信息。
     * @param id 要更新的数据能力的标识符
     * @param display 新的显示信息
     */
    public static void updateDisplay(Identifier id, DataCapabilityDisplay display) {
        DataCapability capability = CAPABILITIES.get(id);
        if (capability != null) {
            capability.setDisplay(display);
        }
    }
}
