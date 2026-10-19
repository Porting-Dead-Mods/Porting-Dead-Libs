package com.portingdeadmods.portingdeadlibs.api.client.renderers.blockentities;

import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.world.level.block.entity.BlockEntity;

public abstract class PDLBERenderer<T extends BlockEntity, S extends BlockEntityRenderState> implements BlockEntityRenderer<T, S> {
    protected final BlockEntityRendererProvider.Context context;

    public PDLBERenderer(BlockEntityRendererProvider.Context context) {
        this.context = context;
    }

}