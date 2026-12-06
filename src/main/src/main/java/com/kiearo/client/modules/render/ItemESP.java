package com.kiearo.client.modules.render;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;

public class ItemESP extends EntityESP {
    public ItemESP() { super("ItemESP"); r.set(255); g.set(230); b.set(60); }

    @Override
    protected boolean matches(Entity e, Minecraft mc) { return e instanceof ItemEntity; }
}
