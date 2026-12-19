package cn.bxystudio.gunmupro67;

import net.minecraft.client.renderer.texture.DynamicTexture;

/**
 * 共享的 1x1 透明纹理，所有 bind 调用都会被重定向到它 :)
 */
public final class GhostTexture {

    private static DynamicTexture instance;

    private GhostTexture() {}

    public static synchronized DynamicTexture getInstance() {
        if (instance == null) {
            instance = createTransparentTexture();
        }
        return instance;
    }

    private static DynamicTexture createTransparentTexture() {
        try {
            int[] pixels = new int[1];
            pixels[0] = 0x00000000; // ARGB 全透明

            DynamicTexture tex = new DynamicTexture(1, 1, true);
            tex.setPixels(pixels);
            tex.upload();
            return tex;
        } catch (Throwable t) {
            GunmuPro67Client.LOGGER.error("GhostTexture 创建失败", t);
            return new DynamicTexture(1, 1, true);
        }
    }
}
