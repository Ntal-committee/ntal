package net.ntal.ntal.common.item.tools;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.AttackRange;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.ntal.ntal.init.component.type.ModDataComponents;
import net.ntal.ntal.init.properties.WhipProperties;
import net.ntal.ntal.init.registry.ModParticles;

import java.util.ArrayList;
import java.util.List;

/**
 * WhipItem类是一个抽象类，继承自Item类，实现了鞭子物品的基本功能。
 * 鞭子会拦截原版玩家攻击，统一结算主目标与横扫伤害。
 */
public abstract class WhipItem extends Item {

    static {
        NeoForge.EVENT_BUS.addListener(WhipItem::onAttackEntity);
    }

    protected WhipItem(Properties properties) {
        super(properties);
    }

    public final WhipProperties getWhipProperties(ItemStack stack) {
        return stack.getOrDefault(
                ModDataComponents.WHIP_PROPERTIES.get(),
                WhipProperties.withDamageMultiplier(1.0F)
        );
    }

    @Override
    public void hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        super.hurtEnemy(stack, target, attacker);
        onWhipHurtEnemy(stack, target, attacker);
    }

    protected void onWhipHurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
    }

    /**
     * 空挥入口：客户端没有实体目标时，由网络包调用此方法执行一次横扫。
     */
    public void performEmptyWhipSweep(Player player, float attackStrengthScale) {
        if (player.level().isClientSide()) {
            return;
        }

        if (!(player.getMainHandItem().getItem() instanceof WhipItem whip)) {
            return;
        }

        player.onAttack();
        whip.doWhipAttack(player.getMainHandItem(), player, null, attackStrengthScale);
    }

    private static void onAttackEntity(AttackEntityEvent event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) {
            return;
        }

        ItemStack stack = player.getMainHandItem();
        if (!(stack.getItem() instanceof WhipItem whip)) {
            return;
        }

        if (!(event.getTarget() instanceof LivingEntity target)) {
            return;
        }

        if (!target.isAttackable() || target.skipAttackInteraction(player)) {
            return;
        }

        AttackRange attackRange = player.getAttackRangeWith(stack);
        if (!attackRange.isInRange(player, target.getBoundingBox(), 0.0)) {
            event.setCanceled(true);
            return;
        }

        float scale = player.getAttackStrengthScale(0.5F);
        event.setCanceled(true);
        player.onAttack();
        whip.doWhipAttack(stack, player, target, scale);
    }

    private void doWhipAttack(ItemStack stack, Player player, LivingEntity primaryTarget, float attackStrengthScale) {
        if (!(player.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        WhipProperties whipProperties = getWhipProperties(stack);
        AttackRange attackRange = player.getAttackRangeWith(stack);
        List<LivingEntity> targets = findSweepTargets(player, attackRange, whipProperties);
        if (primaryTarget != null && !targets.contains(primaryTarget)) {
            targets.add(primaryTarget);
        }

        if (targets.isEmpty()) {
            spawnSweepParticle(serverLevel, player);
            return;
        }

        float attackDamage = (float) player.getAttributeValue(Attributes.ATTACK_DAMAGE)
                * attackStrengthDamageMultiplier(attackStrengthScale);
        DamageSource damageSource = player.damageSources().playerAttack(player);
        float damageLimit = whipProperties.totalDamageLimit(attackDamage);

        List<SweepHit> hits = new ArrayList<>();
        for (LivingEntity target : targets) {
            float normalized = normalizedDistance(player, target, attackRange);
            float damage = attackDamage * whipProperties.sweepDamageMultiplier(normalized);
            hits.add(new SweepHit(target, damage));
        }

        float total = 0.0F;
        for (SweepHit hit : hits) {
            total += hit.damage();
        }

        if (total > damageLimit && total > 0.0F) {
            float factor = damageLimit / total;
            for (int i = 0; i < hits.size(); i++) {
                SweepHit hit = hits.get(i);
                hits.set(i, new SweepHit(hit.entity(), hit.damage() * factor));
            }
        }

        serverLevel.playSound(
                null,
                player.getX(),
                player.getY(),
                player.getZ(),
                SoundEvents.PLAYER_ATTACK_SWEEP,
                player.getSoundSource(),
                1.0F,
                1.0F
        );

        double yaw = Math.toRadians(player.getYRot());
        boolean primaryHurt = false;
        for (SweepHit hit : hits) {
            if (hit.entity().hurtServer(serverLevel, damageSource, hit.damage())) {
                if (hit.entity() == primaryTarget) {
                    primaryHurt = true;
                }
                hit.entity().knockback(
                        0.2F,
                        (float) -Math.sin(yaw),
                        (float) Math.cos(yaw)
                );
                EnchantmentHelper.doPostAttackEffects(serverLevel, hit.entity(), damageSource);
            }
        }

        if (primaryTarget != null && primaryHurt) {
            stack.hurtEnemy(primaryTarget, player);
            stack.postHurtEnemy(primaryTarget, player);
            player.setLastHurtMob(primaryTarget);
        } else if (primaryTarget == null) {
            stack.hurtAndBreak(2, player, EquipmentSlot.MAINHAND);
        }

        player.causeFoodExhaustion(0.1F);
        spawnSweepParticle(serverLevel, player);
    }

    /**
     * 原版未满蓄力的伤害衰减：0.2 + 蓄力比例^2 * 0.8。
     */
    private static float attackStrengthDamageMultiplier(float attackStrengthScale) {
        return 0.2F + attackStrengthScale * attackStrengthScale * 0.8F;
    }

    private List<LivingEntity> findSweepTargets(Player player, AttackRange attackRange, WhipProperties whipProperties) {
        float maxReach = attackRange.effectiveMaxRange(player);
        AABB box = player.getBoundingBox().inflate(maxReach + 1.0, 2.0, maxReach + 1.0);

        List<LivingEntity> candidates = player.level().getEntitiesOfClass(
                LivingEntity.class,
                box,
                entity -> entity != player
                        && !player.isAlliedTo(entity)
                        && !(entity instanceof ArmorStand armorStand && armorStand.isMarker())
        );

        double yaw = Math.toRadians(player.getYRot());
        Vec3 look = new Vec3(-Math.sin(yaw), 0.0, Math.cos(yaw)).normalize();
        float halfAngle = whipProperties.sweepAngle() / 2.0F;
        List<LivingEntity> targets = new ArrayList<>();

        for (LivingEntity entity : candidates) {
            Vec3 offset = entity.getEyePosition()
                    .subtract(player.getEyePosition())
                    .multiply(1.0, 0.0, 1.0);

            if (offset.lengthSqr() < 1.0E-4) {
                continue;
            }

            double angle = Math.toDegrees(Math.acos(
                    Mth.clamp(look.dot(offset.normalize()), -1.0, 1.0)
            ));

            if (angle <= halfAngle
                    && attackRange.isInRange(player, entity.getBoundingBox(), 0.0)
                    && player.hasLineOfSight(entity)) {
                targets.add(entity);
            }
        }

        return targets;
    }

    private float normalizedDistance(Player player, LivingEntity target, AttackRange attackRange) {
        double distance = player.getEyePosition().distanceTo(target.getBoundingBox().getCenter());
        float min = attackRange.effectiveMinRange(player);
        float max = attackRange.effectiveMaxRange(player);
        return (float) ((distance - min) / Math.max(1.0E-4, max - min));
    }

    protected void spawnSweepParticle(ServerLevel level, Player player) {
        double yaw = Math.toRadians(player.getYRot());
        double dx = -Math.sin(yaw);
        double dz = Math.cos(yaw);
        level.sendParticles(
                ModParticles.WHIP_SWEEP.get(),
                player.getX() + dx,
                player.getY(0.5),
                player.getZ() + dz,
                0,
                dx,
                0.0,
                dz,
                0.0
        );
    }

    private record SweepHit(LivingEntity entity, float damage) {
    }
}
