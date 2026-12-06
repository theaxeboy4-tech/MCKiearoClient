package com.kiearo.client.modules.movement;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

/** Float on water: rises to the surface, then hovers there. Hold sneak to sink. */
public class Jesus extends Module {
    private final Setting lift = number("Lift Speed", 0.1, 0.05, 0.3, 0.05);
    private final Setting lava = bool("Include Lava", false);

    public Jesus() { super("Jesus", Category.ETC); }

    @Override
    public void onTick(Minecraft mc) {
        var p = mc.player;
        if (mc.options.keyShift.isDown()) return;
        Vec3 d = p.getDeltaMovement();
        boolean inLiquid = p.isInWater() || (lava.bool() && p.isInLava());
        if (inLiquid) {
            p.setDeltaMovement(d.x, lift.get(), d.z);
        } else if (d.y < 0 && !mc.level.getFluidState(p.blockPosition().below()).isEmpty()
                && (lava.bool() || mc.level.getFluidState(p.blockPosition().below()).is(net.minecraft.tags.FluidTags.WATER))) {
            p.setDeltaMovement(d.x, 0, d.z);
        }
    }
}
