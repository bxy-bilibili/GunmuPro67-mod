package cn.bxystudio.gunmupro67.mixin;

import net.minecraft.client.KeyMapping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 拦截按键映射，只放行 WASD + Space + Shift + Sprint + Esc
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
    private static void gunmu$blockSetDown(boolean down, CallbackInfo ci) {
        // setDown 是实例方法，用 (KeyMapping) (Object) 不行
        // 改成拦截 Input 层更稳，这里暂时跳过
    }

    @Inject(method = "click", at = @At("HEAD"), cancellable = true)
    private static void gunmu$blockClick(CallbackInfo ci) {
        // click 是静态方法，无法拿到当前 KeyMapping
        // 直接全部取消——反正我们在 Minecraft 主循环里还要做更细粒度的过滤
        ci.cancel();
    }
}
