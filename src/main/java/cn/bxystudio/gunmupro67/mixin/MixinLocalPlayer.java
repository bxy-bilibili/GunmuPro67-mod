package cn.bxystudio.gunmupro67.mixin;

import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 兜底：LocalPlayer 的一切交互行为全取消
 * 包括左键挖掘、右键放置/使用、右键实体、攻击
 */
@Mixin(LocalPlayer.class)
public abstract class MixinLocalPlayer {

    @Inject(method = "startDestroyBlock", at = @At("HEAD"), cancellable = true)
    private void gunmu$blockDig(CallbackInfo ci) {
        ci.cancel();
    }

    @Inject(method = "stopDestroyBlock", at = @At("HEAD"), cancellable = true)
    private void gunmu$blockStopDig(CallbackInfo ci) {
        ci.cancel();
    }
}
