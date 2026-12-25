package com.smokecraft.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/** Particle-API-independent smoke simulation. Rendering is intentionally handled by the client renderer. */
public class SmokeEngine {
    public static final int DEFAULT_MAX_VOLUMES = 320;
    private final List<SmokeVolume> volumes = new ArrayList<>();
    private int maxVolumes = DEFAULT_MAX_VOLUMES;

    public void setMaxVolumes(int max) { maxVolumes = Math.max(16, Math.min(2048, max)); }
    public List<SmokeVolume> snapshot() { return Collections.unmodifiableList(new ArrayList<>(volumes)); }

    public void emit(double x, double y, double z, SmokeType type, int amount) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        int count = Math.max(1, Math.min(24, amount));
        for (int i=0; i<count && volumes.size()<maxVolumes; i++) {
            double vx = random.nextDouble(-0.018, 0.018) * type.spread();
            double vz = random.nextDouble(-0.018, 0.018) * type.spread();
            double vy = random.nextDouble(0.018, 0.045);
            volumes.add(new SmokeVolume(x, y, z, vx, vy, vz, type, random.nextLong()));
        }
    }

    public void tick(float deltaSeconds, float windX, float windZ) {
        Iterator<SmokeVolume> it = volumes.iterator();
        while (it.hasNext()) if (!it.next().tick(deltaSeconds, windX, windZ)) it.remove();
    }

    public void clear() { volumes.clear(); }
    public int size() { return volumes.size(); }
}
