package com.kiearo.client.modules;

import com.kiearo.client.config.ClientConfig;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;

import java.util.ArrayList;
import java.util.List;

public abstract class Module {
    private final String name;
    private final Category category;
    private boolean enabled;
    private int key = -1; // -1 = unbound
    private final List<Setting> settings = new ArrayList<>();

    protected Module(String name, Category category) {
        this.name = name;
        this.category = category;
    }

    protected Setting bool(String n, boolean def) { Setting s = Setting.bool(name, n, def); settings.add(s); return s; }
    protected Setting number(String n, double def, double min, double max, double step) {
        Setting s = Setting.number(name, n, def, min, max, step); settings.add(s); return s;
    }
    protected Setting mode(String n, int def, String... modes) { Setting s = Setting.mode(name, n, def, modes); settings.add(s); return s; }

    public String getName() { return name; }
    public Category getCategory() { return category; }
    public boolean isEnabled() { return enabled; }
    public int getKey() { return key; }
    public List<Setting> getSettings() { return settings; }

    public void setKey(int key) {
        this.key = key;
        ClientConfig.data.keys.put(name, key);
        ClientConfig.save();
    }

    public void toggle() { setEnabled(!enabled); }

    public void setEnabled(boolean value) {
        if (value == enabled) return;
        enabled = value;
        if (value) onEnable(); else onDisable();
        ClientConfig.data.enabled.put(name, value);
        ClientConfig.save();
    }

    void restore(boolean en, int k) {
        this.key = k;
        this.enabled = en;
        if (en) onEnable();
    }

    protected void onEnable() {}
    protected void onDisable() {}
    public void onTick(Minecraft mc) {}
    /** Runs at the START of each client tick (before the player moves). */
    public void onPreTick(Minecraft mc) {}
}
