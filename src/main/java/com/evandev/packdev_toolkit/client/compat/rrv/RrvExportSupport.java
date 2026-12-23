package com.evandev.packdev_toolkit.client.compat.rrv;

//? if >=26.1 {
/*import cc.cassian.rrv.api.recipe.ReliableClientRecipe;
import cc.cassian.rrv.client.util.RRVExtendedContainerScreen;
import cc.cassian.rrv.common.overlay.AbstractRrvOverlay;
import cc.cassian.rrv.common.overlay.ItemSlot;
import cc.cassian.rrv.common.overlay.itemlist.panel.SidePanelOverlay;
import cc.cassian.rrv.common.overlay.itemlist.view.ItemViewOverlay;
import cc.cassian.rrv.common.recipe.inventory.RecipeViewScreen;
import com.evandev.packdev_toolkit.client.ClientCompat;
import com.evandev.packdev_toolkit.client.compat.RecipeViewerSupport.HoveredRecipe;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class RrvExportSupport {
    private static final String ITEM_TAG_KEY = "rrv_itemTag";
    private static final String BLOCK_TAG_KEY = "rrv_blockTag";

    public static ItemStack getHoveredStack() {
        Screen screen = ClientCompat.getScreen();
        if (!(screen instanceof RRVExtendedContainerScreen containerScreen)) {
            return ItemStack.EMPTY;
        }

        ItemStack inScreen = containerScreen.rrv$hoveredStack();
        if (inScreen != null && !inScreen.isEmpty()) {
            return inScreen;
        }
        for (AbstractRrvOverlay overlay : List.of(ItemViewOverlay.INSTANCE, SidePanelOverlay.INSTANCE)) {
            if (!overlay.isEnabled()) continue;
            for (ItemSlot slot : overlay.itemSlots()) {
                if (slot.isHovered() && !slot.getStack().isEmpty()) {
                    return slot.getStack();
                }
            }
        }
        return ItemStack.EMPTY;
    }

    public static @Nullable TagKey<?> getHoveredTag() {
        CompoundTag data = getHoveredStack().getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        ResourceLocation itemTag = ResourceLocation.tryParse(data.getStringOr(ITEM_TAG_KEY, ""));
        if (data.contains(ITEM_TAG_KEY) && itemTag != null) {
            return TagKey.create(Registries.ITEM, itemTag);
        }
        ResourceLocation blockTag = ResourceLocation.tryParse(data.getStringOr(BLOCK_TAG_KEY, ""));
        if (data.contains(BLOCK_TAG_KEY) && blockTag != null) {
            return TagKey.create(Registries.BLOCK, blockTag);
        }
        return null;
    }

    public static HoveredRecipe getHoveredRecipe() {
        if (!(ClientCompat.getScreen() instanceof RecipeViewScreen screen)) {
            return HoveredRecipe.NONE;
        }

        Minecraft mc = Minecraft.getInstance();
        double mouseX = mc.mouseHandler.getScaledXPos(mc.getWindow());
        double mouseY = mc.mouseHandler.getScaledYPos(mc.getWindow());

        var menu = screen.getMenu();
        int left = screen.getLeftPos() + menu.guiOffsetLeft();
        List<ReliableClientRecipe> recipes = menu.getCurrentDisplay();
        for (int i = 0; i < recipes.size(); i++) {
            ReliableClientRecipe recipe = recipes.get(i);
            int top = screen.getTopPos() + menu.guiOffsetTop(i);
            if (mouseX >= left && mouseX < left + recipe.getType().getDisplayWidth()
                    && mouseY >= top && mouseY < top + recipe.getType().getDisplayHeight()) {
                ResourceLocation id = recipe.getId();
                return new HoveredRecipe(true, id != null && id.getPath().startsWith("/") ? null : id);
            }
        }
        return HoveredRecipe.NONE;
    }
}
*///?}
