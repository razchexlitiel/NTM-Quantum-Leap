package com.hbm.client;

import com.hbm.blocks.ModBlocks;
import com.hbm.lib.Reference;
import com.hbm.main.MainRegistry;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = Reference.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {

    @SubscribeEvent
    public static void onClientSetup(final FMLClientSetupEvent event) {
        MainRegistry.LOGGER.info("{} client setup", Reference.NAME);
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GLASS_BORON.get(), RenderType.cutout());
    }
}