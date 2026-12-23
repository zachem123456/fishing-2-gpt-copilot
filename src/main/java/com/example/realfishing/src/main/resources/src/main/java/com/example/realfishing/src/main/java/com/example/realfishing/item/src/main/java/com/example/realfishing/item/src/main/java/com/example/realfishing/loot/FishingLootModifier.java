package com.example.realfishing.loot;

import com.example.realfishing.item.ModItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTables;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;

public class FishingLootModifier {
    public static void register() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            if (!source.isBuiltin()) return;
            if (key != LootTables.FISHING) return;

            tableBuilder.pool(LootPool.builder()
                    .with(ItemEntry.builder(ModItems.RAW_TROUT).weight(12))
                    .with(ItemEntry.builder(ModItems.RAW_PIKE).weight(8))
                    .with(ItemEntry.builder(ModItems.RAW_CARP).weight(12))
                    .with(ItemEntry.builder(ModItems.RAW_SALMON_CUSTOM).weight(8))
                    .rolls(ConstantLootNumberProvider.create(1))
            );
        });
    }
}
