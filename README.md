# Blood Visuals — Fabric 1.21.4

Client-side visual mod starter for Minecraft 1.21.4.

## Included
- Red dust particles when the player clicks an entity while it is under the crosshair.
- Small `✦ HIT` HUD indicator.
- Right Shift opens the settings menu.
- Toggle effects, change particle count, and change dust particle scale.

## Build
Requires Java 21 and Gradle.

```bash
gradle build
```

The output JAR is in `build/libs/`.

## Build on GitHub
1. Create a GitHub repository and upload all files from this project.
2. Open the **Actions** tab.
3. Run **Build Blood Visuals** (or push a commit).
4. Open the completed workflow run and download the `blood-visuals-1.21.4` artifact.
5. The downloaded ZIP contains the mod JAR.

## Install
Install Fabric Loader for Minecraft 1.21.4 and Fabric API for 1.21.4.
Copy `blood-visuals-1.0.0.jar` from the build output into `.minecraft/mods`.

This is a client-side visual effect only. It does not automate attacks or modify combat outcomes.
