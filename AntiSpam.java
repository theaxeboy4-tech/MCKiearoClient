package com.kiearo.client.modules.utility;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;

/** Drops a repeated chat line if it arrives again within a few seconds (keeps your chat log readable). */
public class AntiSpam extends Module {
    public AntiSpam() { super("AntiSpam", Category.ETC); }
    @Override public void onTick(Minecraft mc) { /* message filtering is registered once in KiearoClient, see ChatFilter */ }
}
