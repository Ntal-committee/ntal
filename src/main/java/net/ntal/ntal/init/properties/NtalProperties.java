package net.ntal.ntal.init.properties;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentInitializers;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.flag.FeatureFlag;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.JukeboxSong;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import net.minecraft.world.level.block.Block;
import net.ntal.ntal.init.component.type.ModDataComponents;

import java.util.function.Supplier;

public class NtalProperties extends Item.Properties {

    public NtalProperties whip(float materialDamageMultiplier) {
        return whip(WhipProperties.withDamageMultiplier(materialDamageMultiplier));
    }

    public NtalProperties whip(WhipProperties whipProperties) {
        return component(ModDataComponents.WHIP_PROPERTIES.get(), whipProperties)
                .component(DataComponents.ATTACK_RANGE, whipProperties.toAttackRange());
    }

    @Override
    public NtalProperties setNoCombineRepair() {
        super.setNoCombineRepair();
        return this;
    }

    @Override
    public NtalProperties food(FoodProperties foodProperties) {
        super.food(foodProperties);
        return this;
    }

    @Override
    public NtalProperties food(FoodProperties foodProperties, Consumable consumable) {
        super.food(foodProperties, consumable);
        return this;
    }

    @Override
    public NtalProperties usingConvertsTo(Item item) {
        super.usingConvertsTo(item);
        return this;
    }

    @Override
    public NtalProperties useCooldown(float seconds) {
        super.useCooldown(seconds);
        return this;
    }

    @Override
    public NtalProperties stacksTo(int max) {
        super.stacksTo(max);
        return this;
    }

    @Override
    public NtalProperties durability(int maxDamage) {
        super.durability(maxDamage);
        return this;
    }

    @Override
    public NtalProperties craftRemainder(Item craftingRemainingItem) {
        super.craftRemainder(craftingRemainingItem);
        return this;
    }

    @Override
    public NtalProperties craftRemainder(ItemStackTemplate craftingRemainingItem) {
        super.craftRemainder(craftingRemainingItem);
        return this;
    }

    @Override
    public NtalProperties rarity(Rarity rarity) {
        super.rarity(rarity);
        return this;
    }

    @Override
    public NtalProperties fireResistant() {
        super.fireResistant();
        return this;
    }

    @Override
    public NtalProperties jukeboxPlayable(ResourceKey<JukeboxSong> song) {
        super.jukeboxPlayable(song);
        return this;
    }

    @Override
    public NtalProperties enchantable(int value) {
        super.enchantable(value);
        return this;
    }

    @Override
    public NtalProperties repairable(Item repairItem) {
        super.repairable(repairItem);
        return this;
    }

    @Override
    public NtalProperties repairable(TagKey<Item> repairItems) {
        super.repairable(repairItems);
        return this;
    }

    @Override
    public NtalProperties equippable(EquipmentSlot slot) {
        super.equippable(slot);
        return this;
    }

    @Override
    public NtalProperties equippableUnswappable(EquipmentSlot slot) {
        super.equippableUnswappable(slot);
        return this;
    }

    @Override
    public NtalProperties tool(
            ToolMaterial material,
            TagKey<Block> minesEfficiently,
            float attackDamageBaseline,
            float attackSpeedBaseline,
            float disableBlockingSeconds
    ) {
        super.tool(material, minesEfficiently, attackDamageBaseline, attackSpeedBaseline, disableBlockingSeconds);
        return this;
    }

    @Override
    public NtalProperties pickaxe(ToolMaterial material, float attackDamageBaseline, float attackSpeedBaseline) {
        super.pickaxe(material, attackDamageBaseline, attackSpeedBaseline);
        return this;
    }

    @Override
    public NtalProperties axe(ToolMaterial material, float attackDamageBaseline, float attackSpeedBaseline) {
        super.axe(material, attackDamageBaseline, attackSpeedBaseline);
        return this;
    }

    @Override
    public NtalProperties hoe(ToolMaterial material, float attackDamageBaseline, float attackSpeedBaseline) {
        super.hoe(material, attackDamageBaseline, attackSpeedBaseline);
        return this;
    }

    @Override
    public NtalProperties shovel(ToolMaterial material, float attackDamageBaseline, float attackSpeedBaseline) {
        super.shovel(material, attackDamageBaseline, attackSpeedBaseline);
        return this;
    }

    @Override
    public NtalProperties sword(ToolMaterial material, float attackDamageBaseline, float attackSpeedBaseline) {
        super.sword(material, attackDamageBaseline, attackSpeedBaseline);
        return this;
    }

    @Override
    public NtalProperties spear(
            ToolMaterial material,
            float attackDuration,
            float damageMultiplier,
            float delay,
            float dismountTime,
            float dismountThreshold,
            float knockbackTime,
            float knockbackThreshold,
            float damageTime,
            float damageThreshold
    ) {
        super.spear(
                material,
                attackDuration,
                damageMultiplier,
                delay,
                dismountTime,
                dismountThreshold,
                knockbackTime,
                knockbackThreshold,
                damageTime,
                damageThreshold
        );
        return this;
    }

    @Override
    public NtalProperties spawnEgg(EntityType<?> type) {
        super.spawnEgg(type);
        return this;
    }

    @Override
    public NtalProperties humanoidArmor(ArmorMaterial material, ArmorType type) {
        super.humanoidArmor(material, type);
        return this;
    }

    @Override
    public NtalProperties wolfArmor(ArmorMaterial material) {
        super.wolfArmor(material);
        return this;
    }

    @Override
    public NtalProperties horseArmor(ArmorMaterial material) {
        super.horseArmor(material);
        return this;
    }

    @Override
    public NtalProperties nautilusArmor(ArmorMaterial material) {
        super.nautilusArmor(material);
        return this;
    }

    @Override
    public NtalProperties trimMaterial(ResourceKey<TrimMaterial> material) {
        super.trimMaterial(material);
        return this;
    }

    @Override
    public NtalProperties requiredFeatures(FeatureFlag... flags) {
        super.requiredFeatures(flags);
        return this;
    }

    @Override
    public NtalProperties requiredFeatures(FeatureFlagSet flags) {
        super.requiredFeatures(flags);
        return this;
    }

    @Override
    public NtalProperties setId(ResourceKey<Item> id) {
        super.setId(id);
        return this;
    }

    @Override
    public NtalProperties overrideDescription(String descriptionId) {
        super.overrideDescription(descriptionId);
        return this;
    }

    @Override
    public NtalProperties useBlockDescriptionPrefix() {
        super.useBlockDescriptionPrefix();
        return this;
    }

    @Override
    public NtalProperties useItemDescriptionPrefix() {
        super.useItemDescriptionPrefix();
        return this;
    }

    @Override
    public <T> NtalProperties component(DataComponentType<T> type, T value) {
        super.component(type, value);
        return this;
    }

    @Override
    public <T> NtalProperties component(Supplier<? extends DataComponentType<T>> componentType, T value) {
        super.component(componentType, value);
        return this;
    }

    @Override
    public <T> NtalProperties delayedComponent(
            DataComponentType<T> type,
            DataComponentInitializers.SingleComponentInitializer<T> initializer
    ) {
        super.delayedComponent(type, initializer);
        return this;
    }

    @Override
    public <T> NtalProperties delayedHolderComponent(DataComponentType<Holder<T>> type, ResourceKey<T> valueKey) {
        super.delayedHolderComponent(type, valueKey);
        return this;
    }

    @Override
    public NtalProperties attributes(ItemAttributeModifiers attributes) {
        super.attributes(attributes);
        return this;
    }
}
