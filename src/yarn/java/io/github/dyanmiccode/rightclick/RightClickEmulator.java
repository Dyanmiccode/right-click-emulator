package io.github.dyanmiccode.rightclick;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public final class RightClickEmulator implements ClientModInitializer {
    public static final boolean MAC = System.getProperty("os.name", "").startsWith("Mac");
    public static final Clicks CLICKS = Clicks.GLFW;

    @Override
    public void onInitializeClient() {
        if (MAC) {
            ClientTickEvents.END_CLIENT_TICK.register(client -> {
                if (!client.isWindowFocused()) {
                    CLICKS.reset();
                }
            });
        }
    }
}
