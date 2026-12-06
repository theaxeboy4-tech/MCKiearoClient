package com.kiearo.client.modules.utility;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.tags.ItemTags;

/** Switches to the best melee weapon in your hotbar when your crosshair is on an entity. */
public class AutoSwitch extends Module {
    public AutoSwitch() { super("AutoSwitch", Category.ETC); }

    @Override
    public void onTick(Minecraft mc) {
        if (!(mc.hitResult instanceof net.minecraft.world.phys.EntityHitResult)) return;
        LocalPlayer p = mc.player;
        for (int i = 0; i < 9; i++) {
            if (p.getInventory().getItem(i).is(ItemTags.SWORDS)) { p.getInventory().setSelectedSlot(i); return; }
        }
        for (int i = 0; i < 9; i++) {
            if (p.getInventory().getItem(i).is(ItemTags.AXES)) { p.getInventory().setSelectedSlot(i); return; }
        }
    }
}
