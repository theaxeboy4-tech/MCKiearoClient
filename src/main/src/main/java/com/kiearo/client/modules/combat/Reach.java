package com.kiearo.client.modules.combat;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;

/**
 * Raises your interaction-range attributes. Vanilla servers re-check range with roughly +1 block of
 * tolerance, so values above ~4 for attacks may be ignored by the server.
 */
public class Reach extends Module {
    private final Setting entity = number("Attack Reach", 4.0, 3.0, 6.0, 0.1);
    private final Setting block = number("Block Reach", 5.0, 4.5, 8.0, 0.1);

    public Reach() { super("Reach", Category.PVP); }

    @Override
    public void onTick(Minecraft mc) {
        AttributeInstance a = mc.player.getAttribute(Attributes.ENTITY_INTERACTION_RANGE);
        if (a != null) a.setBaseValue(entity.get());
        AttributeInstance b = mc.player.getAttribute(Attributes.BLOCK_INTERACTION_RANGE);
        if (b != null) b.setBaseValue(block.get());
    }

    @Override
    protected void onDisable() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;
        AttributeInstance a = mc.player.getAttribute(Attributes.ENTITY_INTERACTION_RANGE);
        if (a != null) a.setBaseValue(3.0);
        AttributeInstance b = mc.player.getAttribute(Attributes.BLOCK_INTERACTION_RANGE);
        if (b != null) b.setBaseValue(4.5);
    }
}
