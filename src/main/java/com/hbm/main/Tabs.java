package com.hbm.main;

import com.hbm.blocks.ModBlocks;
import com.hbm.items.ModItems;
import com.hbm.lib.Reference;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class Tabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Reference.MOD_ID);

    public static final RegistryObject<CreativeModeTab> TAB_PARTS = CREATIVE_MODE_TABS.register("parts",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.ingot_uranium.get()))
                    .title(Component.translatable("itemGroup.tabParts"))
                    .build());

    public static final RegistryObject<CreativeModeTab> TAB_BLOCKS = CREATIVE_MODE_TABS.register("blocks",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModBlocks.CONCRETE.get()))
                    .title(Component.translatable("itemGroup.tabBlocks"))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "parts"))
                    .build());

    public static final RegistryObject<CreativeModeTab> TAB_CONSUMABLE = CREATIVE_MODE_TABS.register("consumable",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.sulfur.get()))
                    .title(Component.translatable("itemGroup.tabConsumable"))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "blocks"))
                    .build());

    public static final RegistryObject<CreativeModeTab> TAB_CONTROL = CREATIVE_MODE_TABS.register("control",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.motor.get()))
                    .title(Component.translatable("itemGroup.tabControl"))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "consumable"))
                    .build());

    public static final RegistryObject<CreativeModeTab> TAB_MACHINE = CREATIVE_MODE_TABS.register("machine",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(Items.ANVIL))
                    .title(Component.translatable("itemGroup.tabMachine"))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "control"))
                    .build());

    public static final RegistryObject<CreativeModeTab> TAB_MISSILE = CREATIVE_MODE_TABS.register("missile",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(Items.FIREWORK_ROCKET))
                    .title(Component.translatable("itemGroup.tabMissile"))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "machine"))
                    .build());

    public static final RegistryObject<CreativeModeTab> TAB_NUKE = CREATIVE_MODE_TABS.register("nuke",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(Items.TNT))
                    .title(Component.translatable("itemGroup.tabNuke"))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "missile"))
                    .build());

    public static final RegistryObject<CreativeModeTab> TAB_TEMPLATE = CREATIVE_MODE_TABS.register("template",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.template_folder.get()))
                    .title(Component.translatable("itemGroup.tabTemplate"))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "nuke"))
                    .build());

    public static final RegistryObject<CreativeModeTab> TAB_WEAPON = CREATIVE_MODE_TABS.register("weapon",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(Items.IRON_SWORD))
                    .title(Component.translatable("itemGroup.tabWeapon"))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "template"))
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}