package com.evandev.packdev_toolkit.client.export;

import com.evandev.packdev_toolkit.Constants;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.HashSet;
import java.util.Set;

//? if <26.1 {
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.BakedModel;
import org.jetbrains.annotations.Nullable;
//?} else {
/*import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.item.ItemDisplayContext;

import java.util.ArrayList;
import java.util.List;
*///?}

public class TextureFinder {
    public static Set<ResourceLocation> ofBlock(Minecraft mc, BlockState state) {
        //? if <26.1 {
        return ofModel(mc.getBlockRenderer().getBlockModel(state), state);
        //?} else {
        /*TextureCatcher.start();
        catchBlockModel(mc, state);
        return normalizeAll(TextureCatcher.stop());
        *///?}
    }

    public static Set<ResourceLocation> ofBlockEntity(Minecraft mc, BlockEntity blockEntity) {
        //? if <26.1 {
        BlockEntityRenderer<BlockEntity> renderer = mc.getBlockEntityRenderDispatcher().getRenderer(blockEntity);
        //?} else {
        /*BlockEntityRenderer<BlockEntity, BlockEntityRenderState> renderer = mc.getBlockEntityRenderDispatcher().getRenderer(blockEntity);
        *///?}
        if (renderer == null) {
            return Set.of();
        }

        TextureCatcher.start();
        try {
            //? if <26.1 {
            MultiBufferSource.BufferSource bufferSource = mc.renderBuffers().bufferSource();
            renderer.render(blockEntity, mc.getTimer().getGameTimeDeltaTicks(), new PoseStack(), bufferSource, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
            bufferSource.endBatch();
            //?} else {
            /*BlockEntityRenderState renderState = renderer.createRenderState();
            renderer.extractRenderState(blockEntity, renderState, 0, mc.player.getEyePosition(), null);
            renderer.submit(renderState, new PoseStack(), TextureCatchingCollector.create(), new CameraRenderState());
            *///?}
        } catch (Exception e) {
            Constants.LOG.error("Failed to capture block entity renderer textures for {}", blockEntity.getType(), e);
        }
        return normalizeAll(TextureCatcher.stop());
    }

    //? if <26.1 {
    @SuppressWarnings("unchecked")
    public static Set<ResourceLocation> ofEntity(Minecraft mc, Entity entity) {
        EntityRenderer<Entity> renderer = (EntityRenderer<Entity>) mc.getEntityRenderDispatcher().getRenderer(entity);
        return Set.of(normalize(renderer.getTextureLocation(entity)));
    }

    public static Set<ResourceLocation> ofItem(Minecraft mc, ItemStack stack) {
        return ofModel(mc.getItemRenderer().getModel(stack, mc.level, mc.player, 0), null);
    }

    private static Set<ResourceLocation> ofModel(BakedModel model, @Nullable BlockState state) {
        Set<ResourceLocation> sprites = new HashSet<>();
        sprites.add(normalize(model.getParticleIcon().contents().name()));

        RandomSource random = RandomSource.create();
        for (Direction dir : Direction.values()) {
            for (BakedQuad quad : model.getQuads(state, dir, random)) {
                sprites.add(normalize(quad.getSprite().contents().name()));
            }
        }
        for (BakedQuad quad : model.getQuads(state, null, random)) {
            sprites.add(normalize(quad.getSprite().contents().name()));
        }
        return sprites;
    }
    //?} else {
    /*@SuppressWarnings("unchecked")
    public static Set<ResourceLocation> ofEntity(Minecraft mc, Entity entity) {
        EntityRenderer<Entity, EntityRenderState> renderer = (EntityRenderer<Entity, EntityRenderState>) mc.getEntityRenderDispatcher().getRenderer(entity);
        EntityRenderState renderState = renderer.createRenderState(entity, 0);
        if (renderer instanceof LivingEntityRenderer<?, ?, ?> livingRenderer) {
            return Set.of(normalize(((LivingEntityRenderer<?, LivingEntityRenderState, ?>) livingRenderer).getTextureLocation((LivingEntityRenderState) renderState)));
        }

        TextureCatcher.start();
        try {
            renderer.submit(renderState, new PoseStack(), TextureCatchingCollector.create(), new CameraRenderState());
        } catch (Exception e) {
            Constants.LOG.error("Failed to capture entity renderer textures for {}", entity.getType(), e);
        }
        return normalizeAll(TextureCatcher.stop());
    }

    public static Set<ResourceLocation> ofItem(Minecraft mc, ItemStack stack) {
        TextureCatcher.start();
        try {
            ItemStackRenderState renderState = new ItemStackRenderState();
            mc.getItemModelResolver().updateForTopItem(renderState, stack, ItemDisplayContext.GUI, mc.level, mc.player, 0);
            renderState.submit(new PoseStack(), TextureCatchingCollector.create(), LightCoordsUtil.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 0);
        } catch (Exception e) {
            Constants.LOG.error("Failed to capture item textures for {}", stack, e);
        }
        return normalizeAll(TextureCatcher.stop());
    }

    static void catchBlockModel(Minecraft mc, BlockState state) {
        BlockStateModel model = mc.getModelManager().getBlockStateModelSet().get(state);
        TextureCatcher.addSprite(spriteId(model.particleMaterial().sprite()));

        List<BlockStateModelPart> parts = new ArrayList<>();
        model.collectParts(RandomSource.create(), parts);
        parts.forEach(TextureFinder::catchModelPart);
    }

    static void catchModelPart(BlockStateModelPart part) {
        for (Direction dir : Direction.values()) {
            catchQuads(part.getQuads(dir));
        }
        catchQuads(part.getQuads(null));
    }

    static void catchQuads(List<BakedQuad> quads) {
        for (BakedQuad quad : quads) {
            TextureCatcher.addSprite(spriteId(quad.materialInfo().sprite()));
        }
    }

    static ResourceLocation spriteId(TextureAtlasSprite sprite) {
        return sprite.contents().name();
    }
    *///?}

    private static Set<ResourceLocation> normalizeAll(Set<ResourceLocation> locations) {
        Set<ResourceLocation> normalized = new HashSet<>();
        for (ResourceLocation location : locations) {
            normalized.add(normalize(location));
        }
        return normalized;
    }

    private static ResourceLocation normalize(ResourceLocation rawLoc) {
        if (rawLoc.getPath().endsWith(".png")) {
            return rawLoc;
        }
        return ResourceLocation.fromNamespaceAndPath(rawLoc.getNamespace(), "textures/" + rawLoc.getPath() + ".png");
    }
}
