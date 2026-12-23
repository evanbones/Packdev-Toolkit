package com.evandev.packdev_toolkit.client.export;

import com.evandev.packdev_toolkit.client.ClientCompat;
import com.evandev.packdev_toolkit.client.compat.RecipeViewerSupport;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public class TranslationCopyManager {

    public static void handleCopyKeyPress(Minecraft mc) {
        String descriptionId = resolveDescriptionId(mc);
        if (descriptionId == null) {
            return;
        }

        String clipboardData = "\"%s\": \"%s\"".formatted(descriptionId, I18n.get(descriptionId));
        mc.keyboardHandler.setClipboard(clipboardData);

        ClientCompat.sendActionBarMessage("Copied to clipboard: " + clipboardData);
    }

    private static String resolveDescriptionId(Minecraft mc) {
        ItemStack hovered = RecipeViewerSupport.getHoveredStack();
        if (!hovered.isEmpty()) {
            return hovered.getItem().getDescriptionId();
        }

        if (ClientCompat.getScreen() == null && mc.level != null) {
            HitResult hit = mc.hitResult;
            if (hit != null && hit.getType() == HitResult.Type.BLOCK && hit instanceof BlockHitResult blockHit) {
                return mc.level.getBlockState(blockHit.getBlockPos()).getBlock().getDescriptionId();
            } else if (hit != null && hit.getType() == HitResult.Type.ENTITY && hit instanceof EntityHitResult entityHit) {
                return entityHit.getEntity().getType().getDescriptionId();
            }
        }

        if (ClientCompat.getScreen() == null && mc.player != null) {
            ItemStack held = mc.player.getMainHandItem();
            if (!held.isEmpty()) {
                return held.getItem().getDescriptionId();
            }
        }

        return null;
    }
}
