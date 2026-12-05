package com.kiearo.client.modules.creative;

import com.kiearo.client.settings.Setting;
import java.util.List;

public class GodSword extends GiveModule {
    private final Setting sharp = number("Sharpness", 255, 1, 255, 1);
    private final Setting fire = number("Fire Aspect", 2, 0, 255, 1);
    private final Setting kb = number("Knockback", 0, 0, 255, 1);
    private final Setting loot = number("Looting", 5, 0, 255, 1);
    public GodSword() { super("GodSword"); }
    @Override protected List<String> commands() {
        return List.of("give @s netherite_sword[unbreakable={},enchantments="
                + ench("sharpness", lv(sharp), "fire_aspect", lv(fire), "knockback", lv(kb), "looting", lv(loot), "sweeping_edge", 3) + "]");
    }
}
