package cn.bxystudio.gunmupro67.mixin;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 拦截 LocalPlayer 的交互行为：
 * - startDestroyBlock：开始挖方块
 * - stopDestroyBlock：停止挖方块（其实也拦）
 * - interactOn：右键方块
 * - interact：右键实体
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

    @Inject(method = "interactOn", at = @At("HEAD"), cancellable = true)
    private void gunmu$blockRightClickBlock(CallbackInfo ci) {
        ci.cancel();
    }

    @Inject(method = "interact", at = @At("HEAD"), cancellable = true)
    private void gunmu$blockRightClickEntity(CallbackInfo ci) {
        ci.cancel();
    }
}
