package net.ntal.ntal.init.data.provider;

import net.minecraft.client.data.models.EquipmentAssetProvider;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.ntal.ntal.NtalMod;
import net.ntal.ntal.init.registry.ModArmorMaterials;

import java.util.function.BiConsumer;

/**
 * Ntal 实体装备渲染数据 Provider。
 *
 * <p>模仿 {@code AvaritiaEquipmentAssetProvider}：26.1.x 的狼铠、挽具等实体装备
 * 不再手写 RenderLayer，而是由 {@code assets/ntal/equipment/*.json} 指定贴图层。
 * 这里的两个 asset 是示例，后续配合自定义物品的 Equippable assetId 使用。</p>
 */
public class NtalEquipmentAssetProvider extends EquipmentAssetProvider {

    public NtalEquipmentAssetProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void registerModels(BiConsumer<ResourceKey<EquipmentAsset>, EquipmentClientInfo> output) {
        output.accept(ModArmorMaterials.BLOOD_SILVER_ARMOR_ASSET,
                humanoidArmor("blood_silver_armor"));
        output.accept(ModArmorMaterials.TOUGHNESS_ARMOR_ASSET,
                humanoidArmor("toughness_armor"));
    }

    private static EquipmentClientInfo humanoidArmor(String texture) {
        Identifier textureId = Identifier.fromNamespaceAndPath(NtalMod.MODID, texture);
        return EquipmentClientInfo.builder()
                .addHumanoidLayers(textureId)
                .build();
    }
}
