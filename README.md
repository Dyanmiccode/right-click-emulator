# Right Click Emulator

Hold **Control (⌃)** and click your Mac trackpad with one finger to right-click in **Minecraft Java Edition**. Use it to place blocks, open doors and chests, use items or split stacks in your inventory. The mod runs on your Mac with Fabric. You can join a server without installing anything on the server.

## Download v0.1.0

Choose **one** mod JAR for your version of Minecraft. You also need [Fabric Loader](https://fabricmc.net/use/installer/) and a matching [Fabric API](https://modrinth.com/mod/fabric-api/versions) JAR.

| Minecraft | Mod download | Java runtime |
| --- | --- | --- |
| 1.21.1 | [1.21.1 JAR](https://github.com/Dyanmiccode/right-click-emulator/releases/download/v0.1.0/right-click-emulator-mc1.21.1-0.1.0.jar) | 21 |
| 1.21.4 | [1.21.4 JAR](https://github.com/Dyanmiccode/right-click-emulator/releases/download/v0.1.0/right-click-emulator-mc1.21.4-0.1.0.jar) | 21 |
| 1.21.11 | [1.21.11 JAR](https://github.com/Dyanmiccode/right-click-emulator/releases/download/v0.1.0/right-click-emulator-mc1.21.11-0.1.0.jar) | 21 |
| 26.1, 26.1.1, 26.1.2, 26.2, 26.3, 26.4 | [26.x JAR](https://github.com/Dyanmiccode/right-click-emulator/releases/download/v0.1.0/right-click-emulator-mc26.x-0.1.0.jar) | 25 |

The 26.x JAR selects the appropriate input codes at launch. The table covers stable 26.x releases available when v0.1.0 was built. Future releases and snapshots may change the input system.

[All downloads and SHA-256 checksums](https://github.com/Dyanmiccode/right-click-emulator/releases/tag/v0.1.0)

## Install on macOS

1. Close Minecraft. Install the latest stable Fabric Loader for your exact game version. In a launcher like Prism, add Fabric to your instance.
2. Download the matching mod from the table and download Fabric API for the same game version.
3. In Finder, press **Shift + Command + G** and paste `~/Library/Application Support/minecraft/mods`. Create the `mods` folder inside `minecraft` if needed. For a custom instance, open its own mods folder through the launcher.
4. Put both JARs in that folder. Keep them as JAR files. Remove older copies of Right Click Emulator from that instance.
5. Launch the Fabric profile. The gesture is active immediately on macOS.

## Try it

Point at a closed chest, hold **Control**, then press the trackpad once. The chest should open. Next, hold a stack in your inventory and Control-click an empty slot. One item should move to the slot.

| Gesture | Behaviour |
| --- | --- |
| Click with one finger | Normal left click |
| Hold Control, then click | Right click |
| Hold Control, then press and hold the trackpad | Hold the right button for continuous use |
| Let go of Control first | The right button releases when you lift your finger |
| Press Control during an existing left drag | The drag finishes as a left drag |
| Use a regular secondary click | Normal right click |

Use the **Control** key marked **⌃**. Command (⌘) does not activate the gesture. Tap to click works when macOS sends the tap as a primary click. For a sustained press, physically click and hold.

## How it works

The mod translates button events inside Minecraft before the game handles them. A Control-click sends one right-button press and the matching release. It removes the Control flag from the translated event and keeps other modifiers such as Shift. It also tracks a physical right button separately so overlapping presses only release when both are up. Fabric API's client tick event clears the tracked state when Minecraft loses focus.

Some Minecraft versions already recognise Control-click on Mac. The mod passes a right-button event through the normal game input path so vanilla handling sees that button directly. The same mapping applies to Control plus the left button on a connected mouse because Minecraft supplies the same primary-button event for both devices. The mod has no effect in other applications.

## Troubleshooting

- **Fabric reports a missing dependency** — Install the full Fabric API JAR in the same instance as the mod. Fabric Loader and Fabric API are separate downloads.
- **The chest stays closed** — Check that **Use Item/Place Block** is bound to **Right Button** under **Options → Controls → Key Binds**. The mod emulates that button, so your key bindings determine its action.
- **Control also starts sprinting** — Minecraft can still see the physical key. Rebind Sprint if you prefer to reserve Control for clicking.
- **The gesture works inconsistently** — Try a clean Fabric instance containing just this mod and Fabric API. Other mods that change mouse input or Control-click may conflict.

## Build from source

Use a JDK 25 installation and the included Gradle wrapper. The build compiles 1.21 releases for Java 21 and 26.x for Java 25.

```sh
./gradlew build -Ptarget=1.21.1
./gradlew build -Ptarget=1.21.4
./gradlew build -Ptarget=1.21.11
./gradlew build -Ptarget=26.x
```

Each build runs the click tests and writes its installable JAR to `build/<target>/libs/`. The 1.21 targets use Yarn mappings and Fabric Loom's remapping plugin. The 26.x target compiles against 26.3 using the unobfuscated game names and handles both GLFW and SDL button codes.
