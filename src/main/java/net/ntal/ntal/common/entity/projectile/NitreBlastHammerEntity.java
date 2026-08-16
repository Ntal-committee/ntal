package net.ntal.ntal.common.entity.projectile;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.ntal.ntal.common.item.tools.special.NitreBlastHammerItem;
import net.ntal.ntal.init.registry.ModItems;

/**
 * 硝青爆破锤投掷物。
 * 飞出 12 格后返回投掷者，命中实体或方块时触发安全爆炸并立即进入返回状态。
 */
public class NitreBlastHammerEntity extends ThrowableProjectile implements ItemSupplier {

    private static final double MAX_RANGE = 12.0;
    private static final double THROW_SPEED = 1.2;
    private static final double RETURN_SPEED = 1.4;
    private static final int MAX_LIFETIME_TICKS = 600;
    private static final float THROWN_DAMAGE = 5.0F;
    private static final float THROWN_EXPLOSION_RADIUS = 2.2F;

    private static final EntityDataAccessor<ItemStack> DATA_ITEM_STACK =
            SynchedEntityData.defineId(NitreBlastHammerEntity.class, EntityDataSerializers.ITEM_STACK);
    private static final EntityDataAccessor<Boolean> DATA_RETURNING =
            SynchedEntityData.defineId(NitreBlastHammerEntity.class, EntityDataSerializers.BOOLEAN);

    private Vec3 throwOrigin = Vec3.ZERO;
    private Vec3 throwDirection = Vec3.ZERO;

    public NitreBlastHammerEntity(EntityType<? extends NitreBlastHammerEntity> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder entityData) {
        entityData.define(DATA_ITEM_STACK, ItemStack.EMPTY);
        entityData.define(DATA_RETURNING, false);
    }

    public void setThrownItem(ItemStack stack) {
        this.entityData.set(DATA_ITEM_STACK, stack.copy());
    }

    public void setThrowOrigin(Vec3 origin) {
        this.throwOrigin = origin;
    }

    public void setThrowDirection(Vec3 direction) {
        if (direction.lengthSqr() > 1.0E-4) {
            this.throwDirection = direction.normalize();
        }
    }

    @Override
    public ItemStack getItem() {
        return this.entityData.get(DATA_ITEM_STACK);
    }

    @Override
    protected double getDefaultGravity() {
        return 0.0;
    }

    @Override
    protected boolean canHitEntity(Entity entity) {
        return super.canHitEntity(entity) && !entity.equals(this.getOwner());
    }

    @Override
    public void tick() {
        if (!this.level().isClientSide()) {
            if (this.tickCount > MAX_LIFETIME_TICKS) {
                this.dropItemAndDiscard();
                return;
            }

            if (!this.isReturning()) {
                if (this.throwOrigin.distanceToSqr(this.position()) >= MAX_RANGE * MAX_RANGE) {
                    this.startReturning();
                } else if (this.throwDirection.lengthSqr() > 1.0E-4) {
                    this.setDeltaMovement(this.throwDirection.scale(THROW_SPEED));
                }
            } else {
                Entity owner = this.getOwner();
                if (!(owner instanceof LivingEntity livingOwner) || !owner.isAlive()) {
                    this.dropItemAndDiscard();
                    return;
                }

                Vec3 toOwner = livingOwner.getEyePosition().subtract(this.position());
                if (toOwner.lengthSqr() < 1.44) {
                    this.returnToOwner(livingOwner);
                    return;
                }
                this.setDeltaMovement(toOwner.normalize().scale(RETURN_SPEED));
            }
        }

        super.tick();
    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        if (this.level().isClientSide()) {
            return;
        }
        if (!(hitResult.getEntity() instanceof LivingEntity target)) {
            return;
        }

        ServerLevel serverLevel = (ServerLevel) this.level();
        Entity owner = this.getOwner();
        target.hurtServer(serverLevel, this.level().damageSources().thrown(this, owner), THROWN_DAMAGE);

        Vec3 away = target.position().subtract(this.position());
        target.knockback(2.2, away.x, away.z);
        NitreBlastHammerItem.performSafeExplosion(
                serverLevel,
                hitResult.getLocation(),
                this,
                owner,
                THROWN_EXPLOSION_RADIUS
        );
        this.startReturning();
    }

    @Override
    protected void onHitBlock(BlockHitResult hitResult) {
        if (this.level().isClientSide()) {
            return;
        }

        NitreBlastHammerItem.performSafeExplosion(
                (ServerLevel) this.level(),
                hitResult.getLocation(),
                this,
                this.getOwner(),
                THROWN_EXPLOSION_RADIUS
        );
        this.startReturning();
    }

    private void startReturning() {
        this.entityData.set(DATA_RETURNING, true);
    }

    private boolean isReturning() {
        return this.entityData.get(DATA_RETURNING);
    }

    private void returnToOwner(LivingEntity owner) {
        if (this.level() instanceof ServerLevel serverLevel) {
            ItemStack stack = this.getItem().copy();
            if (!stack.isEmpty()) {
                if (owner instanceof Player player) {
                    stack.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
                    if (!stack.isEmpty()) {
                        player.getInventory().placeItemBackInInventory(stack);
                    }
                } else {
                    this.spawnAtLocation(serverLevel, stack);
                }
            }
            this.level().playSound(
                    null,
                    this.getX(),
                    this.getY(),
                    this.getZ(),
                    SoundEvents.TRIDENT_RETURN,
                    SoundSource.PLAYERS,
                    1.0F,
                    1.0F
            );
        }
        this.discard();
    }

    private void dropItemAndDiscard() {
        if (this.level() instanceof ServerLevel serverLevel && !this.getItem().isEmpty()) {
            this.spawnAtLocation(serverLevel, this.getItem());
        }
        this.discard();
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putDouble("StartX", this.throwOrigin.x);
        output.putDouble("StartY", this.throwOrigin.y);
        output.putDouble("StartZ", this.throwOrigin.z);
        output.putDouble("DirX", this.throwDirection.x);
        output.putDouble("DirY", this.throwDirection.y);
        output.putDouble("DirZ", this.throwDirection.z);
        output.putBoolean("Returning", this.isReturning());
        output.store("Item", ItemStack.CODEC, this.getItem());
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.throwOrigin = new Vec3(
                input.getDoubleOr("StartX", 0.0),
                input.getDoubleOr("StartY", 0.0),
                input.getDoubleOr("StartZ", 0.0)
        );
        this.throwDirection = new Vec3(
                input.getDoubleOr("DirX", 0.0),
                input.getDoubleOr("DirY", 0.0),
                input.getDoubleOr("DirZ", 0.0)
        );
        if (this.throwDirection.lengthSqr() < 1.0E-4 && this.getDeltaMovement().lengthSqr() > 1.0E-4) {
            this.throwDirection = this.getDeltaMovement().normalize();
        }
        this.entityData.set(DATA_RETURNING, input.getBooleanOr("Returning", false));

        ItemStack stack = input.read("Item", ItemStack.CODEC).orElse(ItemStack.EMPTY);
        if (stack.isEmpty()) {
            stack = new ItemStack(ModItems.NITRE_BLAST_HAMMER.get());
        }
        this.entityData.set(DATA_ITEM_STACK, stack);
    }
}
