package com.clientmod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeybindingHelper;
import net.minecraft.client.option.KeyBinding;
import org.lwjgl.glfw.GLFW;

public class ClientMod implements ClientModInitializer {
    public static final String MOD_ID = "clientmod";

    // Keybindings
    public static KeyBinding toggleKey;

    @Override
    public void onInitializeClient() {
        // Register keybindings - R-Shift to toggle
        toggleKey = KeybindingHelper.registerKeyBinding(new KeyBinding(
                "Keybind.toggle.menu",
                GLFW.GLFW_KEY_LEFT_SHIFT,
                GLFW.GLFW_KEY_MOD_NONE,
                "category.clientmod"
        ));

        // Register client tick event
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (toggleKey.wasPressed()) {
                // Toggle GUI visibility
                client.getGuiManager().setPaused(!client.getGuiManager().isPaused());
            }
        });
    }
}