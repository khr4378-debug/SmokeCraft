package com.smokecraft.client;

import com.smokecraft.common.SmokeEngine;

/** Client-owned smoke state. Kept separate from Minecraft's particle engine. */
public final class SmokeEngineClient extends SmokeEngine {
    public SmokeEngineClient() { setMaxVolumes(320); }
}
