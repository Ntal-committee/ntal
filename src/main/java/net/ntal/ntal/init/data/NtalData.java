package net.ntal.ntal.init.data;

import net.minecraft.DetectedVersion;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.metadata.PackMetadataGenerator;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import net.ntal.ntal.NtalMod;
import net.ntal.ntal.init.data.provider.NtalAdvancementProvider;
import net.ntal.ntal.init.data.provider.NtalBlockStateProvider;
import net.ntal.ntal.init.data.provider.NtalDamageTypeTagsProvider;
import net.ntal.ntal.init.data.provider.NtalEntityTypeTagsProvider;
import net.ntal.ntal.init.data.provider.NtalEquipmentAssetProvider;
import net.ntal.ntal.init.data.provider.NtalGlobalLootModifierProvider;
import net.ntal.ntal.init.data.provider.NtalLanguageProvider;
import net.ntal.ntal.init.data.provider.NtalLootTableProvider;
import net.ntal.ntal.init.data.provider.NtalModelProvider;
import net.ntal.ntal.init.data.provider.NtalRegistriesProvider;
import net.ntal.ntal.init.data.provider.NtalSoundDefinitionsProvider;
import net.ntal.ntal.init.data.provider.NtalSpriteSourceProvider;
import net.ntal.ntal.init.data.provider.NtalTagProvider;
import net.ntal.ntal.init.data.provider.recipe.NtalRecipeProvider;

/**
 * Ntal 数据生成入口类。
 *
 * <p>模仿 Re-Avaritia 的 {@code AvaritiaData}，集中注册所有 Provider。
 * 在开发期运行 runData 任务时，这里会把配方、标签、模型、语言、equipment、
 * 战利品表等 JSON 生成到 src/generated/resources。</p>
 */
@EventBusSubscriber(modid = NtalMod.MODID)
public class NtalData {

    /**
     * 数据生成事件入口。
     *
     * @param event NeoForge 客户端数据生成事件
     */
    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        var lookup = event.getLookupProvider();

        // 动态注册表必须最先注册，后续 tag/recipe/loot Provider 才能解析它们。
        NtalRegistriesProvider.register(event);

        // 资源类 Provider
        generator.addProvider(true, new NtalLanguageProvider(output));
        generator.addProvider(true, new NtalModelProvider(output));
        generator.addProvider(true, new NtalBlockStateProvider(output));
        generator.addProvider(true, new NtalSpriteSourceProvider(output, lookup));
        generator.addProvider(true, new NtalSoundDefinitionsProvider(output));
        generator.addProvider(true, new NtalEquipmentAssetProvider(output));

        // 数据类 Provider
        generator.addProvider(true, new NtalRecipeProvider.Runner(output, lookup));
        generator.addProvider(true, new NtalTagProvider(output, lookup));
        generator.addProvider(true, new NtalLootTableProvider(output, lookup));
        generator.addProvider(true, new NtalGlobalLootModifierProvider(output, lookup));
        generator.addProvider(true, new NtalEntityTypeTagsProvider(output, lookup));
        generator.addProvider(true, new NtalDamageTypeTagsProvider(output, lookup));
        generator.addProvider(true, NtalAdvancementProvider.create(output, lookup));

        // 写入资源包元数据，格式版本跟随当前 MC。
        var packFormat = DetectedVersion.BUILT_IN.packVersion(PackType.CLIENT_RESOURCES);
        PackMetadataGenerator metadataProvider = new PackMetadataGenerator(output).add(
                PackMetadataSection.CLIENT_TYPE,
                new PackMetadataSection(Component.literal("Ntal Generated Resources"), packFormat.minorRange())
        );
        generator.addProvider(true, metadataProvider);
    }
}
