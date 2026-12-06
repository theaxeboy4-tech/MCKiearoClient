package com.kiearo.client.modules.utility;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;

/** Instantly disables every other module. Does not persist as "on" itself. */
public class Panic extends Module {
    public Panic() { super("Panic", Category.ETC); }
    @Override protected void onEnable() {
        for (var m : com.kiearo.client.modules.ModuleManager.all()) if (m != this) m.setEnabled(false);
        setEnabled(false);
    }
}
