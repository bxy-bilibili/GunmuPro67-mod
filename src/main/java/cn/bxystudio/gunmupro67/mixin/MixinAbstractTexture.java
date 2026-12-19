package cn.bxystudio.gunmupro67.mixin;

import cn.bxystudio.gunmupro67.GhostTexture;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

/**
 * 只 Overwrite getId() —— 让所有纹理的 GL ID 都变成 GhostTexture 的
 * 原 bind() 方法逻辑不变，但它调 getId() 时拿到的是透明纹理的 GL ID
 * 零 GL11 依赖，零副作用
 */
@Mixin(AbstractTexture.class)
public abstract class MixinAbstractTexture {

    @Overwrite
    public int getId() {
        DynamicTexture ghost = GhostTexture.getInstance();
        ghost.upload();
        return ghost.getId();
    }
}
