package cn.bxystudio.gunmupro67.mixin;

import cn.bxystudio.gunmupro67.GhostTexture;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

import static org.lwjgl.opengl.GL11.GL_TEXTURE_2D;
import static org.lwjgl.opengl.GL11.glBindTexture;

/**
 * 拦截所有纹理的 bind()，替换成透明占位纹理
 * 这是让贴图"消失"的核心手段 >:(
 */
@Mixin(AbstractTexture.class)
public abstract class MixinAbstractTexture {

    /**
     * 全部重定向到我们的透明纹理
     */
    @Overwrite
    public void bind() {
        DynamicTexture ghost = GhostTexture.getInstance();
        ghost.upload();
        glBindTexture(GL_TEXTURE_2D, ghost.getId());
    }
}
