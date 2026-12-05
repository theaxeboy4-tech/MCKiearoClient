package com.kiearo.client.modules.render;

import com.kiearo.client.KiearoClient;
import com.kiearo.client.config.ClientConfig;
import com.kiearo.client.modules.Module;
import com.kiearo.client.modules.ModuleManager;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;

/** One shared render callback for all ESP modules, registered once in KiearoClient. */
public class ESPRenderer {
    public static void register() {
        net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.AFTER_ENTITIES.register(ctx -> {
            if (!ClientConfig.data.activated) return;
            for (Module m : ModuleManager.all()) {
                if (!(m instanceof ESPModule) || !m.isEnabled()) continue;
                try { ((ESPModule) m).render(ctx); }
                catch (Throwable t) {
                    KiearoClient.LOG.error("ESP module " + m.getName() + " crashed, disabling", t);
                    m.setEnabled(false);
                }
            }
        });
    }
}
