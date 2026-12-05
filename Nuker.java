package com.kiearo.client.modules.creative;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;

/** Breaks blocks around you. Best in Creative mode, where every block breaks instantly. */
public class Nuker extends Module {
    private final Setting range = number("Range", 4, 1, 6, 1);
    private final Setting perTick = number("Blocks Per Tick", 4, 1, 20, 1);
    private final Setting keepFloor = bool("Keep Floor", true);

    public Nuker() { super("Nuker", Category.CREATIVE); }

    @Override
    public void onTick(Minecraft mc) {
        if (mc.screen != null) return;
        int r = (int) range.get();
        int left = (int) perTick.get();
        BlockPos base = mc.player.blockPosition();
        int minY = keepFloor.bool() ? 0 : -r;
        for (int dy = r; dy >= minY && left > 0; dy--)
            for (int dx = -r; dx <= r && left > 0; dx++)
                for (int dz = -r; dz <= r && left > 0; dz++) {
                    BlockPos pos = base.offset(dx, dy, dz);
                    if (pos.getCenter().distanceTo(mc.player.getEyePosition()) > range.get()) continue;
                    BlockState bs = mc.level.getBlockState(pos);
                    if (bs.isAir() || bs.getDestroySpeed(mc.level, pos) < 0) continue;
                    mc.gameMode.startDestroyBlock(pos, Direction.UP);
                    left--;
                }
    }
}
