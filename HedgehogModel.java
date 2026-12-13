package com.hedgehogkiller.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;

public class HedgehogModel extends EntityModel<LivingEntityRenderState> {
    private final ModelPart head;
    private final ModelPart legFR;
    private final ModelPart legFL;
    private final ModelPart legBR;
    private final ModelPart legBL;

    public HedgehogModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.legFR = root.getChild("leg_fr");
        this.legFL = root.getChild("leg_fl");
        this.legBR = root.getChild("leg_br");
        this.legBL = root.getChild("leg_bl");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // тело + слой колючек сверху
        root.addOrReplaceChild("body",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-6f, -5f, -8f, 12f, 10f, 16f)
                        .texOffs(0, 26).addBox(-7f, -10f, -8f, 14f, 6f, 14f),
                PartPose.offset(0f, 16f, 0f));

        // голова, нос, ушки
        PartDefinition headPart = root.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(0, 46).addBox(-4f, -4f, -8f, 8f, 8f, 8f)
                        .texOffs(32, 46).addBox(-2f, 0f, -11f, 4f, 3f, 3f)
                        .texOffs(46, 46).addBox(-5f, -6f, -4f, 2f, 2f, 1f)
                        .texOffs(46, 46).addBox(3f, -6f, -4f, 2f, 2f, 1f),
                PartPose.offset(0f, 15f, -5f));

        // лапы
        CubeListBuilder leg = CubeListBuilder.create().texOffs(32, 53).addBox(-1.5f, 0f, -1.5f, 3f, 5f, 3f);
        root.addOrReplaceChild("leg_fr", leg, PartPose.offset(-4f, 19f, -5f));
        root.addOrReplaceChild("leg_fl", leg, PartPose.offset(4f, 19f, -5f));
        root.addOrReplaceChild("leg_br", leg, PartPose.offset(-4f, 19f, 5f));
        root.addOrReplaceChild("leg_bl", leg, PartPose.offset(4f, 19f, 5f));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        super.setupAnim(state);
        this.head.yRot = state.yRot * Mth.DEG_TO_RAD;
        this.head.xRot = state.xRot * Mth.DEG_TO_RAD;

        float pos = state.walkAnimationPos;
        float speed = state.walkAnimationSpeed;
        this.legFR.xRot = Mth.cos(pos * 0.6662f) * 1.4f * speed;
        this.legBL.xRot = Mth.cos(pos * 0.6662f) * 1.4f * speed;
        this.legFL.xRot = Mth.cos(pos * 0.6662f + Mth.PI) * 1.4f * speed;
        this.legBR.xRot = Mth.cos(pos * 0.6662f + Mth.PI) * 1.4f * speed;
    }
}
