package com.kiearo.client.modules;

import com.kiearo.client.config.ClientConfig;
import net.minecraft.client.Minecraft;

public abstract class Module {
    private final String name;
    private final Category category;
    private boolean enabled;
    private int key = -1; // -1 = unbound

    protected Module(String name, Category category) {
        this.name = name;
        this.category = category;
    }

    public String getName() { return name; }
    public Category getCategory() { return category; }
    public boolean isEnabled() { return enabled; }
    public int getKey() { return key; }
    public void setKey(int key) { this.key = key; ClientConfig.save(); }

    public void toggle() { setEnabled(!enabled); }

    public void setEnabled(boolean value) {
        if (value == enabled) return;
        enabled = value;
        if (value) onEnable(); else onDisable();
        ClientConfig.data.enabled.put(name, value);
        ClientConfig.save();
    }

    /** Used when loading config, avoids re-saving. */
    void restore(boolean en, int k) {
        this.key = k;
        this.enabled = en;
        if (en) onEnable();
    }

    protected void onEnable() {}
    protected void onDisable() {}
    public void onTick(Minecraft mc) {}
}
