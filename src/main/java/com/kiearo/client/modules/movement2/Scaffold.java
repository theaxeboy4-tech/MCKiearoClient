package com.kiearo.client.modules.movement2;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.MoveUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.phys.Vec3;

public class Scaffold extends Module {
    private final Setting rotate = bool("Rotate Placement", false);
    public Scaffold() { super("Scaffold", Category.ETC); }
    @Override public void onTick(Minecraft mc) {
        LocalPlayer p = mc.player;
        if (p.onGround() || p.getAbilities().flying) return;
        var below = p.blockPosition().below();
        if (!mc.level.getBlockState(below).isAir()) return;
        var stack = p.getInventory().getSelectedSlot();
        var item = p.getMainHandItem();
        if (item.isEmpty() || !(item.getItem() instanceof net.minecraft.world.item.BlockItem)) return;
        var hit = new net.minecraft.world.phys.BlockHitResult(
                net.minecraft.world.phys.Vec3.atCenterOf(below).add(0, 1, 0),
                net.minecraft.core.Direction.UP, below, false);
        mc.gameMode.useItemOn(p, net.minecraft.world.InteractionHand.MAIN_HAND, hit);
    }
}
