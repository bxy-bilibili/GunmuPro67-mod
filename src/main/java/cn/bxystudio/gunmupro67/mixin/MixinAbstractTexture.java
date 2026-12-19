package cn.bxystudio.gunmupro67.mixin;

import cn.bxystudio.gunmupro67.GhostTexture;
import net.minecraft.client.render.texture.AbstractTexture;
import net.minecraft.client.render.texture.DynamicTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.lang.reflect.Field;

/**
 * Inject 到 bind() HEAD —— 反射把 GL 纹理 ID 换成 GhostTexture 的
 * Yarn mappings: AbstractTexture 有 getGlTextureId() 方法
 */
@Mixin(AbstractTexture.class)
public abstract class MixinAbstractTexture {

    @Inject(method = "bind", at = @At("HEAD"))
    private void gunmu$hijackBind(CallbackInfo ci) {
        try {
            DynamicTexture ghost = GhostTexture.getInstance();
            ghost.upload();
            int ghostId = gunmu$getGlId(ghost);
            gunmu$setGlId(this, ghostId);
        } catch (Throwable ignored) {}
    }

    @Unique
    private static int gunmu$getGlId(AbstractTexture tex) throws Exception {
        // Yarn: 字段名 textureId 或方法 getGlTextureId()
        try {
            Field f = AbstractTexture.class.getDeclaredField("textureId");
            f.setAccessible(true);
            return f.getInt(tex);
        } catch (NoSuchFieldException ignored) {}
        // 反射调方法
        return (int) AbstractTexture.class.getDeclaredMethod("getGlTextureId").invoke(tex);
    }

    @Unique
    private static void gunmu$setGlId(Object self, int value) throws Exception {
        try {
            Field f = AbstractTexture.class.getDeclaredField("textureId");
            f.setAccessible(true);
            f.setInt(self, value);
        } catch (NoSuchFieldException e) {
            // 官方 mappings 字段名可能不同，尝试其他名字
            for (String name : new String[]{"glId", "id", "texture", "f_117950_"}) {
                try {
                    Field f = AbstractTexture.class.getDeclaredField(name);
                    f.setAccessible(true);
                    f.setInt(self, value);
                    return;
                } catch (NoSuchFieldException ignored) {}
            }
            throw e;
        }
    }
}
