package com.kiearo.client.modules.render;

import com.kiearo.client.settings.Setting;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;

import java.util.function.Predicate;

/** ESP for entities matching a predicate (players, mobs, items...). */
public abstract class EntityESP extends ESPModule {
    protected final Setting range = number("Range", 60, 8, 128, 4);
    protected final Setting r = number("Color R", 255, 0, 255, 1);
    protected final Setting g = number("Color G", 40, 0, 255, 1);
    protected final Setting b = number("Color B", 40, 0, 255, 1);

    protected EntityESP(String name) { super(name); }

    protected abstract boolean matches(Entity e, Minecraft mc);

    @Override
    public void render(WorldRenderContext ctx) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return;
        float rr = (float) (r.get() / 255.0), gg = (float) (g.get() / 255.0), bb = (float) (b.get() / 255.0);
        double rangeSq = range.get() * range.get();
        for (Entity e : mc.level.entitiesForRendering()) {
            if (e == mc.player || !e.isAlive() || !matches(e, mc)) continue;
            if (e.position().distanceToSqr(mc.player.position()) > rangeSq) continue;
            RenderUtilHolder.box(ctx, e.getBoundingBox().inflate(0.05), rr, gg, bb, 1f);
        }
    }
}
