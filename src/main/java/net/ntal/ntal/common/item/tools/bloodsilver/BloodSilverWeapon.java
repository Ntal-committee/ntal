package net.ntal.ntal.common.item.tools.bloodsilver;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.ntal.ntal.init.component.data.UndeadWeaponEffect;
import net.ntal.ntal.init.component.type.ModDataComponents;

/**
 * 血银武器共用逻辑：对亡灵额外伤害、命中附加状态、补充套装能量/触发血怒回血。
 */
public final class BloodSilverWeapon {

    private BloodSilverWeapon() {
    }

    public static boolean isUndead(Entity target) {
        return target instanceof LivingEntity living
                && living.getType().builtInRegistryHolder().is(EntityTypeTags.UNDEAD);
    }

    public static float extraUndeadDamage(Entity target) {
        return isUndead(target) ? 2.0F : 0.0F;
    }

    public static void onHurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        UndeadWeaponEffect effect = stack.get(ModDataComponents.UNDEAD_WEAPON_EFFECT.get());
        if (effect != null && isUndead(target)) {
            applyEffect(target, attacker, effect);
        }

        if (attacker instanceof Player player) {
            BloodSilverAbilities.onBloodSilverAttack(player, target);
        }
    }

    private static void applyEffect(LivingEntity target, LivingEntity attacker, UndeadWeaponEffect effect) {
        String effectId = effect.effectId();
        if (effectId == null || effectId.isBlank() || effect.duration() <= 0) {
            return;
        }

        Identifier id = Identifier.tryParse(effectId);
        if (id == null) {
            return;
        }

        Registry<MobEffect> registry = BuiltInRegistries.MOB_EFFECT;
        registry.getOptional(id).ifPresent(mobEffect -> {
            Holder<MobEffect> holder = registry.wrapAsHolder(mobEffect);
            target.addEffect(new MobEffectInstance(holder, effect.duration(), effect.amplifier()), attacker);
        });
    }
}
