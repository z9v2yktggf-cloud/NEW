package com.gzmetro;

import com.gzmetro.block.ModBlocks;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GzMetro implements ModInitializer {

    public static final String MOD_ID = "gzmetro";
    public static final Logger LOGGER = LoggerFactory.getLogger("GuangzhouMetro");

    /** 玩家没装 MTR 时也不崩，只降级为纯装饰方块 */
    private static boolean mtrPresent = false;

    static {
        try {
            Class.forName("org.mtr.MTR");
            mtrPresent = true;
        } catch (ClassNotFoundException ignored) {
            mtrPresent = false;
        }
    }

    public static boolean isMtrPresent() {
        return mtrPresent;
    }

    @Override
    public void onInitialize() {
        ModBlocks.registerAll();
        LOGGER.info("[GzMetro] 广州地铁装饰方块已加载（MTR 环境: {}）", mtrPresent ? "检测到 MTR 4.x" : "未安装，以纯装饰模式运行");
    }
}
