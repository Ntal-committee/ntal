package net.ntal.ntal.common.item.tools.bloodsilver;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.ntal.ntal.init.component.data.UndeadWeaponEffect;
import net.ntal.ntal.init.component.type.ModDataComponents;

public class BloodSilverSpearItem extends Item {

    public BloodSilverSpearItem(Item.Properties properties) {
        super(properties
                .spear(BloodSilverToolMaterial.INSTANCE, 1.05F, 1.075F, 0.5F, 3.0F, 10.0F, 6.5F, 5.1F, 10.0F, 4.6F)
                .component(ModDataComponents.UNDEAD_WEAPON_EFFECT.get(), UndeadWeaponEffect.BLOOD_SILVER_SPEAR));
    }

    @Override
    public float getAttackDamageBonus(Entity target, float damage, DamageSource source) {
        return super.getAttackDamageBonus(target, damage, source) + BloodSilverWeapon.extraUndeadDamage(target);
    }

    @Override
    public void hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        super.hurtEnemy(stack, target, attacker);
        BloodSilverWeapon.onHurtEnemy(stack, target, attacker);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide() && BloodSilverAbilities.activateFury(player)) {
            return InteractionResult.SUCCESS;
        }
        return super.use(level, player, hand);
    }
}
