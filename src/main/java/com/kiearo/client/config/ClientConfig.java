package com.kiearo.client.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.kiearo.client.KiearoClient;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

/** Saved to .minecraft/config/kiearo-client.json. Missing/corrupt file => defaults. */
public class ClientConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("kiearo-client.json");

    public static class Data {
        public boolean activated = false;
        public int guiKey = 344; // GLFW_KEY_RIGHT_SHIFT
        public Map<String, Boolean> enabled = new HashMap<>();
        public Map<String, Integer> keys = new HashMap<>();
        public Map<String, Double> settings = new HashMap<>();
    }

    public static Data data = new Data();

    public static void load() {
        try {
            if (Files.exists(PATH)) {
                Data d = GSON.fromJson(Files.readString(PATH), Data.class);
                if (d != null) data = d;
                if (data.enabled == null) data.enabled = new HashMap<>();
                if (data.keys == null) data.keys = new HashMap<>();
                if (data.settings == null) data.settings = new HashMap<>();
            } else {
                save();
            }
        } catch (Exception e) {
            KiearoClient.LOG.error("Config load failed, using defaults", e);
            data = new Data();
        }
    }

    public static void save() {
        try {
            Files.writeString(PATH, GSON.toJson(data));
        } catch (Exception e) {
            KiearoClient.LOG.error("Config save failed", e);
        }
    }
}
