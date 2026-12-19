package cn.bxystudio.gunmupro67.mixin;

import cn.bxystudio.gunmupro67.GhostTexture;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

/**
 * 温和版 Overwrite AbstractTexture.bind()
 * - 纹理对象还是 Minecraft 原来的，不破坏内部状态
 * - 只有 GL 层面偷偷 bind 我们的透明占位纹理
 * - Minecraft 内部逻辑正常，只是渲染结果全透明
 */
@Mixin(AbstractTexture.class)
public abstract class MixinAbstractTexture {

    @Overwrite
    public void bind() {
        DynamicTexture ghost = GhostTexture.getInstance();
        ghost.upload();
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, ghost.getId());
    }
}
