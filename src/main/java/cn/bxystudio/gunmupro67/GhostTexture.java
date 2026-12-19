package cn.bxystudio.gunmupro67;

import net.minecraft.client.renderer.texture.DynamicTexture;

/**
 * 共享的 1x1 透明纹理 :)
 * 被 MixinAbstractTexture.bind() 调用来劫持所有 GPU 纹理绑定
 */
public final class GhostTexture {

    private static DynamicTexture instance;

    private GhostTexture() {}

    public static synchronized DynamicTexture getInstance() {
        if (instance == null) {
            try {
                instance = new DynamicTexture(() -> "gunmu:ghost", 1, 1, true);
                instance.upload();
            } catch (Throwable t) {
                throw new RuntimeException("GhostTexture init failed", t);
            }
        }
        return instance;
    }
}
