package cn.bxystudio.gunmupro67.mixin;

import net.minecraft.client.multiplayer.PlayerController;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * PlayerController 负责客户端侧的交互管理
 * 兜底阻止挖掘、放置、攻击
 */
@Mixin(PlayerController.class)
public abstract class MixinPlayerInteractionManager {

    @Inject(method = "startDestroyBlock", at = @At("HEAD"), cancellable = true)
    private void gunmu$blockStartDig(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(false);
    }

    @Inject(method = "continueDestroyBlock", at = @At("HEAD"), cancellable = true)
    private void gunmu$blockContinueDig(CallbackInfoReturnable<Boolean> cir) {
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

    @Inject(method = "doHitBlock", at = @At("HEAD"), cancellable = true)
    private void gunmu$blockHitBlock(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(false);
    }

    @Inject(method = "doHitEntity", at = @At("HEAD"), cancellable = true)
    private void gunmu$blockHitEntity(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(false);
    }

    @Inject(method = "useItem", at = @At("HEAD"), cancellable = true)
    private void gunmu$blockUseItem(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(false);
    }

    @Inject(method = "useItemOn", at = @At("HEAD"), cancellable = true)
    private void gunmu$blockUseItemOn(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(false);
    }
}
