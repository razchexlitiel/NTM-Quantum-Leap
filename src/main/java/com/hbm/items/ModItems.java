package com.hbm.items;

import com.hbm.lib.Reference;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Reference.MOD_ID);

    public static final RegistryObject<Item> ingot_titanium = ITEMS.register("ingot_titanium", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_cobalt = ITEMS.register("ingot_cobalt", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_copper = ITEMS.register("ingot_copper", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_steel = ITEMS.register("ingot_steel", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_lead = ITEMS.register("ingot_lead", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_tungsten = ITEMS.register("ingot_tungsten", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_graphite = ITEMS.register("ingot_graphite", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> motor = ITEMS.register("motor", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> coil_copper = ITEMS.register("coil_copper", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> template_folder = ITEMS.register("template_folder", () -> new Item(new Item.Properties()));
}