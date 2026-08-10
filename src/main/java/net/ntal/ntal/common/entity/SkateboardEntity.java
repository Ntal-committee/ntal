package net.ntal.ntal.common.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.ntal.ntal.init.registry.ModItems;

public class SkateboardEntity extends Boat {

    // 飞行控制参数
    private static final double MAX_HORIZONTAL_SPEED = 3.0;
    private static final double MAX_VERTICAL_SPEED = 1.0;
    private static final double ACCELERATE = 0.15;
    private static final double BOOST_ACCELERATION = 0.15;
    private static final double ASCENT_SPEED = 0.15;
    private static final double STRAFE_MULTIPLIER = 0.8;
    private static final float TURN_SPEED = 4.5F;
    private static final float PITCH_SPEED = 3.0F;

    private float prevYRotForRider;

    public SkateboardEntity(EntityType<? extends SkateboardEntity> type, Level level) {
        super(type, level, () -> ModItems.ENDER_FLOATING_SKATEBOARD.get());
    }

    @Override
    public boolean isPickable() { return true; }

    @Override
    public boolean isPushable() { return true; }

    @Override
    protected double rideHeight(EntityDimensions dimensions) { return 0.5; }

    @Override
    protected double getDefaultGravity() { return 0.0; }

    @Override
    protected Vec3 getPassengerAttachmentPoint(Entity passenger, EntityDimensions dimensions, float partialTick) {
        return new Vec3(0.0, 0.5, 0.0);
    }

    @Override
    protected void positionRider(Entity passenger, Entity.MoveFunction moveFunction) {
        super.positionRider(passenger, moveFunction);
        if (this.level().isClientSide()) return;

        float delta = Mth.wrapDegrees(this.getYRot() - this.prevYRotForRider);
        this.prevYRotForRider = this.getYRot();
        if (Math.abs(delta) > 0.05F) {
            passenger.setYRot(passenger.getYRot() + delta);
            passenger.setYHeadRot(passenger.getYHeadRot() + delta);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.isRemoved()) return;

        if (this.getControllingPassenger() instanceof Player player) {
            applyPlayerControl(player);
        } else {
            this.setDeltaMovement(Vec3.ZERO);
        }
    }

    private void applyPlayerControl(Player player) {
        Vec3 look = player.getLookAngle();
        Vec3 right = new Vec3(-look.z, 0.0, look.x).normalize();
        float forward = player.zza;
        float strafe = player.xxa;
        boolean boosting = player.isJumping();

        double accel = boosting ? ACCELERATE + BOOST_ACCELERATION : ACCELERATE;

        // 计算目标速度
        double targetX = (look.x * forward + right.x * strafe * STRAFE_MULTIPLIER) * MAX_HORIZONTAL_SPEED;
        double targetY = look.y * forward * MAX_HORIZONTAL_SPEED + (boosting ? ASCENT_SPEED : 0.0);
        double targetZ = (look.z * forward + right.z * strafe * STRAFE_MULTIPLIER) * MAX_HORIZONTAL_SPEED;

        // 平滑过渡并应用速度
        Vec3 v = this.getDeltaMovement();
        this.setDeltaMovement(
                smooth(v.x, targetX, accel),
                Mth.clamp(smooth(v.y, targetY, accel), -MAX_VERTICAL_SPEED, MAX_VERTICAL_SPEED),
                smooth(v.z, targetZ, accel)
        );

        // 转向
        this.setYRot(Mth.approachDegrees(this.getYRot(), player.getYRot(), TURN_SPEED));
        this.setXRot(Mth.approach(this.getXRot(), player.getXRot() * 0.5F, PITCH_SPEED));
    }

    private double smooth(double current, double target, double acceleration) {
        return Mth.clamp(
                current + Mth.clamp(target - current, -acceleration, acceleration),
                -MAX_HORIZONTAL_SPEED, MAX_HORIZONTAL_SPEED
        );
    }

    @Override
    public InteractionResult interact(Player player, InteractionHand hand, Vec3 interactionPoint) {
        if (player.isShiftKeyDown()) return InteractionResult.PASS;
        if (this.level().isClientSide()) return InteractionResult.SUCCESS;
        return player.startRiding(this) ? InteractionResult.CONSUME : InteractionResult.FAIL;
    }

    @Override
    protected boolean canAddPassenger(Entity passenger) {
        return this.getPassengers().isEmpty();
    }

    @Override
    protected int getMaxPassengers() {
        return 1;
    }
}
