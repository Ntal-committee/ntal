package net.ntal.ntal.client.entities.model;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.Identifier;
import net.ntal.ntal.NtalMod;
import net.ntal.ntal.client.renderer.SkateboardRenderState;

public class SkateboardModel extends EntityModel<SkateboardRenderState> {

    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(NtalMod.MODID, "skateboard"), "main");

    // ========== 机翼参数（从原代码移植） ==========
    private static final int WING_LENGTH = 54;
    private static final int[] RW_START = {
            4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            4, 4, 4, 4, 4, 4, 4, 4,
            3, 2, 1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9
    };
    private static final int[] RW_WIDTH = {
            3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 14, 14, 14, 14, 14,
            18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18,
            14, 14, 14, 14, 14, 14, 14, 14,
            15, 16, 17, 18, 17, 16, 14, 12, 10, 8, 6, 4, 2
    };
    private static final int[] LW_START = {
            11, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7
    };
    private static final int[] LW_WIDTH = {
            3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 14, 14, 14, 14, 14,
            18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18,
            14, 14, 14, 14, 14, 14, 14, 14,
            15, 16, 17, 18, 17, 16, 14, 12, 10, 8, 6, 4, 2
    };

    // ========== 模型部件 ==========
    private final ModelPart jidan;  // 保留原名称

    public SkateboardModel(ModelPart root) {
        super(root);
        this.jidan = root.getChild("jidan");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // 1. 主体（机身）
        CubeListBuilder bodyBuilder = CubeListBuilder.create()
                .texOffs(400, 43)
                .addBox(-8.0F, -7.0F, -8.0F, 16.0F, 5.0F, 16.0F)
                .texOffs(400, 0)
                .addBox(-8.0F, -7.0F, -24.0F, 16.0F, 5.0F, 16.0F);

        // 2. 机翼循环生成
        for (int i = 0; i < WING_LENGTH; i++) {
            // 右翼 (Right Wing)
            int rwStart = RW_START[i];
            int rwWidth = RW_WIDTH[i];
            bodyBuilder.texOffs(200, i * 2)
                    .addBox(8.0F + rwStart, -4.0F, -37.0F + i, rwWidth, 1.0F, 1.0F);

            // 左翼 (Left Wing)
            int lwStart = LW_START[i];
            int lwWidth = LW_WIDTH[i];
            bodyBuilder.texOffs(300, i * 2)
                    .addBox(-26.0F + lwStart, -4.0F, -37.0F + i, lwWidth, 1.0F, 1.0F);
        }

        // 3. 将构建好的部件添加到根节点（位置：y=24，表示在实体腰部高度）
        root.addOrReplaceChild("jidan", bodyBuilder, PartPose.offset(0.0F, 24.0F, 0.0F));

        return LayerDefinition.create(mesh, 512, 128);
    }

    @Override
    public void setupAnim(SkateboardRenderState state) {
        // 动画逻辑留空，后续根据需要添加
    }
}