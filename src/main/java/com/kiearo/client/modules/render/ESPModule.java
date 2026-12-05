package com.kiearo.client.modules.render;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;

/** Base for every module that draws through-wall boxes. ESPRenderer calls render() once per frame. */
public abstract class ESPModule extends Module {
    protected ESPModule(String name) { super(name, Category.ETC); }
    public abstract void render(WorldRenderContext ctx);
}
