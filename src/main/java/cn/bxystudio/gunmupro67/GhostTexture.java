package cn.bxystudio.gunmupro67;

import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.Tickable;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import org.lwjgl.system.MemoryUtil;

import java.nio.ByteBuffer;

/**
 * 共享的 1x1 透明纹理，所有 bind 调用都会被重定向到它 :)
 */
public final class GhostTexture {

    private static DynamicTexture instance;
    private static int textureId = -1;

    private GhostTexture() {}

    public static synchronized DynamicTexture getInstance() {
        if (instance == null) {
            instance = createTransparentTexture();
        }
        return instance;
    }

    public static synchronized int getTextureId() {
        if (textureId == -1) {
            getInstance();
        }
        return textureId;
    }

    private static DynamicTexture createTransparentTexture() {
        try {
            // 用 1x1 全透明 RGBA 创建 ByteBuffer
            ByteBuffer buffer = MemoryUtil.memAlloc(4);
            buffer.put((byte) 0);    // R
            buffer.put((byte) 0);    // G
            buffer.put((byte) 0);    // B
            buffer.put((byte) 0);    // A = 0 全透明
            buffer.flip();

            // 用 DynamicTexture 的构造方法 - 直接用像素数组
            int[] pixels = new int[1];
            pixels[0] = 0x00000000; // ARGB 全透明

            // DynamicTexture(int width, int height) - 默认构造后我们手动填充
            DynamicTexture tex = new DynamicTexture(1, 1, true);
            // 直接 setPixels
            tex.setPixels(pixels);
            // upload immediately
            tex.upload();
            textureId = tex.getId();
            return tex;
        } catch (Throwable t) {
            GunmuPro67Client.LOGGER.error("GhostTexture 创建失败", t);
            // fallback - 用最简单的构造
            DynamicTexture tex = new DynamicTexture(1, 1, true);
            textureId = tex.getId();
            return tex;
        }
    }
}
