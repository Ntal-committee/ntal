package net.ntal.ntal.common.item.tools.bloodsilver;

import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.ntal.ntal.NtalMod;
import net.ntal.ntal.common.item.armor.BloodSilverArmorItem;
import net.ntal.ntal.init.component.data.BloodFuryState;
import net.ntal.ntal.init.component.data.BloodSilverEnergy;
import net.ntal.ntal.init.component.type.ModDataComponents;

/**
 * 血银套装能量与仇神血怒状态管理。
 */
public final class BloodSilverAbilities {

    private static final Identifier FURY_ATTACK_SPEED =
            Identifier.fromNamespaceAndPath(NtalMod.MODID, "blood_fury_attack_speed");
    private static final Identifier FURY_ENTITY_REACH =
            Identifier.fromNamespaceAndPath(NtalMod.MODID, "blood_fury_entity_reach");

    private BloodSilverAbilities() {
    }

    public static void tickPlayer(Player player) {
        if (countEquippedBloodSilverArmor(player) < 2) {
            player.setComponent(ModDataComponents.BLOOD_SILVER_ENERGY.get(), BloodSilverEnergy.DEFAULT);
            player.setComponent(ModDataComponents.BLOOD_FURY_STATE.get(), BloodFuryState.INACTIVE);
            removeFuryModifiers(player);
            return;
        }

        BloodFuryState fury = player.get(ModDataComponents.BLOOD_FURY_STATE.get());
        if (fury == null) {
            fury = BloodFuryState.INACTIVE;
        }

        if (fury.active()) {
            addFuryModifiers(player);
            fury = fury.tick();
            player.setComponent(ModDataComponents.BLOOD_FURY_STATE.get(), fury);
            if (!fury.active()) {
                removeFuryModifiers(player);
            }
        } else {
            removeFuryModifiers(player);
        }
    }

    public static boolean activateFury(Player player) {
        if (countEquippedBloodSilverArmor(player) < 2) {
            return false;
        }

        BloodSilverEnergy energy = getEnergy(player);
        BloodFuryState fury = getFury(player);
        if (!energy.canActivateFury() || fury.active()) {
            return false;
        }

        player.setComponent(ModDataComponents.BLOOD_SILVER_ENERGY.get(), energy.consumeEnergy(10));
        player.setComponent(ModDataComponents.BLOOD_FURY_STATE.get(), fury.activate());
        addFuryModifiers(player);
        return true;
    }

    public static void onBloodSilverAttack(Player player, LivingEntity target) {
        if (countEquippedBloodSilverArmor(player) < 2) {
            return;
        }

        BloodSilverEnergy energy = getEnergy(player);
        player.setComponent(ModDataComponents.BLOOD_SILVER_ENERGY.get(), energy.addEnergy(1));

        if (getFury(player).active()) {
            player.heal(2.0F);
        }
    }

    private static int countEquippedBloodSilverArmor(Player player) {
        int count = 0;
        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            ItemStack stack = player.getItemBySlot(slot);
            if (stack.getItem() instanceof BloodSilverArmorItem) {
                count++;
            }
        }
        return count;
    }

    private static BloodSilverEnergy getEnergy(Player player) {
        BloodSilverEnergy energy = player.get(ModDataComponents.BLOOD_SILVER_ENERGY.get());
        return energy == null ? BloodSilverEnergy.DEFAULT : energy;
    }

    private static BloodFuryState getFury(Player player) {
        BloodFuryState fury = player.get(ModDataComponents.BLOOD_FURY_STATE.get());
        return fury == null ? BloodFuryState.INACTIVE : fury;
    }

    private static void addFuryModifiers(Player player) {
        AttributeInstance attackSpeed = player.getAttribute(Attributes.ATTACK_SPEED);
        if (attackSpeed != null && !attackSpeed.hasModifier(FURY_ATTACK_SPEED)) {
            attackSpeed.addTransientModifier(
                    new AttributeModifier(FURY_ATTACK_SPEED, 0.2, AttributeModifier.Operation.ADD_VALUE)
            );
        }

        AttributeInstance entityReach = player.getAttribute(Attributes.ENTITY_INTERACTION_RANGE);
        if (entityReach != null && !entityReach.hasModifier(FURY_ENTITY_REACH)) {
            entityReach.addTransientModifier(
                    new AttributeModifier(FURY_ENTITY_REACH, 0.5, AttributeModifier.Operation.ADD_VALUE)
            );
        }
    }

    private static void removeFuryModifiers(Player player) {
        AttributeInstance attackSpeed = player.getAttribute(Attributes.ATTACK_SPEED);
        if (attackSpeed != null) {
            attackSpeed.removeModifier(FURY_ATTACK_SPEED);
        }

        AttributeInstance entityReach = player.getAttribute(Attributes.ENTITY_INTERACTION_RANGE);
        if (entityReach != null) {
            entityReach.removeModifier(FURY_ENTITY_REACH);
        }
    }
}
