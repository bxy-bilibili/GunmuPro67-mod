package cn.bxystudio.gunmupro67.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 拦截 Minecraft 主类的 GUI 打开和攻击等行为
 * 阻止一切非 Esc 菜单的 Screen 打开
 */
@Mixin(Minecraft.class)
public abstract class MixinMinecraft {

    /**
     * 阻止打开 GUI（背包、聊天、暂停菜单除外）
     * 我们放行 Esc 菜单因为 Esc 也用于关闭 GUI + 暂停
     * 但实际上游戏内按下 E / T / Esc ... 都被 KeyMapping 拦了
     * 这里兜底：如果有人用代码强行打开 Screen 也拦掉
     */
    @Inject(method = "setScreen", at = @At("HEAD"), cancellable = true)
    private void gunmu$blockOpenScreen(Screen screen, CallbackInfo ci) {
        // 永远阻止打开任何 Screen，让玩家真的只能走路看世界
        ci.cancel();
    }
}
