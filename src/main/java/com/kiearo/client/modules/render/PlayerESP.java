package com.kiearo.client.modules.render;

import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class PlayerESP extends EntityESP {
    private final Setting self = bool("Exclude Self", true);

    public PlayerESP() { super("PlayerESP"); r.set(60); g.set(255); b.set(90); }

    @Override
    protected boolean matches(Entity e, Minecraft mc) {
        return e instanceof Player && !((Player) e).isSpectator();
    }
}
