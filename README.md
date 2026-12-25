# SmokeCraft 0.1.0 — development starter

Fabric mod target: **Minecraft Java 26.4.1**

## Included in this first source package
- Four registered items: cigarette, menthol cigarette, cigar, vape.
- Separate smoke simulation objects (not Minecraft Particle instances).
- Per-type RGB tint, opacity, scale, spread, and lifetime profiles.
- Bounded smoke volume manager with simple rise, drift, turbulence, and fade curves.
- Client-owned smoke engine boundary, ready for a 26.4 extraction/drawing renderer.

## Important status
This is a **development starter**, not a finished playable release. The custom world renderer, item use/consumption behavior, hand-held 3D geometry, recipes, translations, and in-game testing still need implementation. In particular, no smoke is drawn in-game yet: `SmokeEngine` is the independent simulation core, while the actual 26.4.1 custom render-pipeline adapter is the next implementation milestone. This avoids silently falling back to vanilla particles.

## Build
Requires JDK 25 and Gradle 9.8+ (or a compatible installed Gradle distribution).

```bash
gradle build
```

The output JAR should appear in `build/libs/` after the project is completed and successfully built in a matching environment.

## Install (after successful build)
Copy the built `smokecraft-0.1.0.jar` and the matching Fabric API JAR into the Minecraft instance's `mods` folder. Use Fabric Loader 0.20.1 for Minecraft 26.4.1.

## Design notes
Smoke profiles are cosmetic game values, not real-world claims about tobacco or vapor composition. No health or physiological effects are modeled.

## License
MIT
