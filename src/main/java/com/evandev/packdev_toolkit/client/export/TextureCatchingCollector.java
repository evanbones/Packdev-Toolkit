package com.evandev.packdev_toolkit.client.export;

//? if >=26.1 {
/*import com.evandev.packdev_toolkit.mixin.client.RenderSetupAccessor;
import com.evandev.packdev_toolkit.mixin.client.RenderTypeAccessor;
import com.evandev.packdev_toolkit.mixin.client.TextureBindingAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.MovingBlockRenderState;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.resources.ResourceLocation;

//? if >=26.3 {
/^import net.minecraft.client.resources.model.geometry.ItemQuads;
^///?}

import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;

public class TextureCatchingCollector {
    public static SubmitNodeCollector create() {
        return (SubmitNodeCollector) Proxy.newProxyInstance(
                TextureCatchingCollector.class.getClassLoader(),
                new Class<?>[]{SubmitNodeCollector.class},
                TextureCatchingCollector::handle
        );
    }

    private static Object handle(Object proxy, Method method, Object[] args) {
        if (method.getDeclaringClass() == Object.class) {
            return switch (method.getName()) {
                case "equals" -> proxy == args[0];
                case "hashCode" -> System.identityHashCode(proxy);
                default -> "TextureCatchingCollector";
            };
        }

        if (args != null) {
            for (Object arg : args) {
                catchTextures(arg);
            }
        }

        if (method.getReturnType().isInstance(proxy)) return proxy;
        return method.getReturnType() == boolean.class ? Boolean.FALSE : null;
    }

    private static void catchTextures(Object arg) {
        switch (arg) {
            case RenderType renderType -> {
                var setup = (RenderSetupAccessor) (Object) ((RenderTypeAccessor) renderType).packdev_toolkit$getState();
                for (Object binding : setup.packdev_toolkit$getTextures().values()) {
                    TextureCatcher.addTexture(((TextureBindingAccessor) binding).packdev_toolkit$getLocation());
                }
            }
            case ResourceLocation texture -> TextureCatcher.addTexture(texture);
            case SpriteId spriteId -> TextureCatcher.addSprite(spriteId.texture());
            case TextureAtlasSprite sprite -> TextureCatcher.addSprite(TextureFinder.spriteId(sprite));
            case MovingBlockRenderState movingBlock -> TextureFinder.catchBlockModel(Minecraft.getInstance(), movingBlock.blockState);
            //? if >=26.3 {
            /^case ItemQuads quads -> TextureFinder.catchQuads(quads.all());
            ^///?}
            case List<?> list -> {
                for (Object element : list) {
                    if (element instanceof BakedQuad quad) {
                        TextureFinder.catchQuads(List.of(quad));
                    } else if (element instanceof BlockStateModelPart part) {
                        TextureFinder.catchModelPart(part);
                    }
                }
            }
            case null, default -> {
            }
        }
    }
}
*///?}
