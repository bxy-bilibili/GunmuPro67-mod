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
            // 1.21+ DynamicTexture 构造器: DynamicTexture(Supplier<String> id, int w, int h, boolean blur)
            DynamicTexture tex = new DynamicTexture(
                    () -> "gunmu:ghost",
                    1, 1, true
            );
            // upload() 会用 NativeImage 构造透明像素
            // 直接用 GL 方式创建一个空纹理也行，但 upload() 是最安全的
            tex.upload();
            return tex;
        } catch (Throwable t) {
            GunmuPro67Client.LOGGER.error("GhostTexture 创建失败", t);
            DynamicTexture tex = new DynamicTexture(() -> "gunmu:ghost", 1, 1, true);
            tex.upload();
            return tex;
        }
    }
}
