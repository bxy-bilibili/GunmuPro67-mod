package cn.bxystudio.gunmupro67.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 进世界后禁止打开任何 GUI，只保留 Esc 暂停菜单（方便退出）和死亡/断线界面
 */
@Mixin(Minecraft.class)
public abstract class MixinMinecraft {

    @Inject(method = "setScreen", at = @At("HEAD"), cancellable = true)
    private void gunmu$blockOpenScreen(Screen screen, CallbackInfo ci) {
        Minecraft self = (Minecraft) (Object) this;
        if (self.player == null) return;
        if (screen == null) return;
        if (screen instanceof PauseScreen || screen instanceof DeathScreen || screen instanceof DisconnectedScreen) return;
        ci.cancel();
    }
}
