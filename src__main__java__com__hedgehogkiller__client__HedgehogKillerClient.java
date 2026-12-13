package com.hedgehogkiller.client;

import com.hedgehogkiller.ModContent;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;

public class HedgehogKillerClient implements ClientModInitializer {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ModContent.id("hedgehog_killer"), "main");

    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(LAYER, HedgehogModel::createBodyLayer);
        EntityRendererRegistry.register(ModContent.HEDGEHOG, HedgehogRenderer::new);
    }
}
