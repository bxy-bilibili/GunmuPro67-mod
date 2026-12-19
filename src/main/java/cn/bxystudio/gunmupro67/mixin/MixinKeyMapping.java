package cn.bxystudio.gunmupro67.mixin;

import net.minecraft.client.KeyMapping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 拦截所有按键映射，只放行 WASD + Space + Shift + Sprint + Esc
 * 其他一切按键（背包/聊天/挖掘/攻击/交互等）一律过滤掉
 */
@Mixin(KeyMapping.class)
public abstract class MixinKeyMapping {

    private static boolean shouldAllow(KeyMapping key) {
        String id = key.getName();
        if (id == null) return false;
        return id.equals("key.forward")
                || id.equals("key.back")
                || id.equals("key.left")
                || id.equals("key.right")
                || id.equals("key.jump")
                || id.equals("key.sneak")
                || id.equals("key.sprint")
                || id.equals("key.menu");
    }

    @Inject(method = "setDown", at = @At("HEAD"), cancellable = true)
    private void gunmu$blockSetDown(boolean down, CallbackInfo ci) {
        if (down && !shouldAllow((KeyMapping) (Object) this)) {
            ci.cancel();
        }
    }

    @Inject(method = "click", at = @At("HEAD"), cancellable = true)
    private void gunmu$blockClick(CallbackInfo ci) {
        if (!shouldAllow((KeyMapping) (Object) this)) {
            ci.cancel();
        }
    }
}
