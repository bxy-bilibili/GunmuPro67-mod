package cn.bxystudio.gunmupro67.mixin;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 只放行移动按键（WASD / 空格 / Shift / Ctrl）
 */
@Mixin(KeyMapping.class)
public abstract class MixinKeyMapping {

    private static boolean gunmu$allowedName(String name) {
        return "key.forward".equals(name)
                || "key.back".equals(name)
                || "key.left".equals(name)
                || "key.right".equals(name)
                || "key.jump".equals(name)
                || "key.sneak".equals(name)
                || "key.sprint".equals(name);
    }

    private static boolean gunmu$allowedKey(InputConstants.Key key) {
        if (key == null) return false;
        String n = key.getName();
        return "key.keyboard.w".equals(n)
                || "key.keyboard.a".equals(n)
                || "key.keyboard.s".equals(n)
                || "key.keyboard.d".equals(n)
                || "key.keyboard.space".equals(n)
                || "key.keyboard.left.shift".equals(n)
                || "key.keyboard.right.shift".equals(n)
                || "key.keyboard.left.control".equals(n)
                || "key.keyboard.right.control".equals(n);
    }

    @Inject(method = "setDown", at = @At("HEAD"), cancellable = true)
    private void gunmu$blockSetDown(boolean down, CallbackInfo ci) {
        if (down && !gunmu$allowedName(((KeyMapping) (Object) this).getName())) {
            ci.cancel();
        }
    }

    @Inject(method = "click", at = @At("HEAD"), cancellable = true)
    private static void gunmu$blockClick(InputConstants.Key key, CallbackInfo ci) {
        if (!gunmu$allowedKey(key)) {
            ci.cancel();
        }
    }
}
