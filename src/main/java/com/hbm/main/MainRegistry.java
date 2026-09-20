package com.hbm.main;

import com.hbm.blocks.ModBlocks;
import com.hbm.items.ModItems;
import com.hbm.lib.Reference;
import com.mojang.logging.LogUtils;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.RegistryObject;
import org.slf4j.Logger;

@Mod(Reference.MOD_ID)
public class MainRegistry {

    public static final Logger LOGGER = LogUtils.getLogger();

    public MainRegistry(FMLJavaModLoadingContext context) {
        LOGGER.info("Initializing {}...", Reference.NAME);
        IEventBus modEventBus = context.getModEventBus();

        Tabs.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::addCreative);
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("{} v{} loaded for Minecraft {} / Forge {}",
                Reference.NAME, Reference.VERSION, Reference.MC_VERSION, Reference.FORGE_VERSION);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTab() == Tabs.TAB_PARTS.get()) {
            for (RegistryObject<Item> item : ModItems.PARTS_TAB_ITEMS) {
                event.accept(item.get());
            }
        }
        if (event.getTab() == Tabs.TAB_BLOCKS.get()) {
            ModBlocks.BASIC_BLOCKS.forEach(event::accept);
        }
    }

    @SubscribeEvent
    public void onServerStarting(net.minecraftforge.event.server.ServerStartingEvent event) {
        LOGGER.info("{} server starting", Reference.NAME);
    }
}