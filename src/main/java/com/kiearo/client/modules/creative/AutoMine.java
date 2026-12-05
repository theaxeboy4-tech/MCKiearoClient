package com.kiearo.client.modules.creative;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;

/** Holds down the attack/mine button for you. */
public class AutoMine extends Module {
    private final Setting pauseHurt = bool("Pause When Hurt", true);
    private final Setting pauseGui = bool("Pause In Menus", true);

    public AutoMine() { super("AutoMine", Category.CREATIVE); }

    @Override
    public void onTick(Minecraft mc) {
        boolean pause = (pauseHurt.bool() && mc.player.hurtTime > 0) || (pauseGui.bool() && mc.screen != null);
        mc.options.keyAttack.setDown(!pause);
    }

    @Override
    protected void onDisable() {
        Minecraft.getInstance().options.keyAttack.setDown(false);
    }
}
