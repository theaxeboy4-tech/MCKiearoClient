package com.kiearo.client.modules.movement2;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.MoveUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.phys.Vec3;

public class Blink extends Module {
    private final Setting ticks = number("Freeze Ticks", 20, 5, 100, 5);
    private boolean active; private int left;
    public Blink() { super("Blink", Category.ETC); }
    @Override protected void onEnable() { active = true; left = (int) ticks.get(); }
    @Override protected void onDisable() { active = false; }
    @Override public void onTick(Minecraft mc) {
        if (!active) return;
        if (left-- <= 0) { setEnabled(false); return; }
        // Suppress outgoing position packets: resend your last known position so the server sees no movement.
        LocalPlayer p = mc.player;
        p.connection.send(new ServerboundMovePlayerPacket.Pos(p.xo, p.yo, p.zo, p.onGround(), p.horizontalCollision));
    }
}
