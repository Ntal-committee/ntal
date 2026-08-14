package net.ntal.ntal.common.item.tools.bloodsilver;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/**
 * 血银武器共用逻辑：命中时补充套装能量、触发血怒回血。
 */
public final class BloodSilverWeapon {

    private BloodSilverWeapon() {
    }

    public static void onHurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (attacker instanceof Player player) {
            BloodSilverAbilities.onBloodSilverAttack(player, target);
        }
    }
}
