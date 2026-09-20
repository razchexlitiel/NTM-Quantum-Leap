package com.hbm.client.tooltip;

import com.hbm.api.tooltip.ExplosionTooltipRegistry;
import com.hbm.lib.Reference;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;


@Mod.EventBusSubscriber(modid = Reference.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class ExplosionTooltipHandler {

    public static final float RESISTANCE_THRESHOLD = 15.0F;

    @SubscribeEvent
    public static void onTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        if (!(stack.getItem() instanceof BlockItem blockItem)) return;

        Block block = blockItem.getBlock();
        float resistance = block.getExplosionResistance();
        if (resistance <= RESISTANCE_THRESHOLD) return;
        if (!ExplosionTooltipRegistry.contains(block)) return;

        String formatted = (resistance == (int) resistance)
                ? String.valueOf((int) resistance)
                : String.format("%.1f", resistance);

        event.getToolTip().add(
                Component.translatable("tooltip." + Reference.MOD_ID + ".explosion_resistance", formatted)
                        .withStyle(ChatFormatting.GOLD)
        );
    }
}