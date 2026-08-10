package net.ntal.ntal.init.data.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.damagesource.DamageType;
import net.ntal.ntal.NtalMod;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

/**
 * Ntal 伤害类型标签 Provider。
 *
 * <p>模仿 {@code AvaritiaDamageTypeTagsProvider}：给自定义伤害类型打上
 * {@code minecraft:bypasses_armor} 等标签。当前没有自定义伤害类型，先保留空实现；
 * 以后定义 {@code NtalDamageTypes} 后在这里调用
 * {@code getOrCreateRawBuilder(tag).addElement(customDamageType.identifier())}。</p>
 */
public class NtalDamageTypeTagsProvider extends TagsProvider<DamageType> {

    public NtalDamageTypeTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, Registries.DAMAGE_TYPE, registries, NtalMod.MODID);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        // 示例：
        // getOrCreateRawBuilder(DamageTypeTags.BYPASSES_ARMOR)
        //         .addElement(Identifier.fromNamespaceAndPath(NtalMod.MODID, "example_damage"));
    }
}
