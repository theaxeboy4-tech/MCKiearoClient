package com.kiearo.client.modules.utility;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;

public class VeinMiner extends Module {
    private final Setting maxBlocks = number("Max Blocks", 24, 2, 64, 1);
    public VeinMiner() { super("VeinMiner", Category.ETC); }
    @Override public void onTick(Minecraft mc) {
        if (!(mc.hitResult instanceof net.minecraft.world.phys.BlockHitResult br)) return;
        var start = br.getBlockPos();
        var target = mc.level.getBlockState(start).getBlock();
        if (target.defaultBlockState().isAir()) return;
        java.util.Deque<net.minecraft.core.BlockPos> stack = new java.util.ArrayDeque<>();
        java.util.Set<net.minecraft.core.BlockPos> seen = new java.util.HashSet<>();
        stack.push(start); seen.add(start);
        int broken = 0;
        while (!stack.isEmpty() && broken < maxBlocks.get()) {
            var pos = stack.pop();
            if (mc.level.getBlockState(pos).getBlock() != target) continue;
            mc.gameMode.destroyBlock(pos);
            broken++;
            for (var dir : net.minecraft.core.Direction.values()) {
                var n = pos.relative(dir);
                if (seen.add(n) && mc.level.getBlockState(n).getBlock() == target) stack.push(n);
            }
        }
    }
}
