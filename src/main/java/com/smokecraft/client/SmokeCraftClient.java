package com.smokecraft.client;

import net.fabricmc.api.ClientModInitializer;
import com.smokecraft.SmokeCraft;

public final class SmokeCraftClient implements ClientModInitializer {
    public static final SmokeEngineClient SMOKE = new SmokeEngineClient();
    @Override public void onInitializeClient() {
        SmokeCraft.LOGGER.info("SmokeCraft client initialized; renderer backend is staged for the 26.4.1 extraction/drawing pipeline.");
    }
}
