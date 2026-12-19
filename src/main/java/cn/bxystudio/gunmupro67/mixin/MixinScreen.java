package cn.bxystudio.gunmupro67.mixin;

import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 兜底：拦截所有 Screen 子类的初始化和事件
 * 实际上 MixinMinecraft.setScreen 已经拦了，但这里以防万一
 */
@Mixin(Screen.class)
public abstract class MixinScreen {

    /**
     * 阻止 Screen 的按键处理
     * 这样即使 Screen 被某种方式打开了，按键也全失效
     */
    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void gunmu$blockScreenKeys(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(true);
    }

    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void gunmu$blockScreenMouse(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(true);
    }
}
