package com.evandev.packdev_toolkit.client.export;

import com.evandev.packdev_toolkit.Constants;
import com.evandev.packdev_toolkit.client.ClientCompat;
import com.evandev.packdev_toolkit.client.compat.RecipeViewerSupport;
import com.evandev.packdev_toolkit.config.ModConfig;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

//? if >=26.1 {
/*import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
*///?}

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

public class ExportManager {

    public static void handleExportKeyPress(Minecraft mc, boolean shiftDown) {
        if (tryExportHoveredRecipe(mc)) {
            return;
        }

        ItemStack hovered = RecipeViewerSupport.getHoveredStack();
        if (!hovered.isEmpty()) {
            exportItem(mc, hovered, shiftDown);
            return;
        }

        if (ClientCompat.getScreen() == null && mc.level != null) {
            HitResult hit = mc.hitResult;
            if (hit != null && hit.getType() == HitResult.Type.BLOCK && hit instanceof BlockHitResult blockHit) {
                exportBlock(mc, blockHit.getBlockPos(), shiftDown);
                return;
            } else if (hit != null && hit.getType() == HitResult.Type.ENTITY && hit instanceof EntityHitResult entityHit) {
                exportEntity(mc, entityHit.getEntity());
                return;
            }
        }

        if (ClientCompat.getScreen() == null && mc.player != null) {
            ItemStack held = mc.player.getMainHandItem();
            if (!held.isEmpty()) {
                exportItem(mc, held, shiftDown);
            }
        }
    }

    private static boolean tryExportHoveredRecipe(Minecraft mc) {
        RecipeViewerSupport.HoveredRecipe result = RecipeViewerSupport.getHoveredRecipe();
        if (!result.hovered()) {
            return false;
        }

        if (result.recipeId() == null) {
            ClientCompat.sendChatMessage("Hovered recipe lacks a backing JSON.");
            return true;
        }

        exportRecipe(mc, result.recipeId());
        return true;
    }

    private static void exportBlock(Minecraft mc, BlockPos pos, boolean shiftDown) {
        BlockState state = mc.level.getBlockState(pos);
        Set<ResourceLocation> assetsToCopy = new HashSet<>();

        if (shiftDown) {
            ResourceLocation blockId = BuiltInRegistries.BLOCK.getKey(state.getBlock());
            assetsToCopy.add(ResourceLocation.fromNamespaceAndPath(blockId.getNamespace(), "blockstates/" + blockId.getPath() + ".json"));
            assetsToCopy.add(ResourceLocation.fromNamespaceAndPath(blockId.getNamespace(), "models/block/" + blockId.getPath() + ".json"));
        } else {
            assetsToCopy.addAll(TextureFinder.ofBlock(mc, state));

            BlockEntity blockEntity = mc.level.getBlockEntity(pos);
            if (blockEntity != null) {
                assetsToCopy.addAll(TextureFinder.ofBlockEntity(mc, blockEntity));
            }
        }

        ClientCompat.setScreen(new ExportSelectionScreen(assetsToCopy));
    }

    private static void exportEntity(Minecraft mc, Entity entity) {
        ClientCompat.setScreen(new ExportSelectionScreen(TextureFinder.ofEntity(mc, entity)));
    }

    private static void exportItem(Minecraft mc, ItemStack stack, boolean shiftDown) {
        Set<ResourceLocation> assetsToCopy = new HashSet<>();

        if (shiftDown) {
            //? if <26.1 {
            ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(stack.getItem());
            //?} else {
            /*ResourceLocation itemId = stack.getOrDefault(DataComponents.ITEM_MODEL, BuiltInRegistries.ITEM.getKey(stack.getItem()));
            assetsToCopy.add(ResourceLocation.fromNamespaceAndPath(itemId.getNamespace(), "items/" + itemId.getPath() + ".json"));
            *///?}
            assetsToCopy.add(ResourceLocation.fromNamespaceAndPath(itemId.getNamespace(), "models/item/" + itemId.getPath() + ".json"));
        } else {
            assetsToCopy.addAll(TextureFinder.ofItem(mc, stack));
        }

        ClientCompat.setScreen(new ExportSelectionScreen(assetsToCopy));
    }

    private static void exportRecipe(Minecraft mc, ResourceLocation recipeId) {
        try {
            RecipeHolder<?> serverRecipe;
            var ops = getRegistryOps(mc);

            if (mc.hasSingleplayerServer() && mc.getSingleplayerServer() != null) {
                //? if <26.1 {
                serverRecipe = mc.getSingleplayerServer().getRecipeManager().byKey(recipeId).orElse(null);
                //?} else {
                /*serverRecipe = mc.getSingleplayerServer().getRecipeManager().byKey(ResourceKey.create(Registries.RECIPE, recipeId)).orElse(null);
                *///?}
            } else {
                //? if <26.1 {
                ClientCompat.sendChatMessage("Warning: Exporting shaped recipes requires Singleplayer!");
                serverRecipe = mc.level.getRecipeManager().byKey(recipeId).orElse(null);
                //?} else {
                /*ClientCompat.sendChatMessage("Exporting recipes requires Singleplayer!");
                return;
                *///?}
            }

            if (serverRecipe == null) {
                ClientCompat.sendChatMessage("Hovered recipe lacks a backing JSON. ID: " + recipeId);
                return;
            }

            Codec<Recipe<?>> recipeCodec = BuiltInRegistries.RECIPE_SERIALIZER.byNameCodec()
                    .dispatch(Recipe::getSerializer, RecipeSerializer::codec);

            JsonElement json = recipeCodec.encodeStart(ops, serverRecipe.value()).getOrThrow();
            String jsonStr = new GsonBuilder().setPrettyPrinting().create().toJson(json);

            Path dataRoot = ExportPaths.dataRoot(mc.gameDirectory.toPath());
            Path recipeFile = dataRoot.resolve(recipeId.getNamespace()).resolve("recipe").resolve(recipeId.getPath() + ".json");

            Files.createDirectories(recipeFile.getParent());
            Files.writeString(recipeFile, jsonStr);

            ClientCompat.sendChatMessage("Exported recipe to: " + recipeFile);
            if (ModConfig.get().openFolderOnExport) {
                ClientCompat.openPath(recipeFile.getParent());
            }
        } catch (Exception e) {
            Constants.LOG.error("Failed to serialize or save recipe for export", e);
            ClientCompat.sendChatMessage("Export Failed: " + e.getMessage());
        }
    }

    private static RegistryOps<JsonElement> getRegistryOps(Minecraft mc) {
        if (mc.hasSingleplayerServer() && mc.getSingleplayerServer() != null) {
            return mc.getSingleplayerServer().registryAccess().createSerializationContext(JsonOps.INSTANCE);
        }
        return mc.level.registryAccess().createSerializationContext(JsonOps.INSTANCE);
    }
}
