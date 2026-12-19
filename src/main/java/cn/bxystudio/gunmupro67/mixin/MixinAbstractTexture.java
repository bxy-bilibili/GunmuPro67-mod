package cn.bxystudio.gunmupro67.mixin;

import cn.bxystudio.gunmupro67.GhostTexture;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.lang.reflect.Field;

/**
 * bind() 期间临时把纹理的 GL ID 换成幽灵纹理，结束后还原
 * 这样 releaseId()/close() 不会误删幽灵纹理 :)
 */
@Mixin(AbstractTexture.class)
public abstract class MixinAbstractTexture {

    @Unique
    private static final String[] gunmu$FIELD_NAMES = {
            "id", "textureId", "glId", "texture",
            "field_117950", "field_28775", "f_117950_", "f_28775_"
    };

    @Unique
    private int gunmu$savedId;

    @Unique
    private boolean gunmu$swapped;

    @Inject(method = "bind", at = @At("HEAD"))
    private void gunmu$hijackBind(CallbackInfo ci) {
        try {
            DynamicTexture ghost = GhostTexture.getInstance();
            ghost.upload();

            Field field = gunmu$findField(this);
            if (field == null) return;

            int ghostId = field.getInt(ghost);
            if (ghostId == 0) return;

            gunmu$savedId = field.getInt(this);
            gunmu$swapped = true;
            field.setInt(this, ghostId);
        } catch (Throwable ignored) {}
    }

    @Inject(method = "bind", at = @At("RETURN"))
    private void gunmu$restoreBind(CallbackInfo ci) {
        if (!gunmu$swapped) return;
        gunmu$swapped = false;
        try {
            Field field = gunmu$findField(this);
            if (field != null) field.setInt(this, gunmu$savedId);
        } catch (Throwable ignored) {}
    }

    @Unique
    private static Field gunmu$findField(Object obj) {
        for (Class<?> c = obj.getClass(); c != null && c != Object.class; c = c.getSuperclass()) {
            for (String name : gunmu$FIELD_NAMES) {
                try {
                    Field f = c.getDeclaredField(name);
                    f.setAccessible(true);
                    return f;
                } catch (ReflectiveOperationException ignored) {}
            }
        }
        return null;
    }
}
