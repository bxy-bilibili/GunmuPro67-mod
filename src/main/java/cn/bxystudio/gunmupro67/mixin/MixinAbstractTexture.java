package cn.bxystudio.gunmupro67.mixin;

import cn.bxystudio.gunmupro67.GhostTexture;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

/**
 * 拦截所有纹理的 bind()，替换成透明占位纹理
 * 这是让贴图"消失"的核心手段 >:(
 */
@Mixin(AbstractTexture.class)
public abstract class MixinAbstractTexture {

    /**
     * 直接 @Overwrite bind() —— 这样所有纹理 bind 时都用透明纹理
     */
    @Overwrite
    public void bind() {
        // 确保 GhostTexture 已初始化
        DynamicTexture ghost = GhostTexture.getInstance();
        // 先 upload 再 bind
        ghost.upload();
        // 用 GL bind 它的 id
        org.lwjgl.opengl.GL11.glBindTexture(
                org.lwjgl.opengl.GL11.GL_TEXTURE_2D,
                ghost.getId()
        );
    }
}
