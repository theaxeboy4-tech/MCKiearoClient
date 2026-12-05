package com.kiearo.client.modules.render;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.world.effect.MobEffects;

public class AntiBlind extends Module {
    public AntiBlind() { super("AntiBlind", Category.ETC); }
    @Override public void onTick(Minecraft mc) { mc.player.removeEffect(MobEffects.BLINDNESS); }
}
