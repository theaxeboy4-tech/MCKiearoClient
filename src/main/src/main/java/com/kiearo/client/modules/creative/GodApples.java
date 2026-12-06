package com.kiearo.client.modules.creative;

import com.kiearo.client.settings.Setting;
import java.util.List;

public class GodApples extends GiveModule {
    private final Setting count = number("Amount", 64, 1, 64, 1);
    public GodApples() { super("GodApples"); }
    @Override protected List<String> commands() {
        return List.of("give @s enchanted_golden_apple " + lv(count));
    }
}
