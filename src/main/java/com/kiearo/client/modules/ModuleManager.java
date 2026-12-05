package com.kiearo.client.modules;

import com.kiearo.client.KiearoClient;
import com.kiearo.client.config.ClientConfig;
import net.minecraft.client.Minecraft;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    private static final List<Module> MODULES = new ArrayList<>();

    public static void init() {
        MODULES.clear();
        MODULES.add(new ExampleModule());
    }

    public static List<Module> all() { return MODULES; }

    public static void applyConfig() {
        for (Module m : MODULES) {
            boolean en = ClientConfig.data.enabled.getOrDefault(m.getName(), false);
            int key = ClientConfig.data.keys.getOrDefault(m.getName(), -1);
            // modules never run before activation
            m.restore(en && ClientConfig.data.activated, key);
        }
    }

    public static void saveToConfig() {
        for (Module m : MODULES) {
            ClientConfig.data.enabled.put(m.getName(), m.isEnabled());
            ClientConfig.data.keys.put(m.getName(), m.getKey());
        }
    }

    public static void disableAll() {
        for (Module m : MODULES) m.setEnabled(false);
    }

    public static void tick(Minecraft mc) {
        if (!ClientConfig.data.activated || mc.player == null || mc.level == null) return;
        for (Module m : MODULES) {
            if (!m.isEnabled()) continue;
            try { m.onTick(mc); }
            catch (Throwable t) {
                KiearoClient.LOG.error("Module " + m.getName() + " crashed, disabling", t);
                m.setEnabled(false);
            }
        }
    }
}
