package com.kiearo.client.modules.movement2;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.MoveUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.phys.Vec3;

public class AutoWalk extends Module {
    public AutoWalk() { super("AutoWalk", Category.ETC); }
    @Override protected void onEnable() { Minecraft.getInstance().options.keyUp.setDown(true); }
    @Override protected void onDisable() { Minecraft.getInstance().options.keyUp.setDown(false); }
    @Override public void onTick(Minecraft mc) { if (mc.screen == null) mc.options.keyUp.setDown(true); }
}
