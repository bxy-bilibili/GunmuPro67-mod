package cn.bxystudio.gunmupro67;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.DynamicTexture;

/**
 * 共享的 1x1 全透明纹理 :)
 */
public final class GhostTexture {

    private static DynamicTexture instance;

    private GhostTexture() {}

    public static synchronized DynamicTexture getInstance() {
        if (instance == null) {
            NativeImage pixels = new NativeImage(1, 1, false);
            pixels.setPixel(0, 0, 0);
            instance = new DynamicTexture(() -> "gunmu:ghost", pixels);
        }
        return instance;
    }
}
