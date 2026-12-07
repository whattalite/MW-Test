
package com.automoder;

import com.automoder.core.AutoModerCore;
import net.fabricmc.api.ClientModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AutoModerClient implements ClientModInitializer {

    public static final String MOD_ID = "automoder";
    public static final Logger LOGGER =
            LoggerFactory.getLogger(MOD_ID);

    private static AutoModerCore core;

    @Override
    public void onInitializeClient() {
        LOGGER.info("================================");
        LOGGER.info("       AutoModer 2.0");
        LOGGER.info("       Initializing...");
        LOGGER.info("================================");

        core = new AutoModerCore();
        core.initialize();

        LOGGER.info("AutoModer 2.0 initialized.");
    }

    public static AutoModerCore getCore() {
        return core;
    }
}
