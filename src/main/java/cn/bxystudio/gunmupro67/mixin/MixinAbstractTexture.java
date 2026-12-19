package cn.bxystudio.gunmupro67.mixin;

import cn.bxystudio.gunmupro67.GhostTexture;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.lang.reflect.Field;

/**
 * Inject 到 bind() HEAD，用反射把当前纹理的 GL ID 改成 GhostTexture 的
 * 完全反射，不依赖任何 mappings 的具体字段名
 */
@Mixin(AbstractTexture.class)
public abstract class MixinAbstractTexture {

    @Inject(method = "bind", at = @At("HEAD"))
    private void gunmu$hijackBind(CallbackInfo ci) {
        try {
            DynamicTexture ghost = GhostTexture.getInstance();
            ghost.upload();

            int ghostId = gunmu$readGlField(ghost);
            if (ghostId == 0) return;

            gunmu$writeGlField(this, ghostId);
        } catch (Throwable ignored) {}
    }

    /**
     * 遍历所有可能的 GL ID 字段名，兼容所有 mappings
     */
    private static int gunmu$readGlField(Object obj) {
        for (String name : new String[]{
                "textureId", "glId", "id", "texture",
                "field_117950", "field_28775", "f_117950_", "f_28775_"
        }) {
            try {
                Field f = obj.getClass().getDeclaredField(name);
                f.setAccessible(true);
                int val = f.getInt(obj);
                if (val != 0) return val;
            } catch (NoSuchFieldException ignored) {}
        }
        return 0;
    }

    private static void gunmu$writeGlField(Object self, int value) {
        for (String name : new String[]{
                "textureId", "glId", "id", "texture",
                "field_117950", "field_28775", "f_117950_", "f_28775_"
        }) {
            try {
                Field f = self.getClass().getDeclaredField(name);
                f.setAccessible(true);
                f.setInt(self, value);
                return;
            } catch (NoSuchFieldException ignored) {}
        }
    }
}
