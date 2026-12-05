package com.kiearo.client.modules.combat;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

/** Inflates other entities' hitboxes on your client so they are easier to hit. */
public class Hitboxes extends Module {
    private final Setting expand = number("Expand", 0.3, 0.0, 1.0, 0.05);
    private final Setting playersOnly = bool("Players Only", true);

    public Hitboxes() { super("Hitboxes", Category.PVP); }

    private static AABB base(Entity e) {
        return e.getDimensions(e.getPose()).makeBoundingBox(e.position());
    }

    @Override
    public void onTick(Minecraft mc) {
        double x = expand.get();
        for (Entity e : mc.level.entitiesForRendering()) {
            if (e == mc.player || !(e instanceof LivingEntity)) continue;
            if (playersOnly.bool() && !(e instanceof Player)) continue;
            e.setBoundingBox(base(e).inflate(x, 0, x));
        }
    }

    @Override
    protected void onDisable() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return;
        for (Entity e : mc.level.entitiesForRendering()) {
            if (e == mc.player || !(e instanceof LivingEntity)) continue;
            e.setBoundingBox(base(e));
        }
    }
}
