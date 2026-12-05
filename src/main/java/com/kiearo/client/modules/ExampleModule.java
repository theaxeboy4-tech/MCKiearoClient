package com.kiearo.client.modules;

import com.kiearo.client.KiearoClient;
import net.minecraft.client.Minecraft;

/** Placeholder to prove the module + keybind pipeline works. Replaced by real modules in Stage 3/4. */
public class ExampleModule extends Module {
    public ExampleModule() { super("Example", Category.ETC); }

    @Override protected void onEnable() { KiearoClient.LOG.info("Example enabled"); }
    @Override protected void onDisable() { KiearoClient.LOG.info("Example disabled"); }
    @Override public void onTick(Minecraft mc) {}
}
