package cn.bxystudio.gunmupro67;

import net.minecraft.client.renderer.texture.DynamicTexture;

/**
 * 共享的 1x1 透明纹理 :)
 */
public final class GhostTexture {

    private static DynamicTexture instance;

    private GhostTexture() {}

    public static synchronized DynamicTexture getInstance() {
        if (instance == null) {
            instance = new DynamicTexture(() -> "gunmu:ghost", 1, 1, true);
            instance.upload();
        }
        return instance;
    }
}
