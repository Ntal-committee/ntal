package net.ntal.ntal.common.item.tools.bloodsilver;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.ntal.ntal.init.component.data.UndeadWeaponEffect;
import net.ntal.ntal.init.component.type.ModDataComponents;

public class BloodSilverAxeItem extends AxeItem {

    public BloodSilverAxeItem(net.minecraft.world.item.Item.Properties properties) {
        super(BloodSilverToolMaterial.INSTANCE, 4.0F, -3.0F, properties
                .component(ModDataComponents.UNDEAD_WEAPON_EFFECT.get(), UndeadWeaponEffect.BLOOD_SILVER_AXE));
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
