package com.evandev.packdev_toolkit.client.compat;

import com.evandev.packdev_toolkit.platform.Services;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

//? if <26.1 {
import com.evandev.packdev_toolkit.client.compat.emi.EmiExportSupport;
//?} else {
/*import com.evandev.packdev_toolkit.client.compat.rrv.RrvExportSupport;
*///?}

public class RecipeViewerSupport {
    //? if <26.1 {
    private static final boolean LOADED = Services.PLATFORM.isModLoaded("emi");
    //?} else {
    /*private static final boolean LOADED = Services.PLATFORM.isModLoaded("rrv");
    *///?}

    public static ItemStack getHoveredStack() {
        if (!LOADED) return ItemStack.EMPTY;
        //? if <26.1 {
        return EmiExportSupport.getHoveredStack();
        //?} else {
        /*return RrvExportSupport.getHoveredStack();
        *///?}
    }

    public static @Nullable TagKey<?> getHoveredTag() {
        if (!LOADED) return null;
        //? if <26.1 {
        return EmiExportSupport.getHoveredTag();
        //?} else {
        /*return RrvExportSupport.getHoveredTag();
        *///?}
    }

    public static HoveredRecipe getHoveredRecipe() {
        if (!LOADED) return HoveredRecipe.NONE;
        //? if <26.1 {
        return EmiExportSupport.getHoveredRecipe();
        //?} else {
        /*return RrvExportSupport.getHoveredRecipe();
        *///?}
    }

    public record HoveredRecipe(boolean hovered, @Nullable ResourceLocation recipeId) {
        public static final HoveredRecipe NONE = new HoveredRecipe(false, null);
    }
}
