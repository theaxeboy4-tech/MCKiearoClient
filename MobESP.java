package com.kiearo.client.modules.render;

import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;

public class MobESP extends EntityESP {
    private final Setting hostile = bool("Hostile", true);
    private final Setting passive = bool("Passive", true);

    public MobESP() { super("MobESP"); r.set(255); g.set(190); b.set(40); }

    @Override
    protected boolean matches(Entity e, Minecraft mc) {
        if (!(e instanceof LivingEntity) || e instanceof Player) return false;
        boolean isHostile = e instanceof Enemy;
        return isHostile ? hostile.bool() : passive.bool();
    }
}
