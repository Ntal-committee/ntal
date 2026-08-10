package net.ntal.ntal.init.data.provider;

import net.minecraft.core.RegistrySetBuilder;
import net.neoforged.neoforge.data.event.GatherDataEvent;

/**
 * Ntal 动态注册表 Provider。
 *
 * <p>模仿 {@code AvaritiaRegistriesProvider}：把自定义 DamageType、Enchantment 等
 * 动态注册表交给 NeoForge 生成内置 datapack 条目。当前没有自定义注册表，只保留空
 * builder；以后定义注册表时在这里调用
 * {@code BUILDER.add(Registries.DAMAGE_TYPE, YourRegistry::bootstrap)}。</p>
 */
public final class NtalRegistriesProvider {

    private static final RegistrySetBuilder BUILDER = new RegistrySetBuilder();

    private NtalRegistriesProvider() {
    }

    public static void register(GatherDataEvent.Client event) {
        event.createDatapackRegistryObjects(BUILDER);
    }
}
