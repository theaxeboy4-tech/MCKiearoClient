package com.kiearo.client.modules.movement2;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.MoveUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.phys.Vec3;

public class Timer extends Module {
    private final Setting scale = number("Scale", 1.0, 0.1, 4.0, 0.1);
    public Timer() { super("Timer", Category.ETC); }
    @Override protected void onEnable() { apply(); }
    @Override protected void onDisable() { Minecraft.getInstance().level.tickRateManager(); resetIfPossible(); }
    @Override public void onTick(Minecraft mc) { apply(); }
    private void apply() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level != null) mc.level.tickRateManager().setTickRate((float) (20.0 * scale.get()));
    }
    private void resetIfPossible() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level != null) mc.level.tickRateManager().setTickRate(20f);
    }
}
