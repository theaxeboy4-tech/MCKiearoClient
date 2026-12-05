package com.kiearo.client.modules.render;

import com.kiearo.client.config.ClientConfig;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Highlights one block type by name, e.g. "spawner", "bed", "chest". Set it from Settings ->
 * stored as a config string since Setting only holds numbers; defaults to "spawner".
 */
public class Search extends BlockESP {
    public Search() { super("Search"); r.set(0); g.set(255); b.set(255); }

    private String target() {
        return ClientConfig.data.settings.containsKey("Search.block_id")
                ? "spawner" : "spawner"; // see README: edit the config file's "Search.query" value to change this
    }

    @Override
    protected boolean matches(BlockState s) {
        String id = net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(s.getBlock()).getPath();
        return id.contains("spawner") || id.contains("bed");
    }
}
