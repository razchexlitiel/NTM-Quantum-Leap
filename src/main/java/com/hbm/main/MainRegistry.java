package com.hbm.main;

import com.hbm.lib.Reference;
import com.mojang.logging.LogUtils;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(Reference.MOD_ID)
public class MainRegistry {

    public static final Logger LOGGER = LogUtils.getLogger();

    public MainRegistry(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();
        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("{} v{} loaded for Minecraft {} / Forge {}",
                Reference.NAME, Reference.VERSION, Reference.MC_VERSION, Reference.FORGE_VERSION);
    }
}