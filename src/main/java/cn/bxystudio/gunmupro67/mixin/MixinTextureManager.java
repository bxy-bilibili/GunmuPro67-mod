package cn.bxystudio.gunmupro67.mixin;

import cn.bxystudio.gunmupro67.GhostTexture;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 重定向 TextureManager.getTexture() → 返回透明 GhostTexture
 * 一招覆盖所有纹理：方块/物品/UI/粒子……全透明
 */
@Mixin(TextureManager.class)
public abstract class MixinTextureManager {

    private static final ThreadLocal<Boolean> gunmu$inside = ThreadLocal.withInitial(() -> false);

    @Inject(method = "getTexture", at = @At("HEAD"), cancellable = true)
    private void gunmu$redirectGetTexture(ResourceLocation id, CallbackInfoReturnable<AbstractTexture> cir) {
        // 防递归
        if (gunmu$inside.get()) return;
        gunmu$inside.set(true);
        try {
            DynamicTexture ghost = GhostTexture.getInstance();
            cir.setReturnValue(ghost);
        } finally {
            gunmu$inside.set(false);
        }
    }
}
