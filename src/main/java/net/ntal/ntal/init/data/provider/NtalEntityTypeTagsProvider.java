package net.ntal.ntal.init.data.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.ntal.ntal.NtalMod;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

/**
 * Ntal 实体类型标签 Provider。
 *
 * <p>当前没有自定义实体，保留空实现，后续给实体打标签时在这里扩展。</p>
 */
public class NtalEntityTypeTagsProvider extends EntityTypeTagsProvider {

    public NtalEntityTypeTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, NtalMod.MODID);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
    }
}
