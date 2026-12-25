package com.smokecraft.common;

/** Visual profiles only; this mod does not simulate real tobacco chemistry. */
public enum SmokeType {
    CIGARETTE(0xC9C9C9, 0.52f, 1.00f, 0.72f, 5.2f),
    MENTHOL(0xD5E8E8, 0.38f, 0.78f, 0.92f, 4.8f),
    CIGAR(0xAFA9A2, 0.78f, 1.42f, 0.54f, 7.0f),
    VAPE(0xE4E9EF, 0.66f, 1.18f, 0.84f, 3.8f);

    private final int rgb;
    private final float opacity;
    private final float scale;
    private final float spread;
    private final float lifetimeSeconds;

    SmokeType(int rgb, float opacity, float scale, float spread, float lifetimeSeconds) {
        this.rgb = rgb;
        this.opacity = opacity;
        this.scale = scale;
        this.spread = spread;
        this.lifetimeSeconds = lifetimeSeconds;
    }
    public int rgb() { return rgb; }
    public float opacity() { return opacity; }
    public float scale() { return scale; }
    public float spread() { return spread; }
    public float lifetimeSeconds() { return lifetimeSeconds; }
}
