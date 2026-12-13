package com.hedgehogkiller.client;

import com.hedgehogkiller.HedgehogKiller;
import com.hedgehogkiller.ModContent;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class HedgehogRenderer extends MobRenderer<HedgehogKiller, LivingEntityRenderState, HedgehogModel> {
    private static final Identifier TEXTURE = ModContent.id("textures/entity/hedgehog_killer.png");

    public HedgehogRenderer(EntityRendererProvider.Context context) {
        super(context, new HedgehogModel(context.bakeLayer(HedgehogKillerClient.LAYER)), 0.7f);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return TEXTURE;
    }
}
