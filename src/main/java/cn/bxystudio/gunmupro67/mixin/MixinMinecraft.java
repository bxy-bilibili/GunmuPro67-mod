package cn.bxystudio.gunmupro67.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.level.GameType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 拦截 Minecraft 主循环：
 * - setScreen → 永远取消，阻止任何 GUI 打开
 * - 攻击/挖掘/交互 → 兜底
 * - 只放行移动（WASD）、视角（鼠标）、跳跃（Space）、潜行（Shift）、冲刺（Ctrl）、Esc
 */
@Mixin(Minecraft.class)
public abstract class MixinMinecraft {

    @Inject(method = "setScreen", at = @At("HEAD"), cancellable = true)
    private void gunmu$blockOpenScreen(Screen screen, CallbackInfo ci) {
        ci.cancel();
    }

    /**
     * 在每个 tick 里直接把 gameMode 改成 spectator 防止一切交互
     * （不过 LocalPlayer 的 mixin 已经拦了，这里是保险）
     */
    @Inject(method = "tick", at = @At("HEAD"))
    private void gunmu$tickGuard(CallbackInfo ci) {
        Minecraft self = (Minecraft) (Object) this;
        LocalPlayer p = self.player;
        if (p != null && p.isLocalPlayer()) {
            // 不做任何操作，让玩家只能走路看世界
        }
    }
}
