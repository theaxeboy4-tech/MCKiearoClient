package com.kiearo.client.settings;

import com.kiearo.client.config.ClientConfig;

/** One configurable value of a module (toggle, number slider or mode list). Persisted in the config file. */
public class Setting {
    public enum Type { BOOL, NUMBER, MODE }

    public final String name;
    public final String key;
    public final Type type;
    public final double min, max, step;
    public final String[] modes;
    private double value;

    private Setting(String key, String name, Type type, double def, double min, double max, double step, String[] modes) {
        this.key = key; this.name = name; this.type = type;
        this.min = min; this.max = max; this.step = step; this.modes = modes;
        Double saved = ClientConfig.data.settings.get(key);
        this.value = clamp(saved == null ? def : saved);
    }

    public static Setting bool(String owner, String name, boolean def) {
        return new Setting(owner + "." + name, name, Type.BOOL, def ? 1 : 0, 0, 1, 1, null);
    }

    public static Setting number(String owner, String name, double def, double min, double max, double step) {
        return new Setting(owner + "." + name, name, Type.NUMBER, def, min, max, step, null);
    }

    public static Setting mode(String owner, String name, int defIndex, String... modes) {
        return new Setting(owner + "." + name, name, Type.MODE, defIndex, 0, modes.length - 1, 1, modes);
    }

    private double clamp(double v) {
        if (step > 0) v = Math.round(v / step) * step;
        v = Math.round(v * 1_000_000d) / 1_000_000d;
        return Math.max(min, Math.min(max, v));
    }

    public double get() { return value; }
    public boolean bool() { return value >= 0.5; }
    public int index() { return (int) Math.round(value); }
    public String modeName() { return modes[index()]; }

    public void set(double v) {
        value = clamp(v);
        ClientConfig.data.settings.put(key, value);
    }

    public void toggle() { set(bool() ? 0 : 1); ClientConfig.save(); }
    public void cycle() { set((index() + 1) % modes.length); ClientConfig.save(); }

    public String display() {
        switch (type) {
            case BOOL: return bool() ? "ON" : "OFF";
            case MODE: return modeName();
            default: return String.format("%.1f", value);
        }
    }
}
