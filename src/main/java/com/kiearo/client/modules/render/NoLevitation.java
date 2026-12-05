package com.kiearo.client.modules.render;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.world.effect.MobEffects;

/** Visually/locally cancels levitation pull. The server still applies its own effect logic. */
public class NoLevitation extends Module {
    public NoLevitation() { super("NoLevitation", Category.ETC); }

    @Override
    public void onTick(Minecraft mc) {
        if (mc.player.hasEffect(MobEffects.LEVITATION)) {
            var d = mc.player.getDeltaMovement();
            mc.player.setDeltaMovement(d.x, 0, d.z);
        }
    }
}
