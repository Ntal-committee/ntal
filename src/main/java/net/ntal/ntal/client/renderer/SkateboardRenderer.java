package net.ntal.ntal.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.ntal.ntal.NtalMod;
import net.ntal.ntal.client.entities.model.SkateboardModel;
import net.ntal.ntal.common.entity.SkateboardEntity;

public class SkateboardRenderer extends EntityRenderer<SkateboardEntity, SkateboardRenderState> {

    public static final Identifier SKATEBOARD_TEXTURE =
            Identifier.fromNamespaceAndPath(NtalMod.MODID, "textures/entity/skateboard.png");

    private final SkateboardModel model;

    public SkateboardRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new SkateboardModel(context.bakeLayer(SkateboardModel.LAYER_LOCATION));
        this.shadowRadius = 0.4F;
    }

    @Override
    public SkateboardRenderState createRenderState() {
        return new SkateboardRenderState();
    }

    @Override
    public void extractRenderState(SkateboardEntity entity, SkateboardRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.yaw = entity.getYRot(partialTick);
        state.wobble = computeWobble(entity);
    }

    private static float computeWobble(SkateboardEntity entity) {
        float since = entity.tickCount - entity.getHurtTime();
        if (since <= 0.0F || entity.getHurtTime() <= 0) {
            return 0.0F;
        }
        return Mth.sin(since * 10.0F) * since / 10.0F;
    }

    @Override
    public void submit(
            SkateboardRenderState state,
            PoseStack poseStack,
            SubmitNodeCollector submitNodeCollector,
            CameraRenderState camera
    ) {
        poseStack.pushPose();
        poseStack.translate(0.0F, 1.5F, 0.0F);
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - state.yaw));
        poseStack.mulPose(Axis.XP.rotationDegrees(state.wobble));
        poseStack.scale(-1.0F, -1.0F, 1.0F);
        submitNodeCollector.submitModel(
                this.model,
                state,
                poseStack,
                SKATEBOARD_TEXTURE,
                state.lightCoords,
                OverlayTexture.NO_OVERLAY,
                state.outlineColor,
                null
        );
        poseStack.popPose();
        super.submit(state, poseStack, submitNodeCollector, camera);
    }
}
