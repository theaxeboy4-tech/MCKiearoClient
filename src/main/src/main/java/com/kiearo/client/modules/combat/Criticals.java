package com.kiearo.client.modules.combat;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;

/**
 * Before each attack made by Kiearo combat modules, sends two tiny "jump" position packets so the
 * server counts the hit as a critical. (Hits you click manually are not covered.)
 */
public class Criticals extends Module {
    private final Setting height = number("Jump Height", 0.0625, 0.01, 0.11, 0.01);

    public Criticals() { super("Criticals", Category.PVP); }

    public void apply(Minecraft mc) {
        LocalPlayer p = mc.player;
        if (!p.onGround() || p.isInWater() || p.onClimbable()) return;
        double x = p.getX(), y = p.getY(), z = p.getZ();
        p.connection.send(new ServerboundMovePlayerPacket.Pos(x, y + height.get(), z, false, p.horizontalCollision));
        p.connection.send(new ServerboundMovePlayerPacket.Pos(x, y, z, false, p.horizontalCollision));
    }
}
