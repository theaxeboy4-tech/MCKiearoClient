package com.kiearo.client.keybinds;

import com.kiearo.client.config.ClientConfig;
import com.kiearo.client.modules.Module;
import com.kiearo.client.modules.ModuleManager;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

import java.util.HashSet;
import java.util.Set;

/**
 * Polls GLFW directly so per-module keys can be changed freely at runtime.
 * Keys only fire when no screen is open (so typing in chat never toggles modules).
 * Everything is blocked until the client is activated.
 */
public class KeybindHandler {
    private static final Set<Integer> down = new HashSet<>();

    public static void tick(Minecraft mc) {
        if (mc.getWindow() == null) return;
        long handle = mc.getWindow().handle();
        boolean canFire = mc.screen == null && mc.player != null && ClientConfig.data.activated;

        // GUI key (GUI itself is added in Stage 3)
        edge(handle, ClientConfig.data.guiKey, canFire, () -> {
            // TODO Stage 3: mc.setScreen(new KiearoScreen());
        });

        for (Module m : ModuleManager.all()) {
            int k = m.getKey();
            if (k <= 0 || k == ClientConfig.data.guiKey) continue;
            edge(handle, k, canFire, m::toggle);
        }
    }

    private static void edge(long handle, int key, boolean canFire, Runnable action) {
        if (key <= 0) return;
        boolean pressed = GLFW.glfwGetKey(handle, key) == GLFW.GLFW_PRESS;
        if (pressed && down.add(key)) {
            if (canFire) action.run();
        } else if (!pressed) {
            down.remove(key);
        }
    }

    /** Returns the module already using this key, or null. */
    public static Module conflict(int key, Module except) {
        for (Module m : ModuleManager.all()) if (m != except && m.getKey() == key) return m;
        return null;
    }
}
