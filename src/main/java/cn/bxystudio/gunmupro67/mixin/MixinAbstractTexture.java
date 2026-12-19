package cn.bxystudio.gunmupro67.mixin;

import cn.bxystudio.gunmupro67.GhostTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 1.21.10 渲染管线用 GpuTextureView 采样（RenderPass.bindSampler），没有 bind() 了
 * 把 getTextureView() 统一换成 1x1 透明纹理的 view
 */
@Mixin(AbstractTexture.class)
public abstract class MixinAbstractTexture {

    @Inject(method = "getTextureView", at = @At("HEAD"), cancellable = true)
    private void gunmu$hijackTextureView(CallbackInfoReturnable<GpuTextureView> cir) {
        try {
            DynamicTexture ghost = GhostTexture.getInstance();
            if ((Object) this == ghost) return;
            cir.setReturnValue(ghost.getTextureView());
        } catch (Throwable ignored) {}
    }
}
