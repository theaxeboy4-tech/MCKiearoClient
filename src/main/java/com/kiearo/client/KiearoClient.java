package com.kiearo.client;

import com.kiearo.client.commands.ActivationCommand;
import com.kiearo.client.config.ClientConfig;
import com.kiearo.client.keybinds.KeybindHandler;
import com.kiearo.client.modules.ModuleManager;
import com.kiearo.client.modules.render.ESPRenderer;
import com.kiearo.client.modules.utility.ChatFilter;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class KiearoClient implements ClientModInitializer {
    public static final Logger LOG = LoggerFactory.getLogger("Kiearo-client");

    @Override
    public void onInitializeClient() {
        ClientConfig.load();
        ModuleManager.init();
        ModuleManager.applyConfig();
        ActivationCommand.register();
        ESPRenderer.register();
        ChatFilter.register();
        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            try { ModuleManager.preTick(client); }
            catch (Throwable t) { LOG.error("Pre-tick error", t); }
        });
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            try {
                KeybindHandler.tick(client);
                ModuleManager.tick(client);
            } catch (Throwable t) {
                LOG.error("Tick error", t);
            }
        });
        ClientLifecycleEvents.CLIENT_STOPPING.register(c -> {
            ModuleManager.saveToConfig();
            ClientConfig.save();
        });
        LOG.info("Kiearo-client loaded with {} modules", ModuleManager.all().size());
    }
}
