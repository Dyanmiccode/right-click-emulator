package io.github.dyanmiccode.rightclick;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.SemanticVersion;

public final class RightClickEmulator implements ClientModInitializer {
    public static final boolean MAC = System.getProperty("os.name", "").startsWith("Mac");
    public static final Clicks CLICKS = selectInput();

    // 26.3 switched from GLFW to SDL. Their mouse and modifier codes differ.
    private static Clicks selectInput() {
        var version = FabricLoader.getInstance().getModContainer("minecraft").orElseThrow()
                .getMetadata().getVersion();
        return version instanceof SemanticVersion game && game.getVersionComponent(1) >= 3
                ? Clicks.SDL : Clicks.GLFW;
    }

    @Override
    public void onInitializeClient() {
        if (MAC) {
            ClientTickEvents.END_CLIENT_TICK.register(client -> {
                if (!client.isWindowActive()) {
                    CLICKS.reset();
                }
            });
        }
    }
}
