package cn.bxystudio.gunmupro67.mixin;

import cn.bxystudio.gunmupro67.GhostTexture;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

/**
 * 拦截所有纹理的 bind()，替换成透明占位纹理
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
