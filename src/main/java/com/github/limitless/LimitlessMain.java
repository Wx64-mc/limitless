package com.github.limitless;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LimitlessMain implements ModInitializer {

    Logger logger = LoggerFactory.getLogger(LimitlessMain.class);

    @Override
    public void onInitialize() {
        logger.warn("[Limitless] Server Initialize, the mod shouldn't be placed in !!SERVER MOD FOLDER!!");
    }
}
