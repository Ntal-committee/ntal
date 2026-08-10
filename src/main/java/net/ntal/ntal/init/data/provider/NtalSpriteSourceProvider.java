package net.ntal.ntal.init.data.provider;

import net.minecraft.client.renderer.texture.atlas.sources.DirectoryLister;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.AtlasIds;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.data.SpriteSourceProvider;
import net.ntal.ntal.NtalMod;

import java.util.concurrent.CompletableFuture;

/**
 * Ntal 贴图集来源 Provider。
 *
 * <p>模仿 {@code AvaritiaSpriteSourceProvider}：把指定目录下的贴图挂载到贴图集。
 * 这里把 {@code textures/block/} 下的贴图注册进 BLOCKS atlas，供方块模型使用。</p>
 */
public class NtalSpriteSourceProvider extends SpriteSourceProvider {

    public NtalSpriteSourceProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, NtalMod.MODID);
    }

    @Override
    protected void gather() {
        atlas(AtlasIds.BLOCKS).addSource(new DirectoryLister("block", "block/"));
    }
}
