package com.hbm.main;

import com.hbm.blocks.ModBlocks;
import com.hbm.items.ModItems;
import com.hbm.lib.Reference;
import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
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
        if (event.getTab() == Tabs.TAB_BLOCKS.get()) {
            event.accept(ModBlocks.CONCRETE);
            event.accept(ModBlocks.CONCRETE_ASBESTOS);
            event.accept(ModBlocks.ASPHALT);
            event.accept(ModBlocks.GLASS_BORON);
            event.accept(ModBlocks.BRICK_CONCRETE);
            event.accept(ModBlocks.BRICK_CONCRETE_BROKEN);
            event.accept(ModBlocks.BRICK_CONCRETE_CRACKED);
            event.accept(ModBlocks.BRICK_CONCRETE_MARKED);
            event.accept(ModBlocks.BRICK_CONCRETE_MOSSY);
            event.accept(ModBlocks.BRICK_FIRE);
            event.accept(ModBlocks.BRICK_OBSIDIAN);
            event.accept(ModBlocks.BRICK_LIGHT);
            event.accept(ModBlocks.BRICK_ASBESTOS);
            event.accept(ModBlocks.BRICK_COMPOUND);
            event.accept(ModBlocks.BRICK_DUCRETE);
            event.accept(ModBlocks.BASALT);
            event.accept(ModBlocks.BASALT_BRICK);
            event.accept(ModBlocks.BASALT_POLISHED);
            event.accept(ModBlocks.BASALT_SMOOTH);
            event.accept(ModBlocks.BASALT_TILES);
            event.accept(ModBlocks.CONCRETE_REBAR);
            event.accept(ModBlocks.CONCRETE_PILLAR);
            event.accept(ModBlocks.ASPHALT_LIGHT);
            event.accept(ModBlocks.DUCRETE);

            event.accept(ModBlocks.ASPHALT_STAIRS);
            event.accept(ModBlocks.CONCRETE_STAIRS);
            event.accept(ModBlocks.CONCRETE_ASBESTOS_STAIRS);
            event.accept(ModBlocks.DUCRETE_STAIRS);
            event.accept(ModBlocks.BRICK_CONCRETE_STAIRS);
            event.accept(ModBlocks.BRICK_CONCRETE_BROKEN_STAIRS);
            event.accept(ModBlocks.BRICK_CONCRETE_CRACKED_STAIRS);
            event.accept(ModBlocks.BRICK_CONCRETE_MOSSY_STAIRS);
            event.accept(ModBlocks.BRICK_FIRE_STAIRS);
            event.accept(ModBlocks.BRICK_OBSIDIAN_STAIRS);
            event.accept(ModBlocks.BRICK_LIGHT_STAIRS);
            event.accept(ModBlocks.BRICK_ASBESTOS_STAIRS);
            event.accept(ModBlocks.BRICK_COMPOUND_STAIRS);
            event.accept(ModBlocks.BRICK_DUCRETE_STAIRS);

            event.accept(ModBlocks.CONCRETE_SLAB_CONCRETE);
            event.accept(ModBlocks.CONCRETE_SLAB_ASPHALT);
            event.accept(ModBlocks.CONCRETE_SLAB_CONCRETE_ASBESTOS);
            event.accept(ModBlocks.CONCRETE_SLAB_DUCRETE);
            event.accept(ModBlocks.BRICK_SLAB_CONCRETE);
            event.accept(ModBlocks.BRICK_SLAB_CONCRETE_BROKEN);
            event.accept(ModBlocks.BRICK_SLAB_CONCRETE_CRACKED);
            event.accept(ModBlocks.BRICK_SLAB_CONCRETE_MOSSY);
            event.accept(ModBlocks.BRICK_SLAB_DUCRETE);
            event.accept(ModBlocks.BRICK_SLAB_ASBESTOS);
            event.accept(ModBlocks.BRICK_SLAB_COMPOUND);
            event.accept(ModBlocks.BRICK_SLAB_FIRE);
            event.accept(ModBlocks.BRICK_SLAB_LIGHT);
            event.accept(ModBlocks.BRICK_SLAB_OBSIDIAN);
        }

        if (event.getTab() == Tabs.TAB_PARTS.get()) {
            event.accept(ModItems.ingot_titanium);
            event.accept(ModItems.ingot_cobalt);
            event.accept(ModItems.ingot_copper);
            event.accept(ModItems.ingot_steel);
            event.accept(ModItems.ingot_lead);
            event.accept(ModItems.ingot_tungsten);
            event.accept(ModItems.ingot_graphite);
            event.accept(ModItems.motor);
            event.accept(ModItems.coil_copper);
            event.accept(ModItems.template_folder);
        }
    }

    @SubscribeEvent
    public void onServerStarting(net.minecraftforge.event.server.ServerStartingEvent event) {
        LOGGER.info("{} server starting", Reference.NAME);
    }
}