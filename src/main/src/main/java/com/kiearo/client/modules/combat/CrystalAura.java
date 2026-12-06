package com.kiearo.client.modules.combat;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.CombatUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Breaks end crystals and places new ones on obsidian/bedrock near the nearest enemy player.
 * You must hold end crystals (main hand or offhand). There is no damage calculation:
 * it only avoids crystals closer to you than "Safe Distance".
 */
public class CrystalAura extends Module {
    private final Setting doBreak = bool("Break", true);
    private final Setting doPlace = bool("Place", true);
    private final Setting range = number("Range", 4.5, 1.0, 6.0, 0.1);
    private final Setting targetRange = number("Target Range", 10, 3, 16, 1);
    private final Setting safe = number("Safe Distance", 3.5, 0.0, 8.0, 0.5);
    private final Setting delay = number("Delay (ticks)", 1, 0, 10, 1);

    private int timer;

    public CrystalAura() { super("CrystalAura", Category.PVP); }

    @Override
    public void onTick(Minecraft mc) {
        if (mc.screen != null) return;
        if (timer > 0) { timer--; return; }
        LocalPlayer p = mc.player;
        Vec3 eye = p.getEyePosition();

        if (doBreak.bool()) {
            for (Entity e : mc.level.entitiesForRendering()) {
                if (!(e instanceof EndCrystal) || !e.isAlive()) continue;
                if (e.getBoundingBox().distanceToSqr(eye) > range.get() * range.get()) continue;
                if (e.position().distanceTo(p.position()) < safe.get()) continue;
                CombatUtil.attack(mc, e);
                timer = (int) delay.get();
                return;
            }
        }

        if (!doPlace.bool()) return;
        InteractionHand hand = p.getMainHandItem().is(Items.END_CRYSTAL) ? InteractionHand.MAIN_HAND
                : (p.getOffhandItem().is(Items.END_CRYSTAL) ? InteractionHand.OFF_HAND : null);
        if (hand == null) return;
        Entity target = CombatUtil.nearest(mc, targetRange.get(), true, false, false, false);
        if (target == null) return;

        BlockPos tp = target.blockPosition();
        BlockPos best = null;
        double bestD = Double.MAX_VALUE;
        for (int dx = -4; dx <= 4; dx++)
            for (int dy = -2; dy <= 1; dy++)
                for (int dz = -4; dz <= 4; dz++) {
                    BlockPos pos = tp.offset(dx, dy, dz);
                    BlockState bs = mc.level.getBlockState(pos);
                    if (!(bs.is(Blocks.OBSIDIAN) || bs.is(Blocks.BEDROCK))) continue;
                    if (!mc.level.getBlockState(pos.above()).isAir() || !mc.level.getBlockState(pos.above(2)).isAir()) continue;
                    Vec3 cpos = Vec3.atCenterOf(pos.above());
                    if (cpos.distanceTo(p.position()) < safe.get()) continue;
                    if (Vec3.atCenterOf(pos).distanceTo(eye) > range.get()) continue;
                    if (!mc.level.getEntities((Entity) null, new AABB(pos.above()), e -> true).isEmpty()) continue;
                    double d = cpos.distanceToSqr(target.position());
                    if (d < bestD) { bestD = d; best = pos; }
                }
        if (best == null) return;
        BlockHitResult hit = new BlockHitResult(Vec3.atCenterOf(best).add(0, 0.5, 0), Direction.UP, best, false);
        mc.gameMode.useItemOn(p, hand, hit);
        p.swing(hand);
        timer = (int) delay.get();
    }
}
