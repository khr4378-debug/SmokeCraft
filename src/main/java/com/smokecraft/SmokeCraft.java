package com.smokecraft;

import com.smokecraft.content.SmokeItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SmokeCraft implements ModInitializer {
    public static final String MOD_ID = "smokecraft";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        SmokeItems.register();
        LOGGER.info("SmokeCraft initialized");
    }
}
