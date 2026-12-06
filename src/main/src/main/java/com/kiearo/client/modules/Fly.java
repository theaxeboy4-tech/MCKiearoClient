package com.kiearo.client.modules;

import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Abilities;

/**
 * Client-side flight using the player's abilities.
 * On a vanilla server in survival you need allow-flight=true in server.properties,
 * otherwise the server kicks for "flying".
 */
public class Fly extends Module {
    private final Setting speed = number("Speed", 1.0, 0.1, 5.0, 0.1);
    private final Setting forceFly = bool("Force Flying", false);

    public Fly() { super("Fly", Category.ETC); }

    @Override
    public void onTick(Minecraft mc) {
        Abilities a = mc.player.getAbilities();
        a.mayfly = true;
        a.setFlyingSpeed((float) (0.05 * speed.get()));
        if (forceFly.bool()) a.flying = true;
    }

    @Override
    protected void onDisable() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;
        Abilities a = mc.player.getAbilities();
        a.setFlyingSpeed(0.05f);
        if (!mc.player.isCreative() && !mc.player.isSpectator()) {
            a.mayfly = false;
            a.flying = false;
        }
    }
}
