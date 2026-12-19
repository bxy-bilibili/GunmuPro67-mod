package cn.bxystudio.gunmupro67;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GunmuPro67Client implements ClientModInitializer {
    public static final String MOD_ID = "gunmupro67";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("GunmuPro67 loaded - 贴图消除模式已激活 :)");
    }
}
