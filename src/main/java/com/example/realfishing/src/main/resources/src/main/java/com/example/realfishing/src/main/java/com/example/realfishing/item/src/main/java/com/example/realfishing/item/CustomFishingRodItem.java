package com.example.realfishing.item;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.FishingRodItem;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class CustomFishingRodItem extends FishingRodItem {
    public CustomFishingRodItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);

        // Если уже рыбачим — просто вызываем ванильную логику (подсечка)
        if (user.fishHook != null) {
            return super.use(world, user, hand);
        }

        // Заброс: нужна наживка
        if (!user.isCreative() && !hasBait(user)) {
            if (!world.isClient && user instanceof ServerPlayerEntity sp) {
                sp.sendMessage(
                        Text.translatable("message.realfishing.no_bait").formatted(Formatting.RED),
                        true
                );
            }
            return TypedActionResult.fail(stack);
        }

        // Списываем наживку при забросе
        if (!user.isCreative() && !world.isClient) {
            consumeBait(user);
        }

        return super.use(world, user, hand);
    }

    private boolean hasBait(PlayerEntity player) {
        for (ItemStack s : player.getInventory().main) {
            if (s.isOf(ModItems.BAIT_WORM) || s.isOf(ModItems.BAIT_INSECT)) {
                return true;
            }
        }
        return false;
    }

    private void consumeBait(PlayerEntity player) {
        for (ItemStack s : player.getInventory().main) {
            if (s.isOf(ModItems.BAIT_WORM) || s.isOf(ModItems.BAIT_INSECT)) {
                s.decrement(1);
                return;
            }
        }
    }
}
