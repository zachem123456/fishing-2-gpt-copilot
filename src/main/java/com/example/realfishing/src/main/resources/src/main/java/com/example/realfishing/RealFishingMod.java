package com.example.realfishing;

import com.example.realfishing.item.ModItems;
import com.example.realfishing.loot.FishingLootModifier;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RealFishingMod implements ModInitializer {
    public static final String MOD_ID = "realfishing";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.register();
        FishingLootModifier.register();
        LOGGER.info("Realistic Fishing initialized.");
    }
}
