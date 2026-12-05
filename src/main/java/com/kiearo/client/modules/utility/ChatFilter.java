package com.kiearo.client.modules.utility;

import com.kiearo.client.modules.ModuleManager;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;

import java.util.LinkedHashMap;
import java.util.Map;

/** Registered once; only filters messages while the AntiSpam module is enabled. */
public class ChatFilter {
    private static final Map<String, Long> recent = new LinkedHashMap<>();

    public static void register() {
        ClientReceiveMessageEvents.ALLOW_GAME.register((msg, overlay) -> {
            AntiSpam m = ModuleManager.get(AntiSpam.class);
            if (m == null || !m.isEnabled()) return true;
            String key = msg.getString();
            long now = System.currentTimeMillis();
            Long last = recent.get(key);
            recent.put(key, now);
            if (recent.size() > 200) recent.clear();
            return last == null || now - last > 4000;
        });
    }
}
