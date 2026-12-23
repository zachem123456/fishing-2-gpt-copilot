package com.example.realfishing.item;

import com.example.realfishing.RealFishingMod;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item CUSTOM_FISHING_ROD = new CustomFishingRodItem(
            new Item.Settings().maxDamage(128).maxCount(1)
    );

    public static final Item BAIT_WORM = new Item(new Item.Settings().maxCount(64));
    public static final Item BAIT_INSECT = new Item(new Item.Settings().maxCount(64));

    public static final Item RAW_TROUT = new Item(new Item.Settings().maxCount(64));
    public static final Item RAW_PIKE = new Item(new Item.Settings().maxCount(64));
    public static final Item RAW_CARP = new Item(new Item.Settings().maxCount(64));
    public static final Item RAW_SALMON_CUSTOM = new Item(new Item.Settings().maxCount(64));

    public static void register() {
        Registry.register(Registries.ITEM, id("custom_fishing_rod"), CUSTOM_FISHING_ROD);
        Registry.register(Registries.ITEM, id("bait_worm"), BAIT_WORM);
        Registry.register(Registries.ITEM, id("bait_insect"), BAIT_INSECT);
        Registry.register(Registries.ITEM, id("raw_trout"), RAW_TROUT);
        Registry.register(Registries.ITEM, id("raw_pike"), RAW_PIKE);
        Registry.register(Registries.ITEM, id("raw_carp"), RAW_CARP);
        Registry.register(Registries.ITEM, id("raw_salmon_custom"), RAW_SALMON_CUSTOM);
    }

    public static Identifier id(String path) {
        return Identifier.of(RealFishingMod.MOD_ID, path);
    }
}
