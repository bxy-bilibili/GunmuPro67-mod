package cn.bxystudio.gunmupro67.mixin;

import net.minecraft.client.multiplayer.PlayerInteractionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 客户端侧交互管理：兜底阻止一切交互
 */
@Mixin(PlayerInteractionManager.class)
public abstract class MixinPlayerInteractionManager {

    @Inject(method = "startDestroyBlock", at = @At("HEAD"), cancellable = true)
    private void gunmu$blockStartDig(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(false);
    }

    @Inject(method = "stopDestroyBlock", at = @At("HEAD"), cancellable = true)
    private void gunmu$blockStopDig(CallbackInfo ci) {
        ci.cancel();
    }

    @Inject(method = "placeBlock", at = @At("HEAD"), cancellable = true)
    private void gunmu$blockPlace(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(false);
    }

    @Inject(method = "useItem", at = @At("HEAD"), cancellable = true)
    private void gunmu$blockUseItem(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(false);
    }
}
