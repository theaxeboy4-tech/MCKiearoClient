package com.kiearo.client.modules.pvp2;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.CombatUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.Items;

public class FastBow extends Module {
    public FastBow() { super("FastBow", Category.PVP); }
    @Override public void onTick(Minecraft mc) {
        if (mc.player.getUseItem().is(Items.BOW) && mc.player.getTicksUsingItem() >= 10) {
            mc.gameMode.releaseUsingItem(mc.player);
        }
    }
}
