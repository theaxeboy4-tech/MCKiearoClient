package com.kiearo.client.modules.creative;

import com.kiearo.client.settings.Setting;
import java.util.List;

public class KBStick extends GiveModule {
    private final Setting level = number("Knockback Level", 50, 1, 255, 1);
    private final Setting count = number("Amount", 1, 1, 16, 1);
    public KBStick() { super("KBStick"); }
    @Override protected List<String> commands() {
        return List.of("give @s stick[enchantments=" + ench("knockback", lv(level)) + "] " + lv(count));
    }
}
