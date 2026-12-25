package com.smokecraft.common;

/** One independently simulated smoke volume. Coordinates are world-space. */
public final class SmokeVolume {
    public double x, y, z;
    public double vx, vy, vz;
    public float age;
    public final SmokeType type;
    public final long seed;

    public SmokeVolume(double x, double y, double z, double vx, double vy, double vz,
                       SmokeType type, long seed) {
        this.x=x; this.y=y; this.z=z;
        this.vx=vx; this.vy=vy; this.vz=vz;
        this.type=type; this.seed=seed;
    }

    public boolean tick(float dt, float windX, float windZ) {
        age += dt;
        double turbulence = Math.sin((age * 2.1) + (seed % 997) * 0.01) * 0.012;
        vx += (windX * 0.18 + turbulence) * dt;
        vz += (windZ * 0.18 - turbulence) * dt;
        vy += 0.018 * dt;
        x += vx * dt; y += vy * dt; z += vz * dt;
        double drag = Math.pow(0.985, dt * 20.0);
        vx *= drag; vz *= drag;
        return age < type.lifetimeSeconds();
    }

    public float normalizedAge() { return Math.min(1f, age / type.lifetimeSeconds()); }
    public float renderScale() {
        float t = normalizedAge();
        return type.scale() * (0.22f + t * 1.15f);
    }
    public float renderAlpha() {
        float t = normalizedAge();
        float fadeIn = Math.min(1f, t * 7f);
        float fadeOut = Math.min(1f, (1f - t) * 3.5f);
        return type.opacity() * fadeIn * fadeOut;
    }
}
