package com.kiearo.client.modules.creative;

import com.kiearo.client.settings.Setting;
import java.util.List;

public class GodArmor extends GiveModule {
    private final Setting prot = number("Protection", 255, 1, 255, 1);
    private final Setting thorns = number("Thorns", 0, 0, 255, 1);
    public GodArmor() { super("GodArmor"); }
    @Override protected List<String> commands() {
        String e = ench("protection", lv(prot), "thorns", lv(thorns));
        String[] items = {"netherite_helmet", "netherite_chestplate", "netherite_leggings", "netherite_boots"};
        String[] slots = {"armor.head", "armor.chest", "armor.legs", "armor.feet"};
        java.util.ArrayList<String> out = new java.util.ArrayList<>();
        for (int i = 0; i < 4; i++)
            out.add("item replace entity @s " + slots[i] + " with " + items[i] + "[unbreakable={},enchantments=" + e + "]");
        return out;
    }
}
