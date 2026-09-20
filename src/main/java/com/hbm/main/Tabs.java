package com.hbm.main;

import com.hbm.blocks.ModBlocks;
import com.hbm.items.ModItems;
import com.hbm.lib.Reference;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class Tabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Reference.MOD_ID);

    public static final RegistryObject<CreativeModeTab> TAB_BLOCKS = CREATIVE_MODE_TABS.register("blocks",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModBlocks.CONCRETE.get()))
                    .title(Component.translatable("itemGroup." + Reference.MOD_ID + ".blocks"))
                    .build());

    public static final RegistryObject<CreativeModeTab> TAB_PARTS = CREATIVE_MODE_TABS.register("parts",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.motor.get()))
                    .title(Component.translatable("itemGroup." + Reference.MOD_ID + ".parts"))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "blocks"))
                    .build());

    public static final RegistryObject<CreativeModeTab> TAB_CONSUMABLE = CREATIVE_MODE_TABS.register("consumable",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.coil_copper.get()))
                    .title(Component.translatable("itemGroup." + Reference.MOD_ID + ".consumable"))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "parts"))
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}